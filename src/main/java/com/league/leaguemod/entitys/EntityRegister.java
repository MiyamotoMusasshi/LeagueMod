package com.league.leaguemod.entitys;

import java.util.function.Supplier;
import com.league.leaguemod.entitys.projectileentity.DravenSAxeEntity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;


public class EntityRegister {

    private static final String MODID = "leaguemod";
 
    private static final DeferredRegister<EntityType<?>> ENTITY_TYPES= DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE,MODID);

    public static final Supplier<EntityType<DravenSAxeEntity>> DRAVEN_S_AXE_ENTITY = 
        ENTITY_TYPES.register("draven_s_axe_entity", () ->
            EntityType.Builder.<DravenSAxeEntity>of(DravenSAxeEntity::new, MobCategory.MISC)
            .sized(0.5f, 2f).build("draven_s_axe_entity"));

    public void register(IEventBus iEventBus){
        ENTITY_TYPES.register(iEventBus);
    }
}   
