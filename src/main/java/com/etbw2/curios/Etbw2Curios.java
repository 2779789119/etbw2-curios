package com.etbw2.curios;

import com.etbw2.curios.config.Etbw2Config;
import com.etbw2.curios.event.CuriosEventHandler;
import com.etbw2.curios.init.ModCreativeTab;
import com.etbw2.curios.init.ModItems;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(Etbw2Curios.MOD_ID)
public class Etbw2Curios {
    public static final String MOD_ID = "etbw2_curios";
    public static final Logger LOGGER = LoggerFactory.getLogger("ETBW2 Curios");

    /** Whether Born in Chaos (nightmare stalker source mod) is loaded */
    public static final boolean BORN_IN_CHAOS_LOADED = ModList.get().isLoaded("born_in_chaos_v1");

    /** Whether Shadowlands dimension mod is loaded */
    public static final boolean SHADOWLANDS_LOADED = ModList.get().isLoaded("shadowlands");

    public Etbw2Curios() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        IEventBus forgeEventBus = MinecraftForge.EVENT_BUS;

        // Register config as COMMON type so values are available on both sides
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Etbw2Config.COMMON_SPEC);

        // Register items and creative tab
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTab.TABS.register(modEventBus);

        // Register event handlers
        forgeEventBus.register(new CuriosEventHandler());

        LOGGER.info("ETBW2 Curios initialized. Born in Chaos loaded: {}, Shadowlands loaded: {}",
                BORN_IN_CHAOS_LOADED, SHADOWLANDS_LOADED);
    }
}
