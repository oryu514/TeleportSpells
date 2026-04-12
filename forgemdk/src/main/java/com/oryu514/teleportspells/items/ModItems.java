package com.oryu514.teleportspells.items;

import com.oryu514.teleportspells.items.status.ModItemStatus;
import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems{

	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TeleportSpellsMod.MOD_ID);
	
	public static final RegistryObject<Item> ITEM_TELEPORTSLPELL_SCROLL = 
			ITEMS.register("teleportspellscroll",()-> new Item(ModItemStatus.STATUS_ITEM_TELEPORTSPELL_SCROLL()));
	
	
	
	
}
