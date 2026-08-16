package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.book.BookModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.EnchantTableRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jspecify.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public class BlackstonePedestalEntityRenderer implements BlockEntityRenderer<BlackstonePedestalEntity, BlackstonePedestalEntityRenderer.PedestalRenderState> {

	private static final BookModel.State BOOK_STATE = BookModel.State.forAnimation(0.0F, 0.1F, 0.9F, 1.2F);

	private final SpriteGetter sprites;
	private final BookModel bookModel;

	public BlackstonePedestalEntityRenderer(BlockEntityRendererProvider.Context context) {
		this.sprites = context.sprites();
		this.bookModel = new BookModel(context.bakeLayer(ModelLayers.BOOK));
	}

	@Override
	public PedestalRenderState createRenderState() {
		return new PedestalRenderState();
	}

	@Override
	public void extractRenderState(BlackstonePedestalEntity blockEntity, PedestalRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
		state.hasBook = blockEntity.getBlockState().getValue(BlackstonePedestal.HAS_BOOK);
		state.yRot = blockEntity.getBlockState().getValue(BlackstonePedestal.FACING).getClockWise().toYRot();
	}

	@Override
	public void submit(PedestalRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
		if (state.hasBook) {
			poseStack.pushPose();
			poseStack.translate(0.5F, 1.0625F, 0.5F);
			poseStack.mulPose(Axis.YP.rotationDegrees(-state.yRot));
			poseStack.mulPose(Axis.ZP.rotationDegrees(67.5F));
			poseStack.translate(0.0F, -0.125F, 0.0F);
			submitNodeCollector.submitModel(this.bookModel, BOOK_STATE, poseStack, state.lightCoords, OverlayTexture.NO_OVERLAY, -1, EnchantTableRenderer.BOOK_TEXTURE, this.sprites, 0, state.breakProgress);
			poseStack.popPose();
		}
	}

	@OnlyIn(Dist.CLIENT)
	public static class PedestalRenderState extends BlockEntityRenderState {
		public boolean hasBook;
		public float yRot;
	}
}
