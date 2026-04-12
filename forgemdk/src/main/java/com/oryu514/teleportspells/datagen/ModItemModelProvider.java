package com.oryu514.teleportspells.datagen;

import com.oryu514.teleportspells.items.ModItems;
import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {

	public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
		super(output, TeleportSpellsMod.MOD_ID, existingFileHelper);
		
	}

	@Override
	protected void registerModels() {
		this.basicItem(ModItems.ITEM_TELEPORTSLPELL_SCROLL.get());
		
	}

	private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
		return withExistingParent(item.getId().getPath(),
				new ResourceLocation("item/generated")).texture("layer0", 
				new ResourceLocation(TeleportSpellsMod.MOD_ID,"item/"+ item.getId().getPath()));
		
	}
}
