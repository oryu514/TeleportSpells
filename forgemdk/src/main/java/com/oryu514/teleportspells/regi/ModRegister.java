package com.oryu514.teleportspells.regi;


import com.oryu514.teleportspells.blocks.ModBlocks;
import com.oryu514.teleportspells.blocks.entiity.ModBlockEntity;
import com.oryu514.teleportspells.items.ModItems;
import com.oryu514.teleportspells.screen.ModMenuTypes;
import com.oryu514.teleportspells.tabs.ModCreativemodeTabs;

import net.minecraftforge.eventbus.api.IEventBus;

public class ModRegister  {

	public ModRegister(IEventBus eventBus) {
		ModBlocks.BLOCKS.register(eventBus);
		ModBlockEntity.BLOCK_ENTITY_TYPES.register(eventBus);
		ModItems.ITEMS.register(eventBus);
		ModCreativemodeTabs.MOD_TABS.register(eventBus);
		ModMenuTypes.MENUS.register(eventBus);
	}
	
}
