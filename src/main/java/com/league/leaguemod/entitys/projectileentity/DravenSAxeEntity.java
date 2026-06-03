package com.league.leaguemod.entitys.projectileentity;


import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import com.league.leaguemod.entitys.EntityRegister;
import com.league.leaguemod.items.ItemsRegister;

import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.SynchedEntityData.Builder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;

public class DravenSAxeEntity extends AbstractArrow {
    private float rotation=0;
    public float yRot, xRot;

    public DravenSAxeEntity (EntityType<? extends AbstractArrow> entityType, Level level){
        super(entityType,level);
    }

    public DravenSAxeEntity(LivingEntity shooter, Level level){      
        super(EntityRegister.DRAVEN_S_AXE_ENTITY.get(),shooter,level, new ItemStack(ItemsRegister.DRAVEN_S_AXE.get()), null);
    }
    
    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ItemsRegister.DRAVEN_S_AXE.get());
    }

    public float getRenderingRotation(){
        if(!isGrounded()){
            rotation+=0.5f;

            if (rotation>=360){
                rotation = 0;
            }
        }
        return rotation;
    }

    public boolean isGrounded(){
        return inGround;
    }

    @Override
    protected void onHitEntity(EntityHitResult result){

        Entity entity = result.getEntity();
        entity.hurt(this.damageSources().thrown(this, this), 7);

        double newV = 0.1;

        if(this.getXRot() > 0){
            newV = -0.1;
        }

        this.setDeltaMovement(-newV,0.5,newV);
        // this.shootFromRotation(entity, entity.getXRot(), entity.getYRot(), 0.0F, 0.75F, 1.0F);

    }

 
}
