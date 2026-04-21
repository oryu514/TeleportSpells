package com.oryu514.teleportspells.blocks.entiity;

import com.oryu514.teleportspells.blocks.ModBlocks;
import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntity {

	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = 
			DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, TeleportSpellsMod.MOD_ID);
	
	
	public static final RegistryObject<BlockEntityType<EntityBlockTeleportpoint>> ENTITYBLOCK_TELEPORTPOINT= 
			BLOCK_ENTITY_TYPES.register("entityblock_teleportpoint",
				()-> BlockEntityType.Builder.of(EntityBlockTeleportpoint::new,
						ModBlocks.BLOCK_TELEPORTPOINT.get()).build(null));
	
	
}
