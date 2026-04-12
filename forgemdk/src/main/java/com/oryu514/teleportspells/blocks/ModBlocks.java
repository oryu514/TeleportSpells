package com.oryu514.teleportspells.blocks;

import java.util.function.Supplier;

import com.oryu514.teleportspells.blocks.custom.BlockTeleportPoint;
import com.oryu514.teleportspells.items.ModItems;
import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {

	public static final DeferredRegister<Block> BLOCKS =
			DeferredRegister.create(ForgeRegistries.BLOCKS, TeleportSpellsMod.MOD_ID);
	
	private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block){
		RegistryObject<T> toReturn = BLOCKS.register(name, block);
		registerBlockItem(name, toReturn);
		return toReturn;
		
	}
	private static <T extends Block> RegistryObject<Item> registerBlockItem(String name ,RegistryObject<T> block){
		return ModItems.ITEMS.register(name, ()-> new BlockItem(block.get(),new Item.Properties()));
	}
	
	
	public static final RegistryObject<Block> BLOCK_TELEPORTPOINT = 
			registerBlock("block_teleportpoint", BlockTeleportPoint::new);
	
}
