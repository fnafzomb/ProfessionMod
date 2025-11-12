package me.zebuin.profeshen.client;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ProfessionSaveData extends SavedData {
    private final Map<UUID, String> playerProfessions = new HashMap<>();

    public static ProfessionSaveData create(){
        return new ProfessionSaveData();
    }

    public static ProfessionSaveData load(CompoundTag tag, HolderLookup.Provider lookupProvider){
        ProfessionSaveData data = ProfessionSaveData.create();

        if (tag.contains("playerProfessions")) {
            CompoundTag professionsTag = tag.getCompound("playerProfessions");

            for (String key : professionsTag.getAllKeys()) {
                UUID playerId = UUID.fromString(key);
                String profession = professionsTag.getString(key);
                data.playerProfessions.put(playerId, profession);
            }
        }

        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider register){
        CompoundTag professionsTag = new CompoundTag();

        for (Map.Entry<UUID, String> entry : playerProfessions.entrySet()) {
            professionsTag.putString(entry.getKey().toString(), entry.getValue());
        }

        tag.put("playerProfessions", professionsTag);
        return tag;
    }

    public void setPlayerProfession(UUID playerId, String profession) {
        playerProfessions.put(playerId, profession);
        this.setDirty();
    }

    public String getPlayerProfession(UUID playerId) {
        return playerProfessions.getOrDefault(playerId, "none");
    }
}