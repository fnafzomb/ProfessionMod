package me.zebuin.profeshen.content.blocks;

import me.zebuin.profeshen.content.blocks.entity.ModMenus;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class AuctionMenu extends AbstractContainerMenu {
    private final ContainerLevelAccess access;

    public AuctionMenu(int containerId,Inventory playerInventory){
        this (containerId, playerInventory, ContainerLevelAccess.NULL);
    }
    public AuctionMenu (int containerId, Inventory playerInventory, ContainerLevelAccess access){
        super (ModMenus.AUCTION_MENU.get(), containerId);


        this.access = access;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}