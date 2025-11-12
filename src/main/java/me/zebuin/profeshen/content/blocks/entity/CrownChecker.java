package me.zebuin.profeshen.content.blocks.entity;

import me.zebuin.profeshen.content.blocks.item.CrownItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class CrownChecker {

    // Проверяет, надета ли корона на игроке
    public static boolean isWearingCrown(Player player) {
        ItemStack headSlot = player.getInventory().armor.get(3); // 3 - слот головы
        return headSlot.getItem() instanceof CrownItem;
    }

    // Автоматически обновляет статус короля
    public static void updateKingStatus(Player player) {
        boolean wearingCrown = isWearingCrown(player);
        boolean hasKingStatus = isKing(player);

        // Если корона надета, но статуса нет - даем статус
        if (wearingCrown && !hasKingStatus) {
            setKingStatus(player, true);
        }
        // Если короны нет, но статус есть - снимаем статус
        else if (!wearingCrown && hasKingStatus) {
            setKingStatus(player, false);
        }
    }

    // Устанавливает статус короля
    public static void setKingStatus(Player player, boolean isKing) {
        player.getPersistentData().putBoolean("is_king", isKing);

        // Можно добавить дополнительные эффекты при надевании/снятии
        if (isKing) {
            // Корона надета - можно добавить визуальные эффекты и т.д.
            System.out.println("Игрок " + player.getScoreboardName() + " стал королем!");
        } else {
            // Корона снята - убираем эффекты
            System.out.println("Игрок " + player.getScoreboardName() + " перестал быть королем!");
        }
    }

    // Проверяет, имеет ли игрок статус короля
    public static boolean isKing(Player player) {
        return player.getPersistentData().getBoolean("is_king");
    }
}