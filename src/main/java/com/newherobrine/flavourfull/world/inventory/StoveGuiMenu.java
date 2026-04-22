package com.newherobrine.flavourfull.world.inventory;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import com.newherobrine.flavourfull.FlavourfullMod;
import com.newherobrine.flavourfull.init.FlavourfullModMenus;
import com.newherobrine.flavourfull.network.StoveGuiSlotMessage;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.SlotItemHandler;

public class StoveGuiMenu extends AbstractContainerMenu implements Supplier<Map<Integer, Slot>> {
   public static final HashMap<String, Object> guistate = new HashMap<>();
   public final Level world;
   public final Player entity;
   public int x;
   public int y;
   public int z;
   private IItemHandler internal;
   private final Map<Integer, Slot> customSlots = new HashMap<>();
   private boolean bound = false;

   public StoveGuiMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
      super(FlavourfullModMenus.STOVE_GUI, id);
      this.entity = inv.player;
      this.world = inv.player.level;
      this.internal = new ItemStackHandler(9);
      BlockPos pos = null;
      if (extraData != null) {
         pos = extraData.readBlockPos();
         this.x = pos.getX();
         this.y = pos.getY();
         this.z = pos.getZ();
      }

      if (pos != null) {
         if (extraData.readableBytes() == 1) {
            byte hand = extraData.readByte();
            ItemStack itemstack;
            if (hand == 0) {
               itemstack = this.entity.getMainHandItem();
            } else {
               itemstack = this.entity.getOffhandItem();
            }

            itemstack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
               this.internal = capability;
               this.bound = true;
            });
         } else if (extraData.readableBytes() > 1) {
            extraData.readByte();
            Entity entity = this.world.getEntity(extraData.readVarInt());
            if (entity != null) {
               entity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                  this.internal = capability;
                  this.bound = true;
               });
            }
         } else {
            BlockEntity ent = inv.player != null ? inv.player.level.getBlockEntity(pos) : null;
            if (ent != null) {
               ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                  this.internal = capability;
                  this.bound = true;
               });
            }
         }
      }

      this.customSlots.put(0, this.addSlot(new SlotItemHandler(this.internal, 0, 38, 12) {
         public void onTake(Player entity, ItemStack stack) {
            super.onTake(entity, stack);
            StoveGuiMenu.this.slotChanged(0, 1, 0);
         }

         public void onQuickCraft(ItemStack a, ItemStack b) {
            super.onQuickCraft(a, b);
            StoveGuiMenu.this.slotChanged(0, 2, b.getCount() - a.getCount());
         }
      }));
      this.customSlots.put(1, this.addSlot(new SlotItemHandler(this.internal, 1, 56, 12) {
         public void onTake(Player entity, ItemStack stack) {
            super.onTake(entity, stack);
            StoveGuiMenu.this.slotChanged(1, 1, 0);
         }

         public void onQuickCraft(ItemStack a, ItemStack b) {
            super.onQuickCraft(a, b);
            StoveGuiMenu.this.slotChanged(1, 2, b.getCount() - a.getCount());
         }
      }));
      this.customSlots.put(2, this.addSlot(new SlotItemHandler(this.internal, 2, 74, 12) {
         public void onTake(Player entity, ItemStack stack) {
            super.onTake(entity, stack);
            StoveGuiMenu.this.slotChanged(2, 1, 0);
         }

         public void onQuickCraft(ItemStack a, ItemStack b) {
            super.onQuickCraft(a, b);
            StoveGuiMenu.this.slotChanged(2, 2, b.getCount() - a.getCount());
         }
      }));
      this.customSlots.put(3, this.addSlot(new SlotItemHandler(this.internal, 3, 38, 30) {
         public void onTake(Player entity, ItemStack stack) {
            super.onTake(entity, stack);
            StoveGuiMenu.this.slotChanged(3, 1, 0);
         }

         public void onQuickCraft(ItemStack a, ItemStack b) {
            super.onQuickCraft(a, b);
            StoveGuiMenu.this.slotChanged(3, 2, b.getCount() - a.getCount());
         }
      }));
      this.customSlots.put(4, this.addSlot(new SlotItemHandler(this.internal, 4, 56, 30) {
         public void onTake(Player entity, ItemStack stack) {
            super.onTake(entity, stack);
            StoveGuiMenu.this.slotChanged(4, 1, 0);
         }

         public void onQuickCraft(ItemStack a, ItemStack b) {
            super.onQuickCraft(a, b);
            StoveGuiMenu.this.slotChanged(4, 2, b.getCount() - a.getCount());
         }
      }));
      this.customSlots.put(5, this.addSlot(new SlotItemHandler(this.internal, 5, 74, 30) {
         public void onTake(Player entity, ItemStack stack) {
            super.onTake(entity, stack);
            StoveGuiMenu.this.slotChanged(5, 1, 0);
         }

         public void onQuickCraft(ItemStack a, ItemStack b) {
            super.onQuickCraft(a, b);
            StoveGuiMenu.this.slotChanged(5, 2, b.getCount() - a.getCount());
         }
      }));
      this.customSlots.put(6, this.addSlot(new SlotItemHandler(this.internal, 6, 16, 30) {
         public void onTake(Player entity, ItemStack stack) {
            super.onTake(entity, stack);
            StoveGuiMenu.this.slotChanged(6, 1, 0);
         }

         public void onQuickCraft(ItemStack a, ItemStack b) {
            super.onQuickCraft(a, b);
            StoveGuiMenu.this.slotChanged(6, 2, b.getCount() - a.getCount());
         }
      }));
      this.customSlots.put(7, this.addSlot(new SlotItemHandler(this.internal, 7, 56, 66) {
         public void onTake(Player entity, ItemStack stack) {
            super.onTake(entity, stack);
            StoveGuiMenu.this.slotChanged(7, 1, 0);
         }

         public void onQuickCraft(ItemStack a, ItemStack b) {
            super.onQuickCraft(a, b);
            StoveGuiMenu.this.slotChanged(7, 2, b.getCount() - a.getCount());
         }
      }));
      this.customSlots.put(8, this.addSlot(new SlotItemHandler(this.internal, 8, 135, 38) {
         public boolean mayPlace(ItemStack stack) {
            return false;
         }
      }));

      for (int si = 0; si < 3; si++) {
         for (int sj = 0; sj < 9; sj++) {
            this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 87 + si * 18));
         }
      }

      for (int si = 0; si < 9; si++) {
         this.addSlot(new Slot(inv, si, 8 + si * 18, 145));
      }
   }

   public boolean stillValid(Player player) {
      return true;
   }

   public ItemStack quickMoveStack(Player playerIn, int index) {
      ItemStack itemstack = ItemStack.EMPTY;
      Slot slot = (Slot)this.slots.get(index);
      if (slot != null && slot.hasItem()) {
         ItemStack itemstack1 = slot.getItem();
         itemstack = itemstack1.copy();
         if (index < 9) {
            if (!this.moveItemStackTo(itemstack1, 9, this.slots.size(), true)) {
               return ItemStack.EMPTY;
            }

            slot.onQuickCraft(itemstack1, itemstack);
         } else if (!this.moveItemStackTo(itemstack1, 0, 9, false)) {
            if (index < 36) {
               if (!this.moveItemStackTo(itemstack1, 36, this.slots.size(), true)) {
                  return ItemStack.EMPTY;
               }
            } else if (!this.moveItemStackTo(itemstack1, 9, 36, false)) {
               return ItemStack.EMPTY;
            }

            return ItemStack.EMPTY;
         }

         if (itemstack1.getCount() == 0) {
            slot.set(ItemStack.EMPTY);
         } else {
            slot.setChanged();
         }

         if (itemstack1.getCount() == itemstack.getCount()) {
            return ItemStack.EMPTY;
         }

         slot.onTake(playerIn, itemstack1);
      }

      return itemstack;
   }

   protected boolean moveItemStackTo(ItemStack p_38904_, int p_38905_, int p_38906_, boolean p_38907_) {
      boolean flag = false;
      int i = p_38905_;
      if (p_38907_) {
         i = p_38906_ - 1;
      }

      if (p_38904_.isStackable()) {
         while (!p_38904_.isEmpty() && (p_38907_ ? i >= p_38905_ : i < p_38906_)) {
            Slot slot = (Slot)this.slots.get(i);
            ItemStack itemstack = slot.getItem();
            if (slot.mayPlace(itemstack) && !itemstack.isEmpty() && ItemStack.isSameItemSameTags(p_38904_, itemstack)) {
               int j = itemstack.getCount() + p_38904_.getCount();
               int maxSize = Math.min(slot.getMaxStackSize(), p_38904_.getMaxStackSize());
               if (j <= maxSize) {
                  p_38904_.setCount(0);
                  itemstack.setCount(j);
                  slot.set(itemstack);
                  flag = true;
               } else if (itemstack.getCount() < maxSize) {
                  p_38904_.shrink(maxSize - itemstack.getCount());
                  itemstack.setCount(maxSize);
                  slot.set(itemstack);
                  flag = true;
               }
            }

            if (p_38907_) {
               i--;
            } else {
               i++;
            }
         }
      }

      if (!p_38904_.isEmpty()) {
         if (p_38907_) {
            i = p_38906_ - 1;
         } else {
            i = p_38905_;
         }

         while (p_38907_ ? i >= p_38905_ : i < p_38906_) {
            Slot slot1 = (Slot)this.slots.get(i);
            ItemStack itemstack1 = slot1.getItem();
            if (itemstack1.isEmpty() && slot1.mayPlace(p_38904_)) {
               if (p_38904_.getCount() > slot1.getMaxStackSize()) {
                  slot1.set(p_38904_.split(slot1.getMaxStackSize()));
               } else {
                  slot1.set(p_38904_.split(p_38904_.getCount()));
               }

               slot1.setChanged();
               flag = true;
               break;
            }

            if (p_38907_) {
               i--;
            } else {
               i++;
            }
         }
      }

      return flag;
   }

   public void removed(Player playerIn) {
      super.removed(playerIn);
      if (!this.bound && playerIn instanceof ServerPlayer serverPlayer) {
         if (serverPlayer.isAlive() && !serverPlayer.hasDisconnected()) {
            for (int i = 0; i < this.internal.getSlots(); i++) {
               playerIn.getInventory().placeItemBackInInventory(this.internal.extractItem(i, this.internal.getStackInSlot(i).getCount(), false));
            }
         } else {
            for (int j = 0; j < this.internal.getSlots(); j++) {
               playerIn.drop(this.internal.extractItem(j, this.internal.getStackInSlot(j).getCount(), false), false);
            }
         }
      }
   }

   private void slotChanged(int slotid, int ctype, int meta) {
      if (this.world != null && this.world.isClientSide()) {
         FlavourfullMod.PACKET_HANDLER.sendToServer(new StoveGuiSlotMessage(slotid, this.x, this.y, this.z, ctype, meta));
         StoveGuiSlotMessage.handleSlotAction(this.entity, slotid, ctype, meta, this.x, this.y, this.z);
      }
   }

   public Map<Integer, Slot> get() {
      return this.customSlots;
   }
}
