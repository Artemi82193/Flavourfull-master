package com.newherobrine.flavourfull.procedures;

import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.items.CapabilityItemHandler;

public class TubDisplayIconConditionProcedure {
   public static boolean execute(LevelAccessor world, double x, double y, double z) {
      boolean canDisplay = false;
      canDisplay = false;
      if (ItemTags.getAllTags()
            .getTagOrEmpty(new ResourceLocation("flavourfull:pickled"))
            .contains(
               (new Object() {
                     public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                        AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                        BlockEntity _ent = world.getBlockEntity(pos);
                        if (_ent != null) {
                           _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                              .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                        }

                        return _retval.get();
                     }
                  })
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 0)
                  .getItem()
            )
         || ItemTags.getAllTags()
            .getTagOrEmpty(new ResourceLocation("flavourfull:pickled"))
            .contains(
               (new Object() {
                     public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                        AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                        BlockEntity _ent = world.getBlockEntity(pos);
                        if (_ent != null) {
                           _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                              .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                        }

                        return _retval.get();
                     }
                  })
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 1)
                  .getItem()
            )
         || ItemTags.getAllTags()
            .getTagOrEmpty(new ResourceLocation("flavourfull:pickled"))
            .contains(
               (new Object() {
                     public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                        AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                        BlockEntity _ent = world.getBlockEntity(pos);
                        if (_ent != null) {
                           _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                              .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                        }

                        return _retval.get();
                     }
                  })
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 2)
                  .getItem()
            )) {
         canDisplay = true;
      }

      return canDisplay;
   }
}
