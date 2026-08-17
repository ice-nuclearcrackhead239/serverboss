package com.nuclearcrackhead.serverboss.content.block;

import com.nuclearcrackhead.serverboss.content.packet.UpdateRoomBlockC2SPacket;
import com.nuclearcrackhead.serverboss.content.packet.UpdateRoomBlockS2CPacket;
import com.nuclearcrackhead.serverboss.content.entity.ILivingEntityMixin;
import com.nuclearcrackhead.serverboss.registry.ModBlockEntityTypes;
import com.nuclearcrackhead.serverboss.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.entity.BoundingBoxRenderable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class RoomBlockEntity extends BlockEntity implements MenuProvider, BoundingBoxRenderable {
	public String roomName = "";
	public String mobList = "";
	public String forceFieldList = "";
	public BlockPos offset = new BlockPos(0, 1, 0);
	public Vec3i size = Vec3i.ZERO;
	public boolean showBoundingBox = false;

	public long activeDuration = 0;
	public ArrayList<UUID> safePlayers = new ArrayList<UUID>();
	public ArrayList<LivingEntity> activeMobs = new ArrayList<LivingEntity>();
	public ArrayList<BlockPos> safeSpots = new ArrayList<BlockPos>();
	public HashMap<UUID, Vec3> playerVelocities = new HashMap<UUID, Vec3>();

	public RoomBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntityTypes.ROOM_BLOCK.get(), pos, state);
	}

	@Override
	public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
		return new com.nuclearcrackhead.serverboss.content.screen.RoomBlockScreenHandler(containerId);
	}

	@Override
	public void writeClientSideData(AbstractContainerMenu menu, RegistryFriendlyByteBuf buffer) {
		BlockPos roomSize = new BlockPos(size);
		buffer.writeBlockPos(this.worldPosition);
		buffer.writeUtf(roomName);
		buffer.writeUtf(mobList);
		buffer.writeBlockPos(offset);
		buffer.writeBlockPos(roomSize);
		buffer.writeBoolean(showBoundingBox);
		buffer.writeUtf(forceFieldList);
	}

	@Override
	public Component getDisplayName() {
		return Component.translatable(getBlockState().getBlock().getDescriptionId());
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.putString("roomName", roomName);
		output.putString("mobList", mobList);
		output.putString("forceFieldList", forceFieldList);
		output.putInt("posX", offset.getX());
		output.putInt("posY", offset.getY());
		output.putInt("posZ", offset.getZ());
		output.putInt("sizeX", size.getX());
		output.putInt("sizeY", size.getY());
		output.putInt("sizeZ", size.getZ());
		output.putBoolean("showBoundingBox", showBoundingBox);
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		roomName = input.getStringOr("roomName", "");
		mobList = input.getStringOr("mobList", "");
		forceFieldList = input.getStringOr("forceFieldList", "");
		offset = new BlockPos(input.getIntOr("posX", 0), input.getIntOr("posY", 1), input.getIntOr("posZ", 0));
		size = new Vec3i(input.getIntOr("sizeX", 0), input.getIntOr("sizeY", 0), input.getIntOr("sizeZ", 0));
		showBoundingBox = input.getBooleanOr("showBoundingBox", false);
	}

	@Override
	public net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ClientGamePacketListener> getUpdatePacket() {
		return net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket.create(this);
	}

	@Override
	public net.minecraft.nbt.CompoundTag getUpdateTag(net.minecraft.core.HolderLookup.Provider registries) {
		return saveWithoutMetadata(registries);
	}

	public void updateBlockstate() {
		int underscoreIndex = roomName.indexOf("_");
		if (underscoreIndex == -1) {
			level.setBlock(worldPosition, level.getBlockState(worldPosition).setValue(RoomBlock.MODE, RoomBlockMode.NORMAL), 3);
			return;
		}
		String roomType = roomName.substring(0, underscoreIndex);
		switch (roomType) {
			case "room" -> level.setBlock(worldPosition, level.getBlockState(worldPosition).setValue(RoomBlock.MODE, RoomBlockMode.NORMAL), 3);
			case "kill" -> level.setBlock(worldPosition, level.getBlockState(worldPosition).setValue(RoomBlock.MODE, RoomBlockMode.KILL), 3);
			case "deny" -> level.setBlock(worldPosition, level.getBlockState(worldPosition).setValue(RoomBlock.MODE, RoomBlockMode.DENY), 3);
			case "secret" -> level.setBlock(worldPosition, level.getBlockState(worldPosition).setValue(RoomBlock.MODE, RoomBlockMode.SECRET), 3);
			case "warp" -> level.setBlock(worldPosition, level.getBlockState(worldPosition).setValue(RoomBlock.MODE, RoomBlockMode.WARP), 3);
			case "vkill" -> level.setBlock(worldPosition, level.getBlockState(worldPosition).setValue(RoomBlock.MODE, RoomBlockMode.VKILL), 3);
			case "drop" -> level.setBlock(worldPosition, level.getBlockState(worldPosition).setValue(RoomBlock.MODE, RoomBlockMode.KILL), 3);
			default -> level.setBlock(worldPosition, level.getBlockState(worldPosition).setValue(RoomBlock.MODE, RoomBlockMode.NORMAL), 3);
		}
	}

	public void update(UpdateRoomBlockC2SPacket packet) {
		roomName = packet.name();
		mobList = packet.mobList();
		forceFieldList = packet.forceFieldList();
		offset = new BlockPos(packet.roomPos());
		size = new BlockPos(packet.roomSize());
		showBoundingBox = packet.showBounds();
		this.setChanged();

		BlockState state = this.level.getBlockState(packet.targetPos());
		level.sendBlockUpdated(packet.targetPos(), state, state, 0);

		updateBlockstate();
	}

	public void setForcefield(BlockPos pos, boolean closed) {
		BlockState state = level.getBlockState(pos);
		if (state.getBlock() instanceof ForcefieldBlock) {
			if (state.getValue(ForcefieldBlock.OPEN) == !closed) return;
			level.setBlock(pos, state.setValue(ForcefieldBlock.OPEN, !closed), 3);
			setForcefield(pos.above(), closed);
			setForcefield(pos.below(), closed);
			setForcefield(pos.north(), closed);
			setForcefield(pos.east(), closed);
			setForcefield(pos.south(), closed);
			setForcefield(pos.west(), closed);
		}
	}

	public void setForcefields(boolean closed) {
		String[] forceFieldArray = forceFieldList.split(",");
		BlockPos[] posArray = new BlockPos[forceFieldArray.length];
		for (int i = 0; i < forceFieldArray.length; i++) {
			String strPos = forceFieldArray[i];
			String[] coords = strPos.split(" ");
			if (coords.length != 3) return;
			BlockPos pos = new BlockPos(parseInt(coords[0]), parseInt(coords[1]), parseInt(coords[2]));
			posArray[i] = pos;
		}
		for (BlockPos pos : posArray) {
			setForcefield(pos, closed);
		}
	}

	public boolean inRoom(Entity entity) {
		Vec3 pos = entity.position().subtract(new Vec3(offset.getX() + this.worldPosition.getX(), offset.getY() + this.worldPosition.getY(), offset.getZ() + this.worldPosition.getZ()));
		if (pos.x < 0 || pos.y < 0 || pos.z < 0) return false;
		if (pos.x > size.getX() || pos.y > size.getY() || pos.z > size.getZ()) return false;
		return true;
	}

	public Optional<BlockPos> getSpawnPos() {
		if (safeSpots.isEmpty()) {
			return Optional.empty();
		}
		int index = this.level.getRandom().nextInt(safeSpots.size());
		return Optional.of(safeSpots.get(index));
	}

	public void calcSafeSpots() {
		safeSpots.clear();

		int xOff = offset.getX() + this.worldPosition.getX();
		int yOff = offset.getY() + this.worldPosition.getY();
		int zOff = offset.getZ() + this.worldPosition.getZ();

		int xSize = size.getX();
		int ySize = size.getY();
		int zSize = size.getZ();

		for (int i = 0; i < xSize; i++) {
			for (int j = 0; j < zSize; j++) {
				BlockPos pos = new BlockPos(i + xOff, yOff, j + zOff);
				for (int k = 0; k < ySize; k++) {
					if (level.isEmptyBlock(pos)) {
						safeSpots.add(pos);
						continue;
					}
				}
			}
		}
	}

	public void spawnMobs() {
		calcSafeSpots();

		String[] mobArray = mobList.split(",");
		for (String mobId : mobArray) {
			Identifier id = Identifier.tryParse(mobId);
			if (id == null) continue;
			EntityType<?> entityType = BuiltInRegistries.ENTITY_TYPE.getValue(id);
			if (entityType == null) continue;

			Optional<BlockPos> spawnPosOptional = getSpawnPos();
			if (spawnPosOptional.isEmpty()) return;

			ServerLevel serverLevel = (ServerLevel) this.level;
			Entity entity = entityType.spawn(serverLevel, spawnPosOptional.get(), EntitySpawnReason.MOB_SUMMONED);
			if (entity instanceof LivingEntity livingEntity) {
				activeMobs.add(livingEntity);
			}
		}
	}

	public void playEnterSound(Player player) {
		player.playSound(SoundEvents.NOTE_BLOCK_DIDGERIDOO.value(), 2, 0);
		player.playSound(ModSounds.MISC_ERROR.get(), 2, 0);
	}

	public void playOverSound(Player player) {
		player.playSound(SoundEvents.NOTE_BLOCK_BELL.value(), 2, 0);
		player.playSound(SoundEvents.NOTE_BLOCK_BELL.value(), 2, 1);
		player.playSound(SoundEvents.NOTE_BLOCK_BELL.value(), 2, 2);
		player.playSound(SoundEvents.BELL_BLOCK, 2, 0);
		player.playSound(SoundEvents.BELL_BLOCK, 2, 1);
		player.playSound(SoundEvents.BELL_BLOCK, 2, 2);
		player.playSound(SoundEvents.WITHER_AMBIENT, 2, 0);
	}

	public void playSecretSound(Player player) {
		player.playSound(ModSounds.MISC_SECRET.get(), 2, 1);
		player.sendOverlayMessage(Component.literal("You have unveiled a sneaky secret!"));
	}

	public static void tick(Level level, BlockPos pos, BlockState state, RoomBlockEntity blockEntity) {
		int underscoreIndex = blockEntity.roomName.indexOf("_");
		if (underscoreIndex == -1) {
			blockEntity.roomTick(level, pos, state);
			return;
		}
		String roomType = blockEntity.roomName.substring(0, underscoreIndex);
		switch (roomType) {
			case "room" -> blockEntity.roomTick(level, pos, state);
			case "kill" -> blockEntity.killTick(level, pos, state);
			case "deny" -> blockEntity.denyTick(level, pos, state);
			case "secret" -> blockEntity.secretTick(level, pos, state);
			case "warp" -> blockEntity.warpTick(level, pos, state);
			case "vkill" -> blockEntity.vkillTick(level, pos, state);
			case "drop" -> blockEntity.dropTick(level, pos, state);
		}
	}

	public void roomTick(Level level, BlockPos pos, BlockState state) {
		for (Player player : level.players()) {
			ServerPlayer serverPlayer = (ServerPlayer) player;
			if (serverPlayer.gameMode.isSurvival() && !safePlayers.contains(player.getUUID())) {
				if (inRoom(player)) {
					if (activeDuration == 0) {
						setForcefields(true);
						activeDuration = 1;
						playEnterSound(player);
					}
					safePlayers.add(player.getUUID());
				}
			}
		}
		if (activeDuration > 0) {
			if (activeDuration == 40) {
				spawnMobs();
			} else if (activeDuration > 40) {
				for (int i = 0; i < activeMobs.size(); i++) {
					LivingEntity livingEntity = activeMobs.get(i);
					if (livingEntity.isDeadOrDying()) {
						activeMobs.remove(i);
						i--;
					}
				}
				if (activeMobs.isEmpty()) {
					setForcefields(false);
					activeDuration = 0;
					for (Player player : level.players()) {
						if (inRoom(player)) {
							playOverSound(player);
						}
					}
					return;
				}
			}
			activeDuration++;
		}
	}

	public void killTick(Level level, BlockPos pos, BlockState state) {
		for (Player player : level.players()) {
			ServerPlayer serverPlayer = (ServerPlayer) player;
			if (inRoom(player) && player.isAlive() && serverPlayer.gameMode.isSurvival()) {
				player.kill((ServerLevel) level);
			}
		}
	}

	public void denyTick(Level level, BlockPos pos, BlockState state) {
		for (Player player : level.players()) {
			ServerPlayer serverPlayer = (ServerPlayer) player;
			if (inRoom(player) && serverPlayer.gameMode.isSurvival()) {
				Vec3 playerVelocity = player.getDeltaMovement();
				Vec3 velocity;
				if (!playerVelocities.containsKey(player.getUUID())) {
					velocity = playerVelocity.with(Direction.Axis.Y, 0.0).normalize().scale(-0.5).with(Direction.Axis.Y, 0.25);
					playerVelocities.put(player.getUUID(), velocity);
				} else {
					velocity = playerVelocities.get(player.getUUID());
				}
				player.setDeltaMovement(velocity);
			}
			if (!inRoom(player) && playerVelocities.containsKey(player.getUUID())) {
				playerVelocities.remove(player.getUUID());
			}
		}
	}

	public void secretTick(Level level, BlockPos pos, BlockState state) {
		for (Player player : level.players()) {
			if (inRoom(player) && !safePlayers.contains(player.getUUID())) {
				playSecretSound(player);
				safePlayers.add(player.getUUID());
			}
		}
	}

	public void warpTick(Level level, BlockPos pos, BlockState state) {
		String[] coords = mobList.split(" ");
		if (coords.length != 3) return;
		for (Player player : level.players()) {
			ServerPlayer serverPlayer = (ServerPlayer) player;
			if (inRoom(player) && serverPlayer.gameMode.isSurvival()) {
				player.teleportTo(parseDouble(coords[0]), parseDouble(coords[1]), parseDouble(coords[2]));
			}
		}
	}

	public void vkillTick(Level level, BlockPos pos, BlockState state) {
		Vec3 min = new Vec3(offset.getX() + pos.getX(), offset.getY() + pos.getY(), offset.getZ() + pos.getZ());
		Vec3 max = new Vec3(offset.getX() + pos.getX() + size.getX(), offset.getY() + pos.getY() + size.getY(), offset.getZ() + pos.getZ() + size.getZ());
		AABB box = new AABB(min, max);
		List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, box, EntitySelector.LIVING_ENTITY_STILL_ALIVE);
		for (LivingEntity entity : entities) {
			if (!(entity instanceof Player)) {
				entity.kill((ServerLevel) level);
			}
		}
	}

	public void dropTick(Level level, BlockPos pos, BlockState state) {
		for (int i = 0; i < safePlayers.size(); i++) {
			Player player = level.getPlayerByUUID(safePlayers.get(i));
			if (!inRoom(player)) {
				safePlayers.remove(i);

				ILivingEntityMixin livingEntity = (ILivingEntityMixin) (Object) player;
				livingEntity.setFallImmune(false);
			}
		}
		for (Player player : level.players()) {
			if (inRoom(player)) {
				ILivingEntityMixin livingEntity = (ILivingEntityMixin) (Object) player;
				livingEntity.setFallImmune(true);

				safePlayers.add(player.getUUID());
			}
		}
	}

	public BoundingBoxRenderable.RenderableBox getRenderableBox() {
		return new BoundingBoxRenderable.RenderableBox(offset, size);
	}
 
	public BoundingBoxRenderable.Mode renderMode() {
		if (showBoundingBox) {
			return BoundingBoxRenderable.Mode.BOX;
		} else {
			return BoundingBoxRenderable.Mode.NONE;
		}
	}

	public int parseInt(String string) {
		try {
			return Integer.parseInt(string);
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	public double parseDouble(String string) {
		try {
			return Double.parseDouble(string);
		} catch (NumberFormatException e) {
			return 0;
		}
	}
}
