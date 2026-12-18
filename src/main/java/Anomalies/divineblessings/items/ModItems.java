package Anomalies.divineblessings.items;

import Anomalies.divineblessings.Divineblessings;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS=DeferredRegister.createItems(Divineblessings.MODID);
    public static final DeferredItem<Item> ESSENCE_OF_TRANSPORTATION= ITEMS.registerItem("essence_of_transportation",EssenceOfTransportation::new,new Item.Properties());
    public static final DeferredItem<Item> ESSENCE_OF_DIMENSION= ITEMS.registerItem("essence_of_dimensional_collapse",EssenseOfDimensionalCollapse::new,new Item.Properties());
    public static final DeferredItem<Item> ESSENCE_OF_LOOPING= ITEMS.registerItem("essence_of_looping",EssenseOfLooping::new,new Item.Properties());
    public static final DeferredItem<Item> ESSENCE_OF_NULLZONE= ITEMS.registerItem("essence_of_nullzone",EssenseOfNullZone::new,new Item.Properties());
    public static final DeferredItem<Item> FLESH_OF_UNION= ITEMS.registerItem("flesh_of_union",FleshOfUnion::new,new Item.Properties());

    public static void register(IEventBus bus) {
        ITEMS.register(bus);

    }
}
