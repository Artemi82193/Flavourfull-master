package com.newherobrine.flavourfull.procedures;

import java.util.concurrent.atomic.AtomicReference;
import com.newherobrine.flavourfull.init.FlavourfullModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.items.CapabilityItemHandler;

public class StoveUpdateTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      double slotcheck = 0.0;
      double remember1 = 0.0;
      double remember2 = 0.0;
      double remember3 = 0.0;
      double remember4 = 0.0;
      double remember5 = 0.0;
      double remember6 = 0.0;
      double rememberOir = 0.0;
      if ((new Object() {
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
            .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 7)
            .getItem()
         == FlavourfullModItems.IRON_PAN) {
         StovePorckchopCraftProcedure.execute(world, x, y, z);
         StoveChickenCraftProcedure.execute(world, x, y, z);
         StoveSteakCraftProcedure.execute(world, x, y, z);
         StoveMuttonCraftProcedure.execute(world, x, y, z);
         StoveRabbitCraftProcedure.execute(world, x, y, z);
         StoveCodCraftProcedure.execute(world, x, y, z);
         StoveGlazedCornCraftProcedure.execute(world, x, y, z);
         StoveSalmonCraftProcedure.execute(world, x, y, z);
         StoveBakedPotatoProcedure.execute(world, x, y, z);
         StoveCookedCornProcedure.execute(world, x, y, z);
         StoveSteakHotSauseCraftProcedure.execute(world, x, y, z);
         StoveMushroomCasseroleCraftProcedure.execute(world, x, y, z);
         StoveOnionCasseroleCraftProcedure.execute(world, x, y, z);
      }

      if ((new Object() {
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
            .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 7)
            .getItem()
         == FlavourfullModItems.IRON_POT) {
         StoveCaramelCraftProcedure.execute(world, x, y, z);
         StoveRabbitStewCraftProcedure.execute(world, x, y, z);
         StoveCornAndPotatoSoupCraftProcedure.execute(world, x, y, z);
         StoveTomatoPasteCraftProcedure.execute(world, x, y, z);
         StoveSweetJellySlugCraftProcedure.execute(world, x, y, z);
         StoveChocolateCraftProcedure.execute(world, x, y, z);
         StoveCranberryJamCraftProcedure.execute(world, x, y, z);
         StoveSherbetCranberryCraftProcedure.execute(world, x, y, z);
         StoveTomatoStewCraftProcedure.execute(world, x, y, z);
         StoveOnionSoupCraftProcedure.execute(world, x, y, z);
         StoveVegetableSoupCraftProcedure.execute(world, x, y, z);
         StoveBambooSoupCraftProcedure.execute(world, x, y, z);
         StoveMintJellySlugCraftProcedure.execute(world, x, y, z);
      }

      StoveApplePieCraftProcedure.execute(world, x, y, z);
      StoveGoldenCarrotCraftProcedure.execute(world, x, y, z);
      StoveSweetPieCraftProcedure.execute(world, x, y, z);
      StoveMintBrownieCraftProcedure.execute(world, x, y, z);
      StovePumpkinPieCraftProcedure.execute(world, x, y, z);
      StoveCakeCraftProcedure.execute(world, x, y, z);
   }
}
