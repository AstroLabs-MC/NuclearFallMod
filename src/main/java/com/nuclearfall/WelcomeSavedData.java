package com.nuclearfall;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class WelcomeSavedData extends SavedData {
    private static final String DATA_NAME = NuclearFallMod.MODID + "_welcome";
    private static final String KEY_PLAYERS = "players";

    private final Set<UUID> seen = new HashSet<>();

    public static WelcomeSavedData load(CompoundTag tag) {
        WelcomeSavedData data = new WelcomeSavedData();
        ListTag list = tag.getList(KEY_PLAYERS, Tag.TAG_STRING);
        for (int i = 0; i < list.size(); i++) {
            try {
                data.seen.add(UUID.fromString(list.getString(i)));
            } catch (IllegalArgumentException ignored) {}
        }
        return data;
    }

    public static WelcomeSavedData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(WelcomeSavedData::load, WelcomeSavedData::new, DATA_NAME);
    }

    public boolean addIfAbsent(UUID id) {
        if (seen.add(id)) {
            setDirty();
            return true;
        }
        return false;
    }

    public boolean remove(UUID id) {
        if (seen.remove(id)) {
            setDirty();
            return true;
        }
        return false;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        ListTag list = new ListTag();
        for (UUID id : seen) {
            list.add(net.minecraft.nbt.StringTag.valueOf(id.toString()));
        }
        tag.put(KEY_PLAYERS, list);
        return tag;
    }
}
