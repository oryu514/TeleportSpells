package com.oryu514.teleportspells.blocks.custom;

import javax.annotation.Nullable;

import com.oryu514.teleportspells.blocks.status.ModBlockStatus;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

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
	
	@Nullable
	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		
		return null;//new TeleportPointEntity(pos, state);
	}
	
	
}
