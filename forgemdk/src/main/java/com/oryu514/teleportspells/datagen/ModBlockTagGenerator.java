package com.oryu514.teleportspells.datagen;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import com.oryu514.teleportspells.blocks.ModBlocks;
import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModBlockTagGenerator extends BlockTagsProvider {

	public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
			@Nullable ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, TeleportSpellsMod.MOD_ID, existingFileHelper);
		
	}

	@Override
	protected void addTags(HolderLookup.Provider  provider) {
		
		
		this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
		.add(ModBlocks.BLOCK_TELEPORTPOINT.get()
//				ModBlocks.BLOCK_TEST_OBJECT.get()
				);
		
		
		
		this.tag(BlockTags.NEEDS_DIAMOND_TOOL);
		this.tag(BlockTags.NEEDS_IRON_TOOL);
		this.tag(BlockTags.NEEDS_STONE_TOOL);
		this.tag(Tags.Blocks.NEEDS_NETHERITE_TOOL);
		this.tag(Tags.Blocks.NEEDS_GOLD_TOOL);
		
	}

	
}
