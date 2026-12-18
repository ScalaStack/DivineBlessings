package Anomalies.divineblessings.gui;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class Menus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(BuiltInRegistries.MENU, "divineblessings");

    public static final Supplier<MenuType<AbilityMenu>> ABILITIES_MENU =
            MENUS.register("abilities_menu", () -> new MenuType<>(AbilityMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static final Supplier<MenuType<GlobalManipulationMenu>> GLOBAL_MANIPULATION_MENU =
            MENUS.register("global_manipulation_menu", () -> new MenuType<>(GlobalManipulationMenu::new, FeatureFlags.DEFAULT_FLAGS));
    public static final Supplier<MenuType<EditEntitiesMenu>> EDIT_ENTITIES_MENU =
            MENUS.register("edit_entities_menu", () -> new MenuType<>(EditEntitiesMenu::new, FeatureFlags.DEFAULT_FLAGS));
}
