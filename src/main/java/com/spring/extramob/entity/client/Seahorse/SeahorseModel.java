package com.spring.extramob.entity.client.Seahorse;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.spring.extramob.entity.client.VoidProwler.VoidProwlerAnimations;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SeahorseModel extends EntityModel<SeahorseRenderState> {
	private final ModelPart Seahorse;
	private final ModelPart upper_body_group;
	private final ModelPart Neck;
	private final ModelPart Head;
	private final ModelPart trompe;
	private final ModelPart lower_body_group;
	private final ModelPart t1;
	private final ModelPart t2;
	private final ModelPart t3;
	private final ModelPart t4;
	private final ModelPart t5;

	protected  final KeyframeAnimation idleAnimation;

	public SeahorseModel(ModelPart root) {
        super(root);
        this.Seahorse = root.getChild("SeahorseModel");
		this.upper_body_group = this.Seahorse.getChild("upper_body_group");
		this.Neck = this.upper_body_group.getChild("Neck");
		this.Head = this.Neck.getChild("Head");
		this.trompe = this.Head.getChild("trompe");
		this.lower_body_group = this.Seahorse.getChild("lower_body_group");
		this.t1 = this.lower_body_group.getChild("t1");
		this.t2 = this.t1.getChild("t2");
		this.t3 = this.t2.getChild("t3");
		this.t4 = this.t3.getChild("t4");
		this.t5 = this.t4.getChild("t5");

		idleAnimation = VoidProwlerAnimations.Idle.bake(root);

	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Seahorse = partdefinition.addOrReplaceChild("SeahorseModel", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition upper_body_group = Seahorse.addOrReplaceChild("upper_body_group", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -3.0F, -2.0F, 2.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 10).addBox(0.0F, -1.0F, 0.0F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition cube_r1 = upper_body_group.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(12, 0).addBox(0.0F, -2.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 1.4F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Neck = upper_body_group.addOrReplaceChild("Neck", CubeListBuilder.create().texOffs(8, 16).addBox(-1.0F, -2.0F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 0.5F));

		PartDefinition cube_r2 = Neck.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(8, 10).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.8F, -0.1F, -2.3562F, 0.0F, 0.0F));

		PartDefinition cube_r3 = Neck.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(18, 8).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, 0.1F, -2.8362F, 0.0F, 0.0F));

		PartDefinition Head = Neck.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(-1, -1).addBox(-1.0F, -1.8F, -2.6F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, -1.0F));

		PartDefinition cube_r4 = Head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(24, 6).addBox(-1.0F, -1.0F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.2F, -1.6F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r5 = Head.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(12, 8).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2F, -1.6F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r6 = Head.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(20, 6).addBox(0.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, -1.8F, -1.1F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r7 = Head.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(26, 16).addBox(-1.0F, -0.5F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4F, -1.8F, -1.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r8 = Head.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 20).addBox(0.0F, -2.0F, 0.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2F, -2.6F, 0.0F, 0.2182F, 0.0F));

		PartDefinition cube_r9 = Head.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(18, 13).addBox(-1.0F, -2.0F, 0.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2F, -2.6F, 0.0F, -0.2182F, 0.0F));

		PartDefinition trompe = Head.addOrReplaceChild("trompe", CubeListBuilder.create().texOffs(24, 25).addBox(-0.5F, -0.5F, -2.7F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.7F, -2.9F));

		PartDefinition lower_body_group = Seahorse.addOrReplaceChild("lower_body_group", CubeListBuilder.create().texOffs(18, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, 0.0F));

		PartDefinition t1 = lower_body_group.addOrReplaceChild("t1", CubeListBuilder.create(), PartPose.offset(0.0F, 2.5F, 0.0F));

		PartDefinition cube_r10 = t1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(16, 25).addBox(-1.0F, -2.9695F, -1.1476F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.9F, -0.9F, -0.3927F, 0.0F, 0.0F));

		PartDefinition t2 = t1.addOrReplaceChild("t2", CubeListBuilder.create(), PartPose.offset(0.0F, 2.2F, -0.4F));

		PartDefinition cube_r11 = t2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(8, 21).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.1F, 0.5F, -0.3927F, 0.0F, 0.0F));

		PartDefinition t3 = t2.addOrReplaceChild("t3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r12 = t3.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(20, 0).addBox(-1.0F, -2.9695F, -1.1476F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1F, -1.0F, 1.7453F, 0.0F, 0.0F));

		PartDefinition t4 = t3.addOrReplaceChild("t4", CubeListBuilder.create(), PartPose.offset(0.0F, -0.3F, -4.0F));

		PartDefinition cube_r13 = t4.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(26, 13).addBox(-1.0F, -1.9544F, 0.026F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -0.1F, -0.4363F, 0.0F, 0.0F));

		PartDefinition t5 = t4.addOrReplaceChild("t5", CubeListBuilder.create(), PartPose.offset(0.0F, -1.4F, 0.7F));

		PartDefinition cube_r14 = t5.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(8, 26).addBox(-1.0F, -1.9544F, 0.026F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.7F, 2.0F, 1.5272F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(SeahorseRenderState state) {
		this.root.getAllParts().forEach(p -> {resetPose();});
		this.applyHeadRotation(state.yRot,state.xRot);

		this.idleAnimation.apply(state.idleAnimationState,state.ageInTicks,1);
	}

	private void applyHeadRotation(float headYaw, float headPitch) {
		headYaw = Mth.clamp(headYaw, -30f, 30f);
		headPitch = Mth.clamp(headPitch, -25f, 45);

		this.Head.yRot = headYaw * ((float)Math.PI / 180f);
		this.Head.xRot = headPitch *  ((float)Math.PI / 180f);
	}
}