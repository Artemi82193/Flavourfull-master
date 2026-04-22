package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public class TomatoStage4UpdateTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      double randomChance = 0.0;
      if (!world.isClientSide()) {
         if (!BlockTags.getAllTags()
            .getTagOrEmpty(new ResourceLocation("forge:farmland"))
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
            if (!(randomChance <= 0.09) && !((new Object() {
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
            } else if (world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getBlock() == Blocks.AIR && world instanceof ServerLevel _serverworld) {
               StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "tomato_stage5"));
               if (template != null) {
                  template.placeInWorld(
                     _serverworld,
                     new BlockPos((int)x, (int)y, (int)z),
                     new BlockPos((int)x, (int)y, (int)z),
                     new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                     _serverworld.random,
                     3
                  );
               }
            }
         }
      }
   }
}
