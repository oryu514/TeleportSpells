package com.oryu514.teleportspells.main;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.oryu514.teleportspells.regi.ModRegister;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TeleportSpellsMod.MOD_ID)
public class TeleportSpellsMod {

	public static final String MOD_ID = "teleportspells";
	public static final Logger LOGGER = LogManager.getLogger();
	
	public TeleportSpellsMod() {
		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		
		LOGGER.info("runs teleportspells Success");
		MinecraftForge.EVENT_BUS.register(this);
	
		new ModRegister(modEventBus);
		
		
	}
}
