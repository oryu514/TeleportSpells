package com.oryu514.teleportspells.screen;

import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.network.IContainerFactory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenuTypes {

	public static final DeferredRegister<MenuType<?>> MENUS =
			DeferredRegister.create(ForgeRegistries.MENU_TYPES, TeleportSpellsMod.MOD_ID);
	
	public static final RegistryObject<MenuType<TeleportpointMenu>> MENU_TELEPORTPOIN =
			registerMenuType("menu_teleportpoint", TeleportpointMenu::new);
	
	private static <T extends AbstractContainerMenu>RegistryObject<MenuType<T>> registerMenuType(String name,IContainerFactory<T>factory){
		return MENUS.register(name, ()-> IForgeMenuType.create(factory));
	}
}
