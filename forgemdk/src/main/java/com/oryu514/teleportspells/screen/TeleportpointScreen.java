package com.oryu514.teleportspells.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class TeleportpointScreen extends AbstractContainerScreen<TeleportpointMenu> {

	private static final ResourceLocation TEXTURE =
			new ResourceLocation(TeleportSpellsMod.MOD_ID,"textures/gui/teleportpointgui.png");
	
	public TeleportpointScreen(TeleportpointMenu Menu, Inventory inventory, Component Title) {
		super(Menu, inventory, Title);
		
	}
	
	@Override
	protected void init() {
		
		super.init();
		this.inventoryLabelX = 10000;
		this.inventoryLabelY = 10000;
		
	}
	
	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTick, int MouseX, int MouseY) {
		
		RenderSystem.setShader(GameRenderer::getPositionTexShader);
		RenderSystem.setShaderColor(1.0F,1.0F,1.0F,1.0F);
		RenderSystem.setShaderTexture(0,TEXTURE);
		int x = (this.width - this.imageWidth)/2;
		int y = (this.height - this.imageHeight)/2;
		
		guiGraphics.blit(TEXTURE, x, y, 0, 0, this.imageWidth	, this.imageHeight);
		
		renderProgressPen(guiGraphics,x,y);
	}

	private void renderProgressPen(GuiGraphics guiGraphics, int x, int y) {
		if (menu.isCrafting()) {
			guiGraphics.blit(TEXTURE, x+83, y+49, 177, 1,11, menu.getScaledProgress());
		}
		
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
		renderBackground(guiGraphics);
		super.render(guiGraphics, mouseY, mouseY, delta);
		renderTooltip(guiGraphics, mouseX, mouseY);
	}
}
