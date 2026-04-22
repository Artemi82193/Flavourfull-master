package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Material;

public class SoulFarmlandUpdateTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      boolean found = false;
      double sx = 0.0;
      double sy = 0.0;
      double sz = 0.0;
      sx = -1.0;
      found = false;

      for (int index0 = 0; index0 < 3; index0++) {
         sz = -1.0;

         for (int index1 = 0; index1 < 3; index1++) {
            if (world.getBlockState(new BlockPos((int)(x + sx), (int)y, (int)(z + sz))).getMaterial() == Material.LAVA) {
               found = true;
            }

            sz++;
         }

         sx++;
      }

      if (!found) {
         BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
         BlockState _bs = Blocks.SOUL_SAND.defaultBlockState();
         world.setBlock(_bp, _bs, 3);
      }
   }
}
