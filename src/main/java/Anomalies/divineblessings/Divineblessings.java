package Anomalies.divineblessings;

import Anomalies.divineblessings.events.*;
import Anomalies.divineblessings.gui.ClientEvents;
import Anomalies.divineblessings.gui.Menus;
import Anomalies.divineblessings.items.ModItems;
import Anomalies.divineblessings.quests.QuestsEvents;
import Anomalies.divineblessings.rendering.SkyRenderHandler;
import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;


@Mod(Divineblessings.MODID)
public class Divineblessings {
    public static final String MODID = "divineblessings";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Divineblessings(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        new BlessingsEvents(modEventBus);
        AbilitiesVariables.ATTACHMENT_TYPES.register(modEventBus);
        new QuestsEvents(modEventBus);
        new ClientEvents(modEventBus);
        new AbsolutesEvents(modEventBus);
        new TranscendenceEvents(modEventBus);
        new SkyRenderHandler(modEventBus);
        ModItems.register(modEventBus);
        Menus.MENUS.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.logDirtBlock) LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));

        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }
    @SubscribeEvent

    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
    }


}
