package com.league.leaguemod.events;

import com.league.leaguemod.LeagueMod;
import com.league.leaguemod.entitys.EntityRegister;
import com.league.leaguemod.entitys.client.DravenSAxeEntityModel;
import com.league.leaguemod.entitys.client.DravenSAxeEntityRenderer;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = LeagueMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(DravenSAxeEntityModel.LAYER_LOCATION, DravenSAxeEntityModel::createBodyLayer);
    }

}
