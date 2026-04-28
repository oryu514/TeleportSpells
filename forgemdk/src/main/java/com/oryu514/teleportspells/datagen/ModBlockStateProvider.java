package com.oryu514.teleportspells.datagen;

import com.oryu514.teleportspells.blocks.ModBlocks;
import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider  extends BlockStateProvider{

	public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
		super(output, TeleportSpellsMod.MOD_ID, exFileHelper);
		
	}

	@Override
	protected void registerStatesAndModels() {
//		blockWithItem(ModBlocks.BLOCK_TEST_OBJECT);
		simpleBlockWithItem(ModBlocks.BLOCK_TELEPORTPOINT.get(),
				new ModelFile.UncheckedModelFile(modLoc("block/block_teleportpoint")));
		
	}

	private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
		simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
	}
	
	
	
}
