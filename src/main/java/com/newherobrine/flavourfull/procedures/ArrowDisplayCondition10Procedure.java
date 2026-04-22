package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;

public class ArrowDisplayCondition10Procedure {
   public static boolean execute(LevelAccessor world, double x, double y, double z) {
      boolean canShow = false;
      canShow = false;
      if ((new Object() {
         public double getValue(LevelAccessor world, BlockPos pos, String tag) {
            BlockEntity blockEntity = world.getBlockEntity(pos);
            return blockEntity != null ? blockEntity.getTileData().getDouble(tag) : -1.0;
         }
      }).getValue(world, new BlockPos((int)x, (int)y, (int)z), "ready") == 10.0) {
         canShow = true;
      }

      return canShow;
   }
}
