package com.oryu514.teleportspells.tabs.data;

import com.oryu514.teleportspells.blocks.ModBlocks;
import com.oryu514.teleportspells.items.ModItems;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public class TeleportSpellMainTabs {

	public static final Item[] items = {
		Items.CHERRY_LOG,
		ModItems.ITEM_TELEPORTSLPELLSCROLL.get(),
		ModBlocks.BLOCK_TELEPORTPOINT.get().asItem()
	};
}
