package com.oryu514.teleportspells.blocks.status;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class ModBlockStatus {

	public static final Properties STATUS_BLOCK_TELEPORTPOIT = Properties.of().copy(Blocks.NETHERITE_BLOCK)
		.explosionResistance(Blocks.BEDROCK.getExplosionResistance()).sound(SoundType.GLASS).lightLevel((a)-> 8);
	
}
