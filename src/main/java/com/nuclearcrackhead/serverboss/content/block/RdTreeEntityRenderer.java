package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.nuclearcrackhead.serverboss.SVBCR;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.AABB;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class RdTreeEntityRenderer implements BlockEntityRenderer<RdTree, BlockEntityRenderState> {

	public static final Identifier TEXTURE = SVBCR.of("textures/block/rd_tree.png");
	public static final ModelLayerLocation LAYER = new ModelLayerLocation(SVBCR.of("rd_tree"), "main");

	private final ModelPart root;

	public RdTreeEntityRenderer(BlockEntityRendererProvider.Context context) {
		this.root = context.bakeLayer(LAYER);
	}

	@Override
	public BlockEntityRenderState createRenderState() {
		return new BlockEntityRenderState();
	}

	@Override
	public void submit(BlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
		poseStack.pushPose();
		poseStack.translate(0.5F, 1.5F, 0.5F);
		poseStack.mulPose(Axis.XP.rotationDegrees(180));
		submitNodeCollector.submitModelPart(this.root, poseStack, RenderTypes.entityTranslucent(TEXTURE), state.lightCoords, OverlayTexture.NO_OVERLAY, null);
		poseStack.popPose();
	}

	@Override
	public AABB getRenderBoundingBox(RdTree blockEntity) {
		BlockPos pos = blockEntity.getBlockPos();
		return new AABB(pos.getX() - 6.0, pos.getY() - 3.0, pos.getZ() - 6.0, pos.getX() + 7.0, pos.getY() + 6.0, pos.getZ() + 7.0);
	}

	public static LayerDefinition getLayerDefinition() {
		MeshDefinition meshDefinition = new MeshDefinition();
		PartDefinition partDefinition = meshDefinition.getRoot();
		PartDefinition bb_main = partDefinition.addOrReplaceChild("bb_main", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
		bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, -128).addBox(0.0F, -64.0F, -64.0F, 0.0F, 128.0F, 128.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -64.0F, 0.0F, 0.0F, 0.7854F, 0.0F));
		bb_main.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, -128).addBox(0.0F, -64.0F, -64.0F, 0.0F, 128.0F, 128.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -64.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
		return LayerDefinition.create(meshDefinition, 256, 256);
	}
}
