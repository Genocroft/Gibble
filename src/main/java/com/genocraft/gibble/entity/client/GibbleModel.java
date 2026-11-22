package com.genocraft.gibble.entity.client;

import com.genocraft.gibble.entity.entity.GibbleEntity;
import com.genocraft.gibble.gibble;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class GibbleModel<T extends GibbleEntity> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(gibble.MOD_ID, "gibble"), "main");
	private final ModelPart Gibble;
	private final ModelPart Torso;
	private final ModelPart Antenna;
	private final ModelPart Eyes;
	private final ModelPart Mouth;

	public GibbleModel(ModelPart root) {
		this.Gibble = root.getChild("Gibble");
		this.Torso = this.Gibble.getChild("Torso");
		this.Antenna = this.Gibble.getChild("Antenna");
		this.Eyes = this.Gibble.getChild("Eyes");
		this.Mouth = this.Gibble.getChild("Mouth");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Gibble = partdefinition.addOrReplaceChild("Gibble", CubeListBuilder.create(), PartPose.offset(0.0F, 17.9722F, 1.6333F));

		PartDefinition Torso = Gibble.addOrReplaceChild("Torso", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 16).addBox(-5.0F, -3.0F, -3.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(14, 16).addBox(4.0F, -3.0F, -3.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0278F, -1.3667F));

		PartDefinition cube_r1 = Torso.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(14, 28).addBox(0.0F, -3.0F, -3.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 1.5708F, 0.0F, 1.5708F));

		PartDefinition cube_r2 = Torso.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 28).addBox(0.0F, -3.0F, -3.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition Antenna = Gibble.addOrReplaceChild("Antenna", CubeListBuilder.create().texOffs(28, 16).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(28, 20).addBox(-0.5F, 1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.9722F, -1.3667F));

		PartDefinition Eyes = Gibble.addOrReplaceChild("Eyes", CubeListBuilder.create().texOffs(28, 24).addBox(1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(28, 25).addBox(-3.0F, -1.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0278F, -5.6333F));

		PartDefinition Mouth = Gibble.addOrReplaceChild("Mouth", CubeListBuilder.create().texOffs(28, 23).addBox(-1.5F, -1.8333F, -6.8F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.8611F, 1.3667F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int colors) {
		Gibble.render(poseStack, vertexConsumer, packedLight, packedOverlay, colors);
	}

	@Override
	public ModelPart root() {
		return Gibble;
	}

	@Override
	public void setupAnim(T t, float v, float v1, float v2, float v3, float v4) {

	}
}