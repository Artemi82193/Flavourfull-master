package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class PeccatumCarduusNeighbourBlockChangesProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)z)).getBlock() != Blocks.SOUL_SAND && world instanceof Level) {
         Block.dropResources(
            world.getBlockState(new BlockPos((int)x, (int)y, (int)z)), (Level)world, new BlockPos((int)(x + 0.5), (int)(y + 0.5), (int)(z + 0.5))
         );
         world.destroyBlock(new BlockPos((int)x, (int)y, (int)z), false);
      }
   }
}
