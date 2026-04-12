package com.oryu514.teleportspells.tabs;



import com.oryu514.teleportspells.main.TeleportSpellsMod;
import com.oryu514.teleportspells.tabs.data.TeleportSpellMainTabs;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativemodeTabs {

	public static final DeferredRegister<CreativeModeTab> MOD_TABS 
	= DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TeleportSpellsMod.MOD_ID);
	
	public static final RegistryObject<CreativeModeTab> TELEPORTSPELL_TEBS = MOD_TABS.register("teleportspell_main_tabs", 
			()-> CreativeModeTab.builder().icon(()-> new ItemStack(Items.STONE))
			.title(Component.translatable("creativetab.teleportspell_main_tabs"))
			.displayItems((Parameters,Output)->{
				for (Item item:TeleportSpellMainTabs.items) {
					Output.accept(item);
				}
			})
			.build());
	
}
