package Anomalies.divineblessings.gui;

import Anomalies.divineblessings.events.AbilitiesVariables;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;

import java.awt.*;
import java.util.Set;
import java.util.UUID;

import static Anomalies.divineblessings.events.AbilitiesVariables.Transcendent;

public class GlobalManipulationMenu extends AbstractContainerMenu {
    public GlobalManipulationMenu(int containerId, Inventory inventory) {
        this(containerId,inventory, new ItemStackHandler(100));


    }
    public GlobalManipulationMenu(int containerId, Inventory inventory, IItemHandler itemHandler) {
        super(Menus.GLOBAL_MANIPULATION_MENU.get(),containerId);
        for(int row = 0; row < 10; ++row) {
            for(int column = 0; column < 10; ++column) {
                this.addSlot(new LockedInventory(itemHandler,  column+  row* 10, 8 + column * 18, 18 + row * 18));
            }
        }

    }
    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if(slotId >=0) {
            Slot slot = getSlot(slotId);
            if(slot instanceof LockedInventory){
                if(slot.hasItem()){
                    if (!player.level().isClientSide()) {
                        ItemStack itemStack = slot.getItem();
                        if(button == 1){

                            EditEntity(player,itemStack);
                        }
                        else if(button == 0){
                            ServerPlayer serverPlayer = (ServerPlayer) player;
                            MinecraftServer mc = serverPlayer.getServer();
                            UUID uuid = UUID.fromString(itemStack.getHoverName().getString());
                            for(ServerLevel serverLevel:mc.getAllLevels()){
                                Entity entity= serverLevel.getEntity(uuid);
                                if(entity!=null){
                                    serverPlayer.teleportTo(serverLevel,entity.getX(),entity.getY(),entity.getZ(), Set.of(),entity.getYRot(),entity.getXRot());
                                    break;
                                }

                            }





                        }


                    }
                    return;
                }
            }
        }
    }
    public void EditEntity(Player player, ItemStack itemStack){
        String itemName = itemStack.getHoverName().getString();
        AbilitiesVariables.OpenEditEntitiesMenu(player,itemName);

    }

    @Override
    public ItemStack quickMoveStack(Player player, int i) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}
