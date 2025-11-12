package me.zebuin.profeshen.content.blocks;

import me.zebuin.profeshen.client.ProfessionSaveData;
import me.zebuin.profeshen.content.blocks.entity.ModMenus;
import me.zebuin.profeshen.content.blocks.entity.ProfessionDataManager;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;


public class ProfessionBlockMenu extends AbstractContainerMenu {
    private final ContainerLevelAccess access;
    private String playerProfession = "none";

    public ProfessionBlockMenu(int containerId,Inventory playerInventory){
        this (containerId, playerInventory, ContainerLevelAccess.NULL);
    }
    public ProfessionBlockMenu (int containerId, Inventory playerInventory, ContainerLevelAccess access){
        super (ModMenus.PROFESSHEN_MENU.get(), containerId);


        this.access = access;
    }


    public String getPlayerProfession() {
        return playerProfession;
    }

    public void setPlayerProfession(String profession) {
        this.playerProfession = profession;
    }

    public boolean hasProfession() {
        return !playerProfession.equals("none");
    }


    @Override
    public ItemStack quickMoveStack (Player player, int index){
        return ItemStack.EMPTY;
    }
    @Override
    public boolean stillValid(Player player){
        return true;

    }
}
