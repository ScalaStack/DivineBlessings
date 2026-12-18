package Anomalies.divineblessings.gui;

import Anomalies.divineblessings.events.AbilitiesVariables;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class AbilityMenu extends AbstractContainerMenu {
    public AbilityMenu(int containerId, Inventory inventory) {
        this(containerId,inventory, new ItemStackHandler(27));


    }
    public AbilityMenu(int containerId, Inventory inventory, IItemHandler itemHandler) {
        super(Menus.ABILITIES_MENU.get(),containerId);
        for(int row = 0; row < 3; ++row) {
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
                        ActivateAbility(player,itemStack);
                    }
                    return;
                }
            }
        }
    }
    public void ActivateAbility(Player player, ItemStack itemStack){
        if(player instanceof ServerPlayer){
            ServerPlayer serverplayer = (ServerPlayer) player;
            String itemName = itemStack.getHoverName().getString();
            if(itemStack.is(Items.PAPER)){
                Boolean check=itemStack.get(DataComponents.ENCHANTMENT_GLINT_OVERRIDE);
                if(Boolean.TRUE.equals(check)){
                    itemStack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
                }
                else{
                    itemStack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, false);
                }
            }
            switch (itemName){
                case "Wraith":
                    AbilitiesVariables.Wraith(serverplayer);
                    break;
                case "Dimensional Merge":
                    AbilitiesVariables.DimensionalMerge(serverplayer);
                    break;
                case "Stop":
                    AbilitiesVariables.StopTime(player.level(),player);
                    break;
                case "SpeedUp":
                    AbilitiesVariables.SpeedUpTime(player.level(),player);
                    break;
                case "Slow":
                    AbilitiesVariables.SlowTime(player.level(),player);
                    break;
                case "Normal":
                    AbilitiesVariables.SetNormalTime(player.level(),player);
                    break;
                case "Global":
                    AbilitiesVariables.OpenGlobalManipulationMenu(player);
                    break;
                case "Self Enforced Paradox":
                    AbilitiesVariables.ParadoxSelf(player);
                    break;
                case "Paradox Vassal":
                    AbilitiesVariables.ParadoxVassal(player.level(),player);
                    break;

                case "Curse":
                    AbilitiesVariables.Curse(player);
                    break;

                case "Decay":
                    AbilitiesVariables.Decay(player);
                    break;

                case "Weaken":
                    AbilitiesVariables.Weaken(player);
                    break;

                case "Bless":
                    AbilitiesVariables.Bless(player);
                    break;

                case "Summon":
                    AbilitiesVariables.Summon(player);
                    break;

                case "Blind":
                    AbilitiesVariables.Blind(player);
                    break;

                case "Envelop":
                    AbilitiesVariables.Envelop(player);
                    break;

                case "Erase":
                    AbilitiesVariables.Erase(player);
                    break;
                case "Banish":
                    AbilitiesVariables.Banish(player);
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
