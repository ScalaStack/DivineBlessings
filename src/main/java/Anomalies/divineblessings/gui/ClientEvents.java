package Anomalies.divineblessings.gui;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;

public class ClientEvents {
    public ClientEvents(IEventBus modBus) {
        modBus.register(this);

    }
    @SubscribeEvent
    public void registerScreens(RegisterMenuScreensEvent event) {
        event.register(Menus.ABILITIES_MENU.get(), AbilityScreen::new);
        event.register(Menus.GLOBAL_MANIPULATION_MENU.get(), GlobalManipulationScreen::new);
        event.register(Menus.EDIT_ENTITIES_MENU.get(), EditEntitiesScreen::new);
    }
}
