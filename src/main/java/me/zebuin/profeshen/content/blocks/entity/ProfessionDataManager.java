package me.zebuin.profeshen.content.blocks.entity;

import me.zebuin.profeshen.client.ProfessionSaveData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;

public class ProfessionDataManager {
    public static ProfessionSaveData get(Level level) {
        return level.getServer().overworld().getDataStorage().computeIfAbsent(
                new SavedData.Factory<>(
                        ProfessionSaveData::create,
                        ProfessionSaveData::load,
                        null
                ),
                "profeshen_professions"
        );
    }
}