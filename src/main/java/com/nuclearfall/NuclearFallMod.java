package com.nuclearfall;

import com.nuclearfall.network.NetworkHandler;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(NuclearFallMod.MODID)
public class NuclearFallMod {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "nuclearfall";

    public NuclearFallMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Initialize networking and other common setup tasks
        event.enqueueWork(NetworkHandler::init);
    }
}
