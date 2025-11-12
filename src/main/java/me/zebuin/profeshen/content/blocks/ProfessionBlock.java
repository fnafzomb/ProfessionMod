package me.zebuin.profeshen.content.blocks;

import com.mojang.serialization.MapCodec;
import me.zebuin.profeshen.client.ProfessionSaveData;
import me.zebuin.profeshen.content.blocks.entity.ProfessionDataManager;
import me.zebuin.profeshen.network.packets.OpenProfessionScreenPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.network.PacketDistributor;

public class ProfessionBlock extends Block {

    public static final MapCodec<ProfessionBlock> CODEC = simpleCodec(ProfessionBlock::new);





    public ProfessionBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }


    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {

            // ПРОВЕРЯЕМ ПРОФЕССИЮ ИГРОКА
            ProfessionSaveData data = ProfessionDataManager.get(level);
            String profession = data.getPlayerProfession(player.getUUID());

            if (profession.equals("none")) {
                // Игрок БЕЗ профессии - открываем выбор профессии
                serverPlayer.openMenu(new MenuProvider() {
                    @Override
                    public Component getDisplayName() {
                        return Component.literal("");
                    }

                    @Override
                    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
                        return new ProfessionBlockMenu(containerId, playerInventory);
                    }
                });
            } else {
                PacketDistributor.sendToPlayer(serverPlayer, new OpenProfessionScreenPacket("upgrade", profession));
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
