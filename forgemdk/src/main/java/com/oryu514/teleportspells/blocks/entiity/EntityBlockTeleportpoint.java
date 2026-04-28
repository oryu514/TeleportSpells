package com.oryu514.teleportspells.blocks.entiity;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import com.oryu514.teleportspells.blocks.custom.BlockTeleportPoint;
import com.oryu514.teleportspells.items.ModItems;
import com.oryu514.teleportspells.main.TeleportSpellsMod;
import com.oryu514.teleportspells.screen.TeleportpointMenu;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public class EntityBlockTeleportpoint extends BlockEntity implements MenuProvider{

	private final ItemStackHandler itemHandler = new ItemStackHandler(3) ;
	Direction facing = getBlockState().getValue(BlockTeleportPoint.FACING);
	
	private static final int SCROLL_SLOT = 0;
	private static final int INK_SLOT = 1;
	private static final int OUTPUT_SLOT = 2;
	
	private LazyOptional<IItemHandler> lazyItemhandler = LazyOptional.empty();
	
	private final ContainerData data ;
	private int progress = 0;
	private int maxprogress = 100;
	
	@Override
	public <T> @NotNull LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
		if (cap == ForgeCapabilities.ITEM_HANDLER) {
			return lazyItemhandler.cast();
		}
		return super.getCapability(cap, side);
		
	}
	@Override
	public void onLoad() {
		
		super.onLoad();
		lazyItemhandler = LazyOptional.of(() -> itemHandler);
	}
	
	@Override
	public void invalidateCaps() {
		
		super.invalidateCaps();
	}
	
	public EntityBlockTeleportpoint( BlockPos pos, BlockState state) {
		super(ModBlockEntity.ENTITYBLOCK_TELEPORTPOINT.get(),pos,state);
		this.data = new ContainerData(){

			@Override
			public int get(int Index) {
				
				return switch (Index) {
					case 0 -> EntityBlockTeleportpoint.this.progress;
					case 1 -> EntityBlockTeleportpoint.this.maxprogress;
					default -> 0;
				};
			}

			@Override
			public void set(int Index, int value) {
				switch (Index) {
				case 0 -> EntityBlockTeleportpoint.this.progress = value;
				case 1 -> EntityBlockTeleportpoint.this.maxprogress = value;
				}
				
			}

			@Override
			public int getCount() {
				
				return 2;
			}
			
		};
	}
	
	public void drops() {
		SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
		for(int i = 0; i < itemHandler.getSlots(); i++) {
			inventory.setItem(i, itemHandler.getStackInSlot(i));
		}
		
		Containers.dropContents(this.level, this.worldPosition, inventory);
	}
	
	@Override
	public Component getDisplayName() {
		
		return Component.translatable("inventory"+TeleportSpellsMod.MOD_ID+"teleportpoint");
	}
	@Nullable
	@Override
	public AbstractContainerMenu createMenu(int ID, Inventory inventory, Player player) {
		
		return new TeleportpointMenu(ID, inventory, this, this.data);
	}

	@Override
	public void load(CompoundTag tag) {
		
		super.load(tag);
		itemHandler.deserializeNBT(tag.getCompound("inventory"));
		progress = tag.getInt("teleportpoint.progress");
	}

	
	@Override
	protected void saveAdditional(CompoundTag tag) {
		tag.put("inventory", itemHandler.serializeNBT());
		tag.putInt("teleportpoint.progress", progress);
		super.saveAdditional(tag);
	}

	public void tick(Level world1, BlockPos pos, BlockState state) {
		
		if(hasRecipe()) {
			increaseCraftingProgress();
			
			setChanged(world1,pos,state);
			
			if(hasProgressFinished()) {
				craftItem();
				resetProgress();
			}
		}else {
			resetProgress();
		}
	}

	private void resetProgress() {
		
		progress = 0;
	}

	private boolean hasProgressFinished() {
	
		return progress >= maxprogress;
	}

	private void increaseCraftingProgress() {
		
		progress++;
	}

	private void craftItem() {
		ItemStack result = new ItemStack(ModItems.ITEM_TELEPORTSLPELLSCROLL.get(),1);
		
		this.itemHandler.setStackInSlot(OUTPUT_SLOT, new ItemStack(ModItems.ITEM_TELEPORTSLPELLSCROLL.get()));
	}
	
	private boolean hasRecipe() {
		boolean hasCraftingItem = this.itemHandler.getStackInSlot(SCROLL_SLOT).getItem()
				== ModItems.ITEM_TELEPORTSLPELLSCROLL.get();
		boolean hasCraftingItemMaterial = this.itemHandler.getStackInSlot(OUTPUT_SLOT).getItem() == Items.INK_SAC;
		ItemStack rerult = new ItemStack(ModItems.ITEM_TELEPORTSLPELLSCROLL.get());
		
		return hasCraftingItem && hasCraftingItemMaterial && canInsertAmountIntoOutputSlot();
	}

	private boolean canInsertAmountIntoOutputSlot() {
		
		return this.itemHandler.getStackInSlot(OUTPUT_SLOT).isEmpty();
	}
	
	private boolean canInsertAmountIntoOutputSlot(int itemcount) {
		
		return this.itemHandler.getStackInSlot(OUTPUT_SLOT).getCount() + 
				itemcount <= this.itemHandler.getStackInSlot(OUTPUT_SLOT).getMaxStackSize();
	}
}
