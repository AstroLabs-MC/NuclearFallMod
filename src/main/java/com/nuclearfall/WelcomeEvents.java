package com.nuclearfall;

import com.nuclearfall.network.NetworkHandler;
import com.nuclearfall.network.OpenWelcomeScreenS2CPacket;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModList;

@Mod.EventBusSubscriber(modid = NuclearFallMod.MODID)
public class WelcomeEvents {

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        ServerLevel level = player.server.getLevel(Level.OVERWORLD);
        if (level == null) return;
        WelcomeSavedData data = WelcomeSavedData.get(level);
        boolean firstTime = data.addIfAbsent(player.getUUID());
        if (firstTime) {
            NetworkHandler.sendTo(player, new OpenWelcomeScreenS2CPacket());

            // Give FTB Quests book once per player per world (first login only)
            if (ModList.get().isLoaded("ftbquests")) {
                var id = ResourceLocation.fromNamespaceAndPath("ftbquests", "book");
                BuiltInRegistries.ITEM.getOptional(id).ifPresent(item -> {
                    ItemStack stack = new ItemStack(item);
                    boolean added = player.addItem(stack.copy());
                    if (!added) {
                        // If inventory is full, drop near player without throwing
                        player.drop(stack, false);
                    }
                });
            }
        }
    }
}

