package me.zebuin.profeshen.content.blocks;

import me.zebuin.profeshen.content.ModItems;
import me.zebuin.profeshen.content.blocks.entity.ModMenus;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;


public class ShopMenu extends AbstractContainerMenu {
    private final ContainerLevelAccess access;
    private final ArrayList<ShopItem> shopItems;


    public ShopMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, ContainerLevelAccess.NULL);
    }

    public ShopMenu(int containerId, Inventory playerInventory, ContainerLevelAccess access) {
        super(ModMenus.SHOP_MENU.get(), containerId);
        this.access = access;
        this.shopItems = createShopItems();

        // Добавляем слоты инвентаря игрока
        addPlayerInventory(playerInventory);
    }

    private ArrayList <ShopItem> createShopItems() {
        ArrayList<ShopItem> items = new ArrayList<>();
        items.add(new ShopItem(Items.SMOOTH_STONE, 1));
        items.add(new ShopItem(Items.ANDESITE, 1));
        items.add(new ShopItem(Items.DIORITE, 1));
        items.add(new ShopItem(Items.GRANITE, 1));
        items.add(new ShopItem(Items.TUFF, 1));
        items.add(new ShopItem(Items.COBBLED_DEEPSLATE, 1));
        items.add(new ShopItem(Items.DEEPSLATE, 1));
        items.add(new ShopItem(Items.CALCITE, 1));
        items.add(new ShopItem(Items.MAGMA_BLOCK, 1));
        items.add(new ShopItem(Items.NETHERRACK, 1));
        items.add(new ShopItem(Items.SOUL_SOIL, 1));
        items.add(new ShopItem(Items.SOUL_SAND, 1));
        items.add(new ShopItem(Items.TERRACOTTA, 1));
        items.add(new ShopItem(Items.RED_SANDSTONE, 1));
        items.add(new ShopItem(Items.SANDSTONE, 1));
        items.add(new ShopItem(Items.CRYING_OBSIDIAN, 1));
        items.add(new ShopItem(Items.OBSIDIAN, 1));
        return items;
    }


    public ArrayList<ShopItem> getShopItems() { return shopItems; }

    public static class ShopItem {
        public final Item item;
        public final int price;
        public ShopItem(Item item, int price) {
            this.item = item;
            this.price = price;
        }
    }

    private void addPlayerInventory(Inventory playerInventory) {
        // Основной инвентарь (3 ряда по 9)
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }

        // Хотбар (9 слотов)
        for (int col = 0; col < 9; ++col) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }
    public boolean sellItem(Player player, int shopIndex) {
        if (shopIndex >= 0 && shopIndex < shopItems.size()) {
            ShopItem shopItem = shopItems.get(shopIndex);

            int sellAmount = 64;
            int itemCount = countPlayerItems(player, shopItem.item);

            if (itemCount >= sellAmount) {
                removeItems(player, shopItem.item, sellAmount);


                ItemStack coins = new ItemStack(ModItems.COPPER_COINS.get(), shopItem.price);
                if (!player.getInventory().add(coins)) {
                    player.drop(coins, false);
                }

                if (player instanceof ServerPlayer serverPlayer) {
                    serverPlayer.inventoryMenu.broadcastChanges();
                }

                // ✅ Обновляем сообщение с правильной ценой
                player.sendSystemMessage(Component.translatable("message.profeshen.sell_block")
                        .append(Component.literal(String.valueOf(shopItem.price)))
                        .append(Component.translatable("message.profeshen.money")));
                return true;
            } else {
                player.sendSystemMessage(Component.translatable("message.profeshen.sell"));
            }
        }
        return false;
    }

    // Считаем сколько у игрока определенных предметов
    private int countPlayerItems(Player player, Item item) {
        int total = 0;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.getItem() == item) {
                total += stack.getCount();
            }
        }
        return total;
    }

    // Убираем 1 предмет у игрока
    private void removeItems(Player player, Item item, int amount) {
        int remaining = amount;
        for (int i = 0; i < player.getInventory().getContainerSize() && remaining > 0; i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.getItem() == item && stack.getCount() > 0) {
                int remove = Math.min(stack.getCount(), remaining);
                stack.shrink(remove);
                remaining -= remove;
            }
        }
    }

    private int countPlayerCoins(Player player) {
        int total = 0;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.getItem() == ModItems.COPPER_COINS.get()) {
                total += stack.getCount();
            }
        }
        return total;
    }

    private void removeCoins(Player player, int amount) {
        int remaining = amount;
        for (int i = 0; i < player.getInventory().getContainerSize() && remaining > 0; i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.getItem() == ModItems.COPPER_COINS.get()) {
                int remove = Math.min(stack.getCount(), remaining);
                stack.shrink(remove);
                remaining -= remove;
            }
        }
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