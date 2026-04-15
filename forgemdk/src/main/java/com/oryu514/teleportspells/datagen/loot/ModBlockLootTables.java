package com.oryu514.teleportspells.datagen.loot;

import java.util.Set;

import com.oryu514.teleportspells.blocks.ModBlocks;

import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockLootTables extends BlockLootSubProvider{

	public ModBlockLootTables() {
		super(Set.of(), FeatureFlags.REGISTRY.allFlags());
		
	}

	
	@Override
	protected Iterable<Block> getKnownBlocks() {
		
		return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
	}

	@Override
	protected void generate() {
		this.dropSelf(ModBlocks.BLOCK_TELEPORTPOINT.get());
//		this.dropSelf(ModBlocks.BLOCK_TEST_OBJECT.get());
	}
}
