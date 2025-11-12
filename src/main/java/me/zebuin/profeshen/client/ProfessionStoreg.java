package me.zebuin.profeshen.client;

import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// PlayerProfessionStorage.java
public class ProfessionStoreg {
    private static final Map<UUID, String> PLAYER_PROFESSIONS = new HashMap<>();

    public static void setPlayerProfession(Player player, String professionId) {
        PLAYER_PROFESSIONS.put(player.getUUID(), professionId);
    }

    public static String getPlayerProfession(Player player) {
        return PLAYER_PROFESSIONS.getOrDefault(player.getUUID(), "none");
    }

    public static boolean hasProfession(Player player) {
        return !getPlayerProfession(player).equals("none");
    }
}
