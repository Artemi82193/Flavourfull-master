package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Material;

public class WildRiceOnStructureInstanceGeneratedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      double sx = 0.0;
      double sy = 0.0;
      double sz = 0.0;
      world.setBlock(new BlockPos((int)x, (int)(y - 1.0), (int)z), Blocks.SAND.defaultBlockState(), 3);
      sx = -3.0;

      for (int index0 = 0; index0 < 6; index0++) {
         sy = -3.0;

         for (int index1 = 0; index1 < 6; index1++) {
            sz = -3.0;

            for (int index2 = 0; index2 < 6; index2++) {
               if (world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getMaterial() == Material.DIRT && Math.random() < 0.7) {
                  world.setBlock(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz)), Blocks.SAND.defaultBlockState(), 3);
               }

               sz++;
            }

            sy++;
         }

         sx++;
      }
   }
}
