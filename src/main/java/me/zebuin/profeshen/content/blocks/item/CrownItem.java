package me.zebuin.profeshen.content.blocks.item;

import me.zebuin.profeshen.content.blocks.entity.CrownChecker;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CrownItem extends Item {

    // Конструктор должен принимать Properties
    public CrownItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (player.getItemBySlot(EquipmentSlot.HEAD).isEmpty()) {
            ItemStack copy = itemstack.copy();
            itemstack.setCount(0);
            player.setItemSlot(EquipmentSlot.HEAD, copy);
            player.playSound(SoundEvents.ARMOR_EQUIP_GOLD.value(), 1.0F, 1.0F);

            // Автоматически обновляем статус
            CrownChecker.updateKingStatus(player);

            if (level.isClientSide) {
                player.displayClientMessage(Component.literal("✨ Корона надета! Теперь ты король!"), true);
            }

            return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
        }

        return InteractionResultHolder.fail(itemstack);
    }
}
