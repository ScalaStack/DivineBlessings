package Anomalies.divineblessings.rendering;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.MatrixUtil;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.joml.Matrix4f;

import static Anomalies.divineblessings.events.AbilitiesVariables.RING_SEGMENTS;

/**
 * Renders a cosmic-horror "eye" overlay in the sky during the AFTER_SKY render stage.
 * Purely client-side, vertex-color only (no texture needed).
 */
public final class SkyRenderHandler {

    public SkyRenderHandler(IEventBus modBus) {
        NeoForge.EVENT_BUS.register(this);

    }

    @SubscribeEvent
    public void onRenderStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_SKY) return;

        Level level = Minecraft.getInstance().level;
        if (level == null || !isCorrupted(level)) return;

        PoseStack poseStack = event.getPoseStack();

        float ageInTicks = level.getGameTime() + event.getPartialTick().getGameTimeDeltaPartialTick(true);

        poseStack.pushPose();

        poseStack.mulPose(event.getCamera().rotation().invert());
        poseStack.mulPose(Axis.YP.rotationDegrees(45f)); // fixed compass direction
        poseStack.mulPose(Axis.XP.rotationDegrees(20f)); // fixed elevation
        poseStack.translate(0, 0, -300); // push far out so it never clips

        renderEye(poseStack, ageInTicks);

        poseStack.popPose();
    }

    // ------------------------------------------------------------------
    // Top-level eye assembly
    // ------------------------------------------------------------------

    public void renderEye(PoseStack poseStack, float ageInTicks) {
        Matrix4f matrix = poseStack.last().pose();

        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);

        // Irregular blink cycle: mostly open, quick involuntary snap shut every ~10s
        float blinkCycle = (ageInTicks % 200f) / 200f;
        float blink = blinkCycle > 0.97f
                ? Mth.sin((blinkCycle - 0.97f) / 0.03f * (float) Math.PI)
                : 0f;
        float yScale = 1f - blink * 0.9f;

        // Slow independent pupil "breathing"
        float pupilDilate = 0.35f + 0.08f * Mth.sin(ageInTicks * 0.02f);

        float cx = 0f, cy = 0f, cz = 0f;

        // Sclera — dim, sickly, not white
        renderDisc(matrix, cx, cy, cz, 130f, yScale, 0.60f, 0.02f, 0.06f, 0.9f);

        // Iris — glowing band, bright outer edge fading darker toward pupil
        renderRingBand(matrix, cx, cy, cz, 70f, 34f, yScale,
                0.75f, 0.25f, 0.05f, 0.95f, // outer edge color/alpha
                0.30f, 0.10f, 0.02f, 1.0f); // inner edge color/alpha

        // Pupil — solid black vertical slit, dilates independently
        renderVerticalSlit(matrix, cx, cy, cz, 34f * pupilDilate, 34f, yScale);

        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
    }

    // ------------------------------------------------------------------
    // Primitive helpers
    // ------------------------------------------------------------------

    /** Filled disc from center to radius, single flat color, squashed by yScale (for blinking). */
    public void renderDisc(Matrix4f matrix, float cx, float cy, float cz, float radius,
                                   float yScale, float r, float g, float b, float a) {
        BufferBuilder buffer = Tesselator.getInstance().begin(
                VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);

        buffer.addVertex(matrix, cx, cy, cz).setColor(r, g, b, a);
        for (int i = 0; i <= RING_SEGMENTS; i++) {
            float angle = (float) (i * 2 * Math.PI / RING_SEGMENTS);
            buffer.addVertex(matrix,
                            cx + Mth.cos(angle) * radius,
                            cy + Mth.sin(angle) * radius * yScale,
                            cz)
                    .setColor(r, g, b, a);
        }
        BufferUploader.drawWithShader(buffer.buildOrThrow());
    }

    /** Ring band between two radii, outer and inner edges independently colored (for the iris). */
    public void renderRingBand(Matrix4f matrix, float cx, float cy, float cz,
                                       float outerR, float innerR, float yScale,
                                       float rOut, float gOut, float bOut, float aOut,
                                       float rIn, float gIn, float bIn, float aIn) {
        BufferBuilder buffer = Tesselator.getInstance().begin(
                VertexFormat.Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);

        for (int i = 0; i <= RING_SEGMENTS; i++) {
            float angle = (float) (i * 2 * Math.PI / RING_SEGMENTS);
            float cos = Mth.cos(angle), sin = Mth.sin(angle);

            buffer.addVertex(matrix, cx + cos * outerR, cy + sin * outerR * yScale, cz)
                    .setColor(rOut, gOut, bOut, aOut);
            buffer.addVertex(matrix, cx + cos * innerR, cy + sin * innerR * yScale, cz)
                    .setColor(rIn, gIn, bIn, aIn);
        }
        BufferUploader.drawWithShader(buffer.buildOrThrow());
    }

    /** Vertical slit pupil — reads as inhuman/predatory rather than a round human pupil. */
    public void renderVerticalSlit(Matrix4f matrix, float cx, float cy, float cz,
                                           float halfWidth, float halfHeight, float yScale) {
        BufferBuilder buffer = Tesselator.getInstance().begin(
                VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);

        buffer.addVertex(matrix, cx, cy, cz).setColor(0f, 0f, 0f, 1f);

        float[][] pts = {
                {0, -halfHeight},
                {halfWidth * 0.3f, -halfHeight * 0.8f},
                {halfWidth, 0},
                {halfWidth * 0.3f, halfHeight * 0.8f},
                {0, halfHeight},
                {-halfWidth * 0.3f, halfHeight * 0.8f},
                {-halfWidth, 0},
                {-halfWidth * 0.3f, -halfHeight * 0.8f},
                {0, -halfHeight}
        };
        for (float[] p : pts) {
            buffer.addVertex(matrix, cx + p[0], cy + p[1] * yScale, cz).setColor(0f, 0f, 0f, 1f);
        }
        BufferUploader.drawWithShader(buffer.buildOrThrow());
    }

    // ------------------------------------------------------------------
    // Gating
    // ------------------------------------------------------------------

    public boolean isCorrupted(Level level) {
        return true; // TODO: gate on your data attachment / dimension / player state
    }
}