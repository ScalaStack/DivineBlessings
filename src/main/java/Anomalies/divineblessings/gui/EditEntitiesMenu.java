package Anomalies.divineblessings.gui;

import Anomalies.divineblessings.events.AbilitiesVariables;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;

public class EditEntitiesMenu extends AbstractContainerMenu {
    public EditEntitiesMenu(int containerId, Inventory inventory) {
        this(containerId,inventory, new ItemStackHandler(100));


    }
    public EditEntitiesMenu(int containerId, Inventory inventory, IItemHandler itemHandler) {
        super(Menus.EDIT_ENTITIES_MENU.get(),containerId);
        for(int row = 0; row < 6; ++row) {
            for(int column = 0; column < 9; ++column) {
                this.addSlot(new LockedInventory(itemHandler,  column+  row* 9, 8 + column * 18, 18 + row * 18));
            }
        }

    }
    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if(slotId >=0) {
            Slot slot = getSlot(slotId);
            if(slot instanceof LockedInventory){
                if(slot.hasItem()){
                    player.playSound(SoundEvents.PLAYER_LEVELUP, 1.0F, 1.0F);
                    if (!player.level().isClientSide()) {
                        ItemStack itemStack = slot.getItem();
                        Slot entity= getSlot(7);
                        ItemStack entityItem = entity.getItem();
                        String uuid=entityItem.getHoverName().getString();
                        ActivateAbility(player,itemStack,uuid);
                    }
                    return;
                }
            }
        }
    }
    public void ActivateAbility(Player player, ItemStack itemStack,String uuid){
        if(player instanceof ServerPlayer){
            ServerPlayer serverplayer = (ServerPlayer) player;
            String itemName = itemStack.getHoverName().getString();
            switch (itemName){
                case "Thunder Strike":
                    AbilitiesVariables.ThunderStrike(serverplayer,uuid);
                    break;
                case "Light On Fire":
                    AbilitiesVariables.LightOnFire(serverplayer,uuid);
                    break;
                case "Blow Up":
                    AbilitiesVariables.BlowUP(serverplayer,uuid);
                    break;
                case "Look Up":
                    AbilitiesVariables.LookUP(serverplayer,uuid);
                    break;
                case "Look Down":
                    AbilitiesVariables.LookDown(serverplayer,uuid);
                    break;
                case "Live":
                    AbilitiesVariables.Live(serverplayer,uuid);
                    break;
                case  "StopLocal":
                    AbilitiesVariables.StopTimeLocal(serverplayer,uuid);
                    break;

                case "Curse":
                    AbilitiesVariables.CurseLocal(player,uuid);
                    break;

                case "Decay":
                    AbilitiesVariables.DecayLocal(player,uuid);
                    break;

                case "Weaken":
                    AbilitiesVariables.WeakenLocal(player,uuid);
                    break;

                case "Bless":
                    AbilitiesVariables.BlessLocal(player,uuid);
                    break;

                case "Summon":
                    AbilitiesVariables.SummonLocal(player,uuid);
                    break;

                case "Blind":
                    AbilitiesVariables.BlindLocal(player,uuid);
                    break;
                case "Abolish":
                    AbilitiesVariables.Abolish(player,uuid);
                    break;
                case "Envelop":
                    AbilitiesVariables.EnvelopLocal(player,uuid);
                    break;


            }


        }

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
