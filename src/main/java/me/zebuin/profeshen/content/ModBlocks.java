package me.zebuin.profeshen.content;

import me.zebuin.profeshen.content.blocks.AuctionBlock;
import me.zebuin.profeshen.content.blocks.ProfessionBlock;
import me.zebuin.profeshen.content.blocks.ShopDecorStoneBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;

import static me.zebuin.profeshen.Profeshen.BLOCKS;

public class ModBlocks {
    public static final DeferredBlock<Block> PROFESSION_BLOCK = BLOCKS.register(
        "profession_block", () -> new ProfessionBlock(BlockBehaviour.Properties.of()
                .destroyTime(0.1f)
                .explosionResistance(2.0f)
                .sound(SoundType.AMETHYST)
                .lightLevel(state -> 14)
        ));
    public static final DeferredBlock<Block> SHOP_DECOR_STONE_BLOCK = BLOCKS.register(
            "shop_decor_stone_block", () -> new ShopDecorStoneBlock(BlockBehaviour.Properties.of()
                    .destroyTime(0.1f)
                    .explosionResistance(2.0f)
                    .sound(SoundType.AMETHYST)
                    .lightLevel(state -> 14)
            ));
    public static final DeferredBlock<Block> AUCTION_BLOCK = BLOCKS.register(
            "auction_block", () -> new AuctionBlock(BlockBehaviour.Properties.of()
                    .destroyTime(0.1f)
                    .explosionResistance(2.0f)
                    .sound(SoundType.AMETHYST)
                    .lightLevel(state -> 14)
            ));
}
