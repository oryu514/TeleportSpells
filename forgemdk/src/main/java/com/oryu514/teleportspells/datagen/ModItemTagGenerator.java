package com.oryu514.teleportspells.datagen;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModItemTagGenerator extends ItemTagsProvider{

	

	public ModItemTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> LookUpProvider,
			CompletableFuture<TagLookup<Block>> blockTag,
			@Nullable ExistingFileHelper existingFileHelper) {
		super(output, LookUpProvider, blockTag, TeleportSpellsMod.MOD_ID, existingFileHelper);
		// TODO 自動生成されたコンストラクター・スタブ
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		
		
	}
	
	

	
	
	
	
}
