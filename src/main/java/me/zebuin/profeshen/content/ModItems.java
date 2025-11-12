package me.zebuin.profeshen.content;

import me.zebuin.profeshen.content.blocks.item.CrownItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;

import static me.zebuin.profeshen.Profeshen.ITEMS;
import static me.zebuin.profeshen.content.ModBlocks.*;

public class ModItems {
    public static final DeferredItem<BlockItem> AUCTION_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("auction_block", AUCTION_BLOCK);
    public static final DeferredItem<Item> CROWN_ITEM = ITEMS.registerItem("crown_item", CrownItem::new);
    public static final DeferredItem<BlockItem> PROFESSION_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("profession_block", PROFESSION_BLOCK);
    public static final DeferredItem<BlockItem> SHOP_DECOR_STONE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("shop_decor_stone_block", SHOP_DECOR_STONE_BLOCK);
    public static final DeferredItem<Item> COPPER_COINS = ITEMS.registerSimpleItem("copper_coins");
}
