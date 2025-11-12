package me.zebuin.profeshen.content.blocks.entity;

import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public class CrownStatusUpdater {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        // Автоматически обновляем статус каждые 10 тиков (0.5 секунды)
        if (player.tickCount % 10 == 0) {
            CrownChecker.updateKingStatus(player);
        }
    }
}