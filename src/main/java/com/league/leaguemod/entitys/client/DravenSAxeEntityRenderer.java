package com.league.leaguemod.entitys.client;

import com.league.leaguemod.LeagueMod;
import com.league.leaguemod.entitys.projectileentity.DravenSAxeEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;

public class DravenSAxeEntityRenderer extends EntityRenderer<DravenSAxeEntity>{

    private DravenSAxeEntityModel model;
    // float yRot, xRot;

    public DravenSAxeEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new DravenSAxeEntityModel(context.bakeLayer(DravenSAxeEntityModel.LAYER_LOCATION));
    }

    @Override
    public void render(DravenSAxeEntity pEntity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        if(!pEntity.isGrounded()) {
            pEntity.yRot = Mth.lerp(partialTicks, pEntity.yRotO, pEntity.getYRot());
            pEntity.xRot = pEntity.getRenderingRotation() * 5f;
        } 

        poseStack.mulPose(Axis.YP.rotationDegrees(pEntity.yRot));
        poseStack.mulPose(Axis.XP.rotationDegrees(pEntity.xRot));
        poseStack.translate(0, -1.0f, 0);

        VertexConsumer vertexconsumer = ItemRenderer.getFoilBufferDirect(
                buffer, this.model.renderType(this.getTextureLocation(pEntity)),false, false);
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        super.render(pEntity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(DravenSAxeEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(LeagueMod.MODID, "textures/entity/projectileentity/draven_s_axe_entity.png");
    }
}
