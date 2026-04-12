package com.oryu514.teleportspells.items.status;

import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Rarity;

public class ModItemStatus {

	public static final Properties STATUS_ITEM_TELEPORTSPELL_SCROLL(){
		return new Properties()
				.durability(1)
				.rarity(Rarity.EPIC)
				.defaultDurability(1)
				;
		
	};
}
