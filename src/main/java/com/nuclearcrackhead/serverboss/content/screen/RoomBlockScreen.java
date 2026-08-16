package com.nuclearcrackhead.serverboss.content.screen;

import com.nuclearcrackhead.serverboss.content.packet.UpdateRoomBlockC2SPacket;
import com.nuclearcrackhead.serverboss.content.packet.UpdateRoomBlockS2CPacket;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

@OnlyIn(Dist.CLIENT)
public class RoomBlockScreen extends AbstractContainerScreen<RoomBlockScreenHandler> {
	private static final int textColor = 0xa0a0a0;

	private EditBox nameWidget;
	private EditBox mobListWidget;
	private EditBox xPosWidget;
	private EditBox yPosWidget;
	private EditBox zPosWidget;
	private EditBox xSizeWidget;
	private EditBox ySizeWidget;
	private EditBox zSizeWidget;
	private EditBox forceFieldListWidget;
	private Button showBoundingBoxWidget;
	private Button saveWidget;
	private Button cancelWidget;

	private boolean showingBounds = false;

	public RoomBlockScreen(RoomBlockScreenHandler handler, Inventory inventory, Component title) {
		super(handler, inventory, title);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
		super.extractRenderState(graphics, mouseX, mouseY, delta);

		int longWidth = this.width / 2;
		int longPos = this.width / 2 - longWidth / 2;
		int posWidth = longWidth / 3 - 8;

		graphics.text(this.font, "Room Name", longPos, 32, textColor, true);
		graphics.text(this.font, "Mob List", longPos, 68, textColor, true);
		graphics.text(this.font, "X Pos", longPos, 104, textColor, true);
		graphics.text(this.font, "Y Pos", longPos + posWidth + 8, 104, textColor, true);
		graphics.text(this.font, "Z Pos", longPos + posWidth * 2 + 16, 104, textColor, true);
		graphics.text(this.font, "X Size", longPos, 140, textColor, true);
		graphics.text(this.font, "Y Size", longPos + posWidth + 8, 140, textColor, true);
		graphics.text(this.font, "Z Size", longPos + posWidth * 2 + 16, 140, textColor, true);
		graphics.text(this.font, "Forcefield List", longPos, 176, textColor, true);
	}

	@Override
	protected void init() {
		super.init();

		int longWidth = this.width / 2;
		int longPos = this.width / 2 - longWidth / 2;
		int posWidth = longWidth / 3 - 8;
		int zPos = posWidth * 2 + 16;

		nameWidget = new EditBox(this.font, longPos, 40, longWidth, 20, Component.empty());
		mobListWidget = new EditBox(this.font, longPos, 76, longWidth, 20, Component.empty());
		xPosWidget = new EditBox(this.font, longPos, 112, posWidth, 20, Component.empty());
		yPosWidget = new EditBox(this.font, longPos + posWidth + 8, 112, posWidth, 20, Component.empty());
		zPosWidget = new EditBox(this.font, longPos + zPos, 112, longWidth - zPos, 20, Component.empty());
		xSizeWidget = new EditBox(this.font, longPos, 148, posWidth, 20, Component.empty());
		ySizeWidget = new EditBox(this.font, longPos + posWidth + 8, 148, posWidth, 20, Component.empty());
		zSizeWidget = new EditBox(this.font, longPos + zPos, 148, longWidth - zPos, 20, Component.empty());
		forceFieldListWidget = new EditBox(this.font, longPos, 184, longWidth, 20, Component.empty());
		saveWidget = Button.builder(Component.literal("Save"), this::onSave).bounds(longPos, 212, posWidth, 20).build();
		cancelWidget = Button.builder(Component.literal("Cancel"), this::onCancel).bounds(longPos + posWidth + 8, 212, posWidth, 20).build();
		showBoundingBoxWidget = Button.builder(Component.literal("Show Bounding Box"), this::showBounds).bounds(longPos + zPos, 212, longWidth - zPos, 20).build();

		this.addRenderableWidget(nameWidget);
		this.addRenderableWidget(mobListWidget);
		this.addRenderableWidget(xPosWidget);
		this.addRenderableWidget(yPosWidget);
		this.addRenderableWidget(zPosWidget);
		this.addRenderableWidget(xSizeWidget);
		this.addRenderableWidget(ySizeWidget);
		this.addRenderableWidget(zSizeWidget);
		this.addRenderableWidget(forceFieldListWidget);
		this.addRenderableWidget(saveWidget);
		this.addRenderableWidget(cancelWidget);
		this.addRenderableWidget(showBoundingBoxWidget);

		nameWidget.setMaxLength(500);
		mobListWidget.setMaxLength(500);
		forceFieldListWidget.setMaxLength(500);

		UpdateRoomBlockS2CPacket payload = this.getMenu().getPayload();
		if (payload != null) {
			nameWidget.setValue(payload.name());
			mobListWidget.setValue(payload.mobList());
			BlockPos pos = payload.roomPos();
			xPosWidget.setValue(Integer.toString(pos.getX()));
			yPosWidget.setValue(Integer.toString(pos.getY()));
			zPosWidget.setValue(Integer.toString(pos.getZ()));
			BlockPos size = payload.roomSize();
			xSizeWidget.setValue(Integer.toString(size.getX()));
			ySizeWidget.setValue(Integer.toString(size.getY()));
			zSizeWidget.setValue(Integer.toString(size.getZ()));
			forceFieldListWidget.setValue(payload.forceFieldList());
			showingBounds = payload.showBounds();
		}
	}

	private void onSave(Button button) {
		BlockPos target = this.getMenu().getPayload().targetPos();
		BlockPos roomPos = new BlockPos(parseInt(xPosWidget.getValue()), parseInt(yPosWidget.getValue()), parseInt(zPosWidget.getValue()));
		BlockPos roomSize = new BlockPos(parseInt(xSizeWidget.getValue()), parseInt(ySizeWidget.getValue()), parseInt(zSizeWidget.getValue()));
		UpdateRoomBlockC2SPacket packet = new UpdateRoomBlockC2SPacket(target, nameWidget.getValue(), mobListWidget.getValue(), roomPos, roomSize, this.showingBounds, forceFieldListWidget.getValue());
		ClientPacketDistributor.sendToServer(packet);
		this.onClose();
	}

	private void onCancel(Button button) {
		this.onClose();
	}

	private void showBounds(Button button) {
		showingBounds = !showingBounds;
	}

	private int parseInt(String string) {
		try {
			return Integer.parseInt(string);
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		if (this.minecraft.options.keyInventory.matches(event)) {
			return true;
		}
		return super.keyPressed(event);
	}
}
