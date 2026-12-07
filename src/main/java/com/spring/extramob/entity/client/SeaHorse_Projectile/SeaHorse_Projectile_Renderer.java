package com.spring.extramob.entity.client.SeaHorse_Projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.spring.extramob.ExtraMob;
import com.spring.extramob.entity.client.ModModelLayerLocations;
import com.spring.extramob.entity.custom.SeaHorseProjectileEntity;
import net.minecraft.client.model.animal.llama.LlamaSpitModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class SeaHorse_Projectile_Renderer extends EntityRenderer<SeaHorseProjectileEntity,SeaHorse_Projectile_RenderState> {
    private static final Identifier SEAHORSE_PORJECTILE_LOCATION = Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID, "textures/entity/rock/rock.png");

    private final SeaHorse_Projectile_Model model;

    public SeaHorse_Projectile_Renderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new SeaHorse_Projectile_Model(context.bakeLayer(ModModelLayerLocations.SEAHORSE_PROJECTILE));

    }

    @Override
    public void submit(SeaHorse_Projectile_RenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        super.submit(state, poseStack, submitNodeCollector, camera);

        poseStack.pushPose();

//        poseStack.scale(-1.0F, -1.0F, 1.0F);
//        poseStack.translate(0.0F, -1.501F, 0.0F);

        submitNodeCollector.submitModel(
                this.model, state, poseStack, SEAHORSE_PORJECTILE_LOCATION, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor, null
        );
        poseStack.popPose();

    }

    @Override
    public SeaHorse_Projectile_RenderState createRenderState() {
        return new SeaHorse_Projectile_RenderState();
    }


    @Override
    public void extractRenderState(SeaHorseProjectileEntity entity, SeaHorse_Projectile_RenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
    }

}
