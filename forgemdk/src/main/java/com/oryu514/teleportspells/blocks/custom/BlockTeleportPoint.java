package com.oryu514.teleportspells.blocks.custom;

import javax.annotation.Nullable;

import com.oryu514.teleportspells.blocks.entiity.EntityBlockTeleportpoint;
import com.oryu514.teleportspells.blocks.entiity.ModBlockEntity;
import com.oryu514.teleportspells.blocks.status.ModBlockStatus;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.network.NetworkHooks;

public class BlockTeleportPoint extends BaseEntityBlock{
	public static final DirectionProperty FACING =  HorizontalDirectionalBlock.FACING;
	public static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 1.25,16);

	
	public BlockTeleportPoint() {
		super(ModBlockStatus.STATUS_BLOCK_TELEPORTPOIT);
	}
	
	
	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos,
			CollisionContext context) {
		
		return SHAPE;
	}
	
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
		
	}
	
	@Override
	public void onRemove(BlockState state1, Level world, BlockPos pos, BlockState tostate,
			boolean moving) {
		if(state1.getBlock() != tostate.getBlock()) {
			BlockEntity blockentity = world.getBlockEntity(pos);
			if (blockentity instanceof EntityBlockTeleportpoint) {
				((EntityBlockTeleportpoint)blockentity).drops();
			}
		}
		super.onRemove(state1, world, pos, tostate, moving);
	}
	
	@Override
	public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (!world.isClientSide()) {
			BlockEntity entity = world.getBlockEntity(pos);
			if (entity instanceof EntityBlockTeleportpoint) {
				NetworkHooks.openScreen(((ServerPlayer)player),((EntityBlockTeleportpoint)entity),pos);
			}else {
				throw new IllegalStateException("Our Container provider is missing!");
			}
		}
		return InteractionResult.sidedSuccess(world.isClientSide());
	}
	
	@Nullable
	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		
		return new EntityBlockTeleportpoint(pos,state);//new TeleportPointEntity(pos, state);
	}
	
	
	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level world, BlockState state,
			BlockEntityType<T> blockEntityType) {
		
		if (world.isClientSide()) {
			return null;
		}
		return createTickerHelper(blockEntityType,ModBlockEntity.ENTITYBLOCK_TELEPORTPOINT.get(),
				(world1,pos,state1,BlockEntity) -> BlockEntity.tick(world1,pos,state));
	}
}
