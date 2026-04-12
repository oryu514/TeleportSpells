package com.oryu514.teleportspells.util;

import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {

	public static class Blocks {
		
//		public static final TagKey<Block> samplekey = tag("sampleName");
//		
//		private static TagKey<Block> tag(String name){
//			return BlockTags.create(new ResourceLocation(TeleportSpellsMod.MOD_ID,name));
//		}
	}
	
	public static class Items {
		
		public static final TagKey<Item> INK = tag("ink");
		
		private static TagKey<Item> tag(String name){
			return ItemTags.create(new ResourceLocation(TeleportSpellsMod.MOD_ID,name));
		}
	}
}
