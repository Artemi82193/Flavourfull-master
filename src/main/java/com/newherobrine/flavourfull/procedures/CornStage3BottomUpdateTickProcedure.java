package com.newherobrine.flavourfull.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Map.Entry;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class CornStage3BottomUpdateTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      double randomChance = 0.0;
      if (!world.isClientSide()) {
         if (!BlockTags.getAllTags()
            .getTagOrEmpty(new ResourceLocation("flavourfull:corn_soil"))
            .contains(world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)z)).getBlock())) {
            if (world instanceof Level) {
               Block.dropResources(
                  world.getBlockState(new BlockPos((int)x, (int)y, (int)z)), (Level)world, new BlockPos((int)(x + 0.5), (int)(y + 0.5), (int)(z + 0.5))
               );
               world.destroyBlock(new BlockPos((int)x, (int)y, (int)z), false);
            }
         } else if (world.getMaxLocalRawBrightness(new BlockPos((int)x, (int)y, (int)z)) >= 7
            || world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getLightEmission(world, new BlockPos((int)x, (int)y, (int)z)) >= 7) {
            randomChance = Math.random();
            if (!(randomChance <= 0.1) && !((new Object() {
               public double getValue(LevelAccessor world, BlockPos pos, String tag) {
                  BlockEntity blockEntity = world.getBlockEntity(pos);
                  return blockEntity != null ? blockEntity.getTileData().getDouble(tag) : -1.0;
               }
            }).getValue(world, new BlockPos((int)x, (int)y, (int)z), "modidAttemptsMade") >= 20.0)) {
               if (!world.isClientSide()) {
                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockEntity _blockEntity = world.getBlockEntity(_bp);
                  BlockState _bs = world.getBlockState(_bp);
                  if (_blockEntity != null) {
                     _blockEntity.getTileData().putDouble("modidAttemptsMade", (new Object() {
                        public double getValue(LevelAccessor world, BlockPos pos, String tag) {
                           BlockEntity blockEntity = world.getBlockEntity(pos);
                           return blockEntity != null ? blockEntity.getTileData().getDouble(tag) : -1.0;
                        }
                     }).getValue(world, new BlockPos((int)x, (int)y, (int)z), "modidAttemptsMade") + 1.0);
                  }

                  if (world instanceof Level _level) {
                     _level.sendBlockUpdated(_bp, _bs, _bs, 3);
                  }
               }
            } else {
               if (world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getBlock() == FlavourfullModBlocks.CORN_STAGE_5_MIDDLE) {
                  BlockPos _bpx = new BlockPos((int)x, (int)(y + 1.0), (int)z);
                  BlockState _bsx = FlavourfullModBlocks.CORN_STAGE_6_MIDDLE.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bpx);
                  UnmodifiableIterator _level = _bso.getValues().entrySet().iterator();

                  while (_level.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)_level.next();
                     Property _property = _bsx.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bsx.getValue(_property) != null) {
                        try {
                           _bsx = (BlockState)_bsx.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var17) {
                        }
                     }
                  }

                  world.setBlock(_bpx, _bsx, 3);
               }

               if (world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getBlock() == FlavourfullModBlocks.CORN_STAGE_4_MIDDLE) {
                  BlockPos _bpx = new BlockPos((int)x, (int)(y + 1.0), (int)z);
                  BlockState _bsx = FlavourfullModBlocks.CORN_STAGE_5_MIDDLE.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bpx);
                  UnmodifiableIterator var25 = _bso.getValues().entrySet().iterator();

                  while (var25.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var25.next();
                     Property _property = _bsx.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bsx.getValue(_property) != null) {
                        try {
                           _bsx = (BlockState)_bsx.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var16) {
                        }
                     }
                  }

                  world.setBlock(_bpx, _bsx, 3);
               }
            }
         }
      }
   }
}
