package com.oryu514.teleportspells.screen;

import com.oryu514.teleportspells.blocks.ModBlocks;
import com.oryu514.teleportspells.blocks.entiity.EntityBlockTeleportpoint;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.SlotItemHandler;

public class TeleportpointMenu extends AbstractContainerMenu{

	public final EntityBlockTeleportpoint blockEntity;
	private final Level world;
	private final ContainerData data;
	
	public TeleportpointMenu(int id,Inventory inventory,FriendlyByteBuf extraData) {
		this(id,inventory,inventory.player.level().getBlockEntity(extraData.readBlockPos()),new SimpleContainerData(3));
		
	}

	public TeleportpointMenu(int id, Inventory inventory, BlockEntity entity2, ContainerData data) {
		super(ModMenuTypes.MENU_TELEPORTPOIN.get(),id);
		checkContainerSize(inventory, 3);
		blockEntity = ((EntityBlockTeleportpoint)entity2);
		this.world = inventory.player.level();
		this.data = data;
		
		addPlayerInventory(inventory);
		addPlayerHotbar(inventory);
		
		this.blockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER).ifPresent(IItemHandler -> {
			this.addSlot(new SlotItemHandler(IItemHandler, 0, 51, 15));
			this.addSlot(new SlotItemHandler(IItemHandler, 1, 51, 52));
			this.addSlot(new SlotItemHandler(IItemHandler, 2, 102, 34));
			
		});;
		
		addDataSlots(data);
		
	}
	
	public boolean isCrafting() {
		
		return data.get(0) > 0;
	}

	public int getScaledProgress() {
		
		int progress =this.data.get(0);
		int maxprogress =this.data.get(1);
		int progressPenSize =11;
		
		return maxprogress != 0 && progress != 0 ? progress * progressPenSize/maxprogress : 0;
	}
	

	private static final int HOTBAR_SLOT_COUNT = 9;
    private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
    private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = PLAYER_INVENTORY_COLUMN_COUNT * PLAYER_INVENTORY_ROW_COUNT;
    private static final int VANILLA_SLOT_COUNT = HOTBAR_SLOT_COUNT + PLAYER_INVENTORY_SLOT_COUNT;
    private static final int VANILLA_FIRST_SLOT_INDEX = 0;
    private static final int TE_INVENTORY_FIRST_SLOT_INDEX = VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT;

    // THIS YOU HAVE TO DEFINE!
    private static final int TE_INVENTORY_SLOT_COUNT = 3;  // must be the number of slots you have!
    @Override
    public ItemStack quickMoveStack(Player playerIn, int pIndex) {
        Slot sourceSlot = slots.get(pIndex);
        if (sourceSlot == null || !sourceSlot.hasItem()) return ItemStack.EMPTY;  //EMPTY_ITEM
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copyOfSourceStack = sourceStack.copy();

        // Check if the slot clicked is one of the vanilla container slots
        if (pIndex < VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT) {
            // This is a vanilla container slot so merge the stack into the tile inventory
            if (!moveItemStackTo(sourceStack, TE_INVENTORY_FIRST_SLOT_INDEX, TE_INVENTORY_FIRST_SLOT_INDEX
                    + TE_INVENTORY_SLOT_COUNT, false)) {
                return ItemStack.EMPTY;  // EMPTY_ITEM
            }
        } else if (pIndex < TE_INVENTORY_FIRST_SLOT_INDEX + TE_INVENTORY_SLOT_COUNT) {
            // This is a TE slot so merge the stack into the players inventory
            if (!moveItemStackTo(sourceStack, VANILLA_FIRST_SLOT_INDEX, VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT, false)) {
                return ItemStack.EMPTY;
            }
        } else {
            System.out.println("Invalid slotIndex:" + pIndex);
            return ItemStack.EMPTY;
        }
        // If stack size == 0 (the entire stack was moved) set slot contents to null
        if (sourceStack.getCount() == 0) {
            sourceSlot.set(ItemStack.EMPTY);
        } else {
            sourceSlot.setChanged();
        }
        sourceSlot.onTake(playerIn, sourceStack);
        return copyOfSourceStack;
    }


	@Override
	public boolean stillValid(Player player) {
		
		return stillValid(ContainerLevelAccess.create(world, blockEntity.getBlockPos()),
				player,ModBlocks.BLOCK_TELEPORTPOINT.get());
	}

	private void addPlayerInventory(Inventory playerInventory) {
		for(int i = 0; i < 3; ++i) {
			for(int l = 0; l < 9;++l) {
				this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18 , 84 + i * 18));
			}
		}
	}
	
	private void addPlayerHotbar(Inventory playerInventory) {
		for(int i = 0; i < 9; ++i) {
			this.addSlot(new Slot(playerInventory, i,8 + i * 18, 142));
		}
	}

	
}
