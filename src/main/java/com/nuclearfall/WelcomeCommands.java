package com.nuclearfall;

import com.nuclearfall.network.NetworkHandler;
import com.nuclearfall.network.OpenWelcomeScreenS2CPacket;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static net.minecraft.commands.Commands.literal;

@Mod.EventBusSubscriber(modid = NuclearFallMod.MODID)
public class WelcomeCommands {

    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        LiteralArgumentBuilder<CommandSourceStack> root = literal("nfwelcome")
                .then(literal("show").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    NetworkHandler.sendTo(player, new OpenWelcomeScreenS2CPacket());
                    return Command.SINGLE_SUCCESS;
                }))
                .then(literal("reset").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    var server = ctx.getSource().getServer();
                    var level = server.getLevel(Level.OVERWORLD);
                    if (level == null) return 0;
                    boolean removed = WelcomeSavedData.get(level).remove(player.getUUID());
                    ctx.getSource().sendSuccess(() -> Component.literal(removed ? "Welcome screen will show next login." : "Welcome screen already reset."), false);
                    return Command.SINGLE_SUCCESS;
                }));
        event.getDispatcher().register(root);
    }
}
