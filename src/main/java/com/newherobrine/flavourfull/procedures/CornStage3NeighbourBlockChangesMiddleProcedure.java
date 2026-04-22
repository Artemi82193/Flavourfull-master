package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;

public class CornStage3NeighbourBlockChangesMiddleProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (!BlockTags.getAllTags()
            .getTagOrEmpty(new ResourceLocation("flavourfull:corn_plant"))
            .contains(world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getBlock())
         && world instanceof Level) {
         Block.dropResources(
            world.getBlockState(new BlockPos((int)x, (int)y, (int)z)), (Level)world, new BlockPos((int)(x + 0.5), (int)(y + 0.5), (int)(z + 0.5))
         );
         world.destroyBlock(new BlockPos((int)x, (int)y, (int)z), false);
      }

      if (!BlockTags.getAllTags()
            .getTagOrEmpty(new ResourceLocation("flavourfull:corn_plant"))
            .contains(world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)z)).getBlock())
         && world instanceof Level) {
         Block.dropResources(
            world.getBlockState(new BlockPos((int)x, (int)y, (int)z)), (Level)world, new BlockPos((int)(x + 0.5), (int)(y + 0.5), (int)(z + 0.5))
         );
         world.destroyBlock(new BlockPos((int)x, (int)y, (int)z), false);
      }
   }
}
