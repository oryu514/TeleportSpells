package com.oryu514.teleportspells.datagen;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModItemTagGenerator extends ItemTagsProvider{

	

	public ModItemTagGenerator(PackOutput output, CompletableFuture<Provider> lookupProvider,
			 CompletableFuture<TagLookup<Block>> p_275634_, @Nullable ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider,  p_275634_, TeleportSpellsMod.MOD_ID, existingFileHelper);
		
	}

	
		
	
	
	@Override
	protected void addTags(HolderLookup.Provider provider) {
		
		
	}
	
	

	
	
	
	
}
