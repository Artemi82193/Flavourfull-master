package com.newherobrine.flavourfull.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Map.Entry;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import com.newherobrine.flavourfull.init.FlavourfullModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class BlueberryBushStage5OnBlockRightClickedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (!ItemTags.getAllTags()
            .getTagOrEmpty(new ResourceLocation("forge:fertilizer"))
            .contains((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem())) {
            if (world instanceof Level _level && !_level.isClientSide()) {
               ItemEntity entityToSpawn = new ItemEntity(_level, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.BLUEBERRY));
               entityToSpawn.setPickUpDelay(10);
               _level.addFreshEntity(entityToSpawn);
            }

            if (world instanceof Level _level && !_level.isClientSide()) {
               ItemEntity entityToSpawn = new ItemEntity(_level, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.BLUEBERRY));
               entityToSpawn.setPickUpDelay(10);
               _level.addFreshEntity(entityToSpawn);
            }

            BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
            BlockState _bs = FlavourfullModBlocks.BLUEBERRY_BUSH_STAGE_2.defaultBlockState();
            BlockState _bso = world.getBlockState(_bp);
            UnmodifiableIterator var12 = _bso.getValues().entrySet().iterator();

            while (var12.hasNext()) {
               Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var12.next();
               Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
               if (_property != null && _bs.getValue(_property) != null) {
                  try {
                     _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                  } catch (Exception var16) {
                  }
               }
            }

            world.setBlock(_bp, _bs, 3);
            if (Math.random() < 0.5 && world instanceof Level _level && !_level.isClientSide()) {
               ItemEntity entityToSpawn = new ItemEntity(_level, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.BLUEBERRY));
               entityToSpawn.setPickUpDelay(10);
               _level.addFreshEntity(entityToSpawn);
            }
         }
      }
   }
}
