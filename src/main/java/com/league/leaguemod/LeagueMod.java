package com.league.leaguemod;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import com.league.leaguemod.entitys.EntityRegister;
import com.league.leaguemod.entitys.client.DravenSAxeEntityRenderer;
import com.league.leaguemod.items.*;


@Mod(LeagueMod.MODID)
public class LeagueMod {

    public static final String MODID = "leaguemod";

    public static final Logger LOGGER = LogUtils.getLogger();

    public static final ItemsRegister ITEMS_REGISTER = new ItemsRegister();
    public static final EntityRegister ENTITY_REGISTER = new EntityRegister();

    public LeagueMod(IEventBus modEventBus, ModContainer modContainer) {

        

        ITEMS_REGISTER.register(modEventBus);

        ENTITY_REGISTER.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

        LOGGER.info("HELLO from server starting");
    }

    @EventBusSubscriber(modid = MODID,bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

            EntityRenderers.register(EntityRegister.DRAVEN_S_AXE_ENTITY.get(), DravenSAxeEntityRenderer::new);
        }
        
    }
}
