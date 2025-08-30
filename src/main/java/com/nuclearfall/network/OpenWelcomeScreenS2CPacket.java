package com.nuclearfall.network;

import com.nuclearfall.client.WelcomeScreen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class OpenWelcomeScreenS2CPacket {
    public OpenWelcomeScreenS2CPacket() {}

    public static void encode(OpenWelcomeScreenS2CPacket pkt, FriendlyByteBuf buf) {}

    public static OpenWelcomeScreenS2CPacket decode(FriendlyByteBuf buf) {
        return new OpenWelcomeScreenS2CPacket();
    }

    public static void handle(OpenWelcomeScreenS2CPacket pkt, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() ->
                DistExecutor.safeRunWhenOn(Dist.CLIENT, () -> new Client())
        );
        ctx.get().setPacketHandled(true);
    }

    @OnlyIn(Dist.CLIENT)
    static class Client implements DistExecutor.SafeRunnable {
        @Override
        public void run() {
            net.minecraft.client.Minecraft mc = net.minecraft.client.Minecraft.getInstance();
            if (mc != null) {
                mc.setScreen(new WelcomeScreen());
            }
        }
    }
}
