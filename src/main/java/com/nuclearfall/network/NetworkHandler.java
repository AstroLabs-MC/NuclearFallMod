package com.nuclearfall.network;

import com.nuclearfall.NuclearFallMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public class NetworkHandler {
    private static final String PROTOCOL_VERSION = "1";
    private static final ResourceLocation CHANNEL_ID = java.util.Objects.requireNonNull(ResourceLocation.tryParse(NuclearFallMod.MODID + ":main"));
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            CHANNEL_ID,
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );
    private static int id = 0;

    public static void init() {
        CHANNEL.registerMessage(id++,
                OpenWelcomeScreenS2CPacket.class,
                OpenWelcomeScreenS2CPacket::encode,
                OpenWelcomeScreenS2CPacket::decode,
                OpenWelcomeScreenS2CPacket::handle);
    }

    public static void sendTo(ServerPlayer player, Object msg) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), msg);
    }
}
