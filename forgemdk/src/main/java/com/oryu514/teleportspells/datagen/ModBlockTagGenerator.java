package com.oryu514.teleportspells.datagen;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModBlockTagGenerator extends BlockTagsProvider {

	public ModBlockTagGenerator(PackOutput output, CompletableFuture<Provider> lookupProvider,
			@Nullable ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, TeleportSpellsMod.MOD_ID, existingFileHelper);
		
	}

	@Override
	protected void addTags(Provider provider) {
		this.tag(null);
		
	}

	
}
