package com.oryu514.teleportspells.blocks.entiity;

import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBlockEntity {

	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = 
			DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, TeleportSpellsMod.MOD_ID);
	
	
	
}
