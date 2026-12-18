package Anomalies.divineblessings.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class GlobalManipulationScreen extends AbstractContainerScreen<GlobalManipulationMenu> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.withDefaultNamespace("textures/gui/container/generic_54.png");

    public GlobalManipulationScreen(GlobalManipulationMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 8 + 10 * 18 + 8;
        this.imageHeight = 18 + 10 * 18 + 8;
        this.inventoryLabelY = -10000;
        this.titleLabelY = 6;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;
        graphics.blit(TEXTURE, x, y, 0, 0, this.imageWidth, 17);

        for (int row = 0; row < 10; row++) {
            graphics.blit(TEXTURE, x, y + 17 + row * 18, 0, 17, this.imageWidth, 18);
        }

        graphics.blit(TEXTURE, x, y + 17 + 10 * 18, 0, 125, this.imageWidth, 7);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, (this.imageWidth - this.font.width(this.title)) / 2, this.titleLabelY, 0x404040, false);
    }
}
