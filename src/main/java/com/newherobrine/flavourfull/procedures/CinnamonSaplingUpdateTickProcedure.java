package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.material.Material;

public class CinnamonSaplingUpdateTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      boolean found = false;
      double randomChance = 0.0;
      double randomchancee = 0.0;
      double sx = 0.0;
      double sy = 0.0;
      double sz = 0.0;
      double good = 0.0;
      if (!world.isClientSide()
         && (
            world.getMaxLocalRawBrightness(new BlockPos((int)x, (int)y, (int)z)) >= 7
               || world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getLightEmission(world, new BlockPos((int)x, (int)y, (int)z)) >= 7
         )) {
         randomChance = Math.random();
         if (randomChance <= 0.07 || (new Object() {
            public double getValue(LevelAccessor world, BlockPos pos, String tag) {
               BlockEntity blockEntity = world.getBlockEntity(pos);
               return blockEntity != null ? blockEntity.getTileData().getDouble(tag) : -1.0;
            }
         }).getValue(world, new BlockPos((int)x, (int)y, (int)z), "modidAttemptsMade") == 45.0) {
            good = 0.0;
            sx = -2.0;

            for (int index0 = 0; index0 < 5; index0++) {
               sy = 1.0;

               for (int index1 = 0; index1 < 8; index1++) {
                  sz = -2.0;

                  for (int index2 = 0; index2 < 5; index2++) {
                     if (world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.AIR
                        || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.PLANT
                        || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.FIRE
                        || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.STRUCTURAL_AIR
                        || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.LEAVES
                        || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.REPLACEABLE_FIREPROOF_PLANT
                        || world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.SNOW) {
                        good++;
                     }

                     sz++;
                  }

                  sy++;
               }

               sx++;
            }

            if (good == 200.0) {
               randomchancee = Math.random();
               if (randomchancee <= 0.4 && world instanceof ServerLevel _serverworld) {
                  StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "small_cinnamon_tree"));
                  if (template != null) {
                     template.placeInWorld(
                        _serverworld,
                        new BlockPos((int)(x - 1.0), (int)y, (int)(z - 1.0)),
                        new BlockPos((int)(x - 1.0), (int)y, (int)(z - 1.0)),
                        new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                        _serverworld.random,
                        3
                     );
                  }
               }

               if (randomchancee > 0.4 && randomchancee <= 0.7 && world instanceof ServerLevel _serverworldx) {
                  StructureTemplate template = _serverworldx.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "cinnamon_tree"));
                  if (template != null) {
                     template.placeInWorld(
                        _serverworldx,
                        new BlockPos((int)(x - 2.0), (int)y, (int)(z - 1.0)),
                        new BlockPos((int)(x - 2.0), (int)y, (int)(z - 1.0)),
                        new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                        _serverworldx.random,
                        3
                     );
                  }
               }

               if (randomchancee > 0.7 && world instanceof ServerLevel _serverworldxx) {
                  StructureTemplate template = _serverworldxx.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "big_cinnamon_tree"));
                  if (template != null) {
                     template.placeInWorld(
                        _serverworldxx,
                        new BlockPos((int)(x - 3.0), (int)y, (int)(z - 1.0)),
                        new BlockPos((int)(x - 3.0), (int)y, (int)(z - 1.0)),
                        new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                        _serverworldxx.random,
                        3
                     );
                  }
               }
            }
         } else if (!world.isClientSide()) {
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
      }
   }
}
