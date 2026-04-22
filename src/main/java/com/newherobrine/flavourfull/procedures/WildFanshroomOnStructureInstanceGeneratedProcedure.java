package com.newherobrine.flavourfull.procedures;

import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;

public class WildFanshroomOnStructureInstanceGeneratedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      boolean found = false;
      double sx = 0.0;
      double sy = 0.0;
      double sz = 0.0;
      if (y < 70.0 || y > 90.0) {
         BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
         BlockState _bs = FlavourfullModBlocks.WOLF_MYCELIUM_DAY.defaultBlockState();
         world.setBlock(_bp, _bs, 3);
         sx = -1.0;

         for (int index0 = 0; index0 < 3; index0++) {
            sy = -1.0;

            for (int index1 = 0; index1 < 3; index1++) {
               sz = -1.0;

               for (int index2 = 0; index2 < 3; index2++) {
                  if (BlockTags.getAllTags()
                        .getTagOrEmpty(new ResourceLocation("flavourfull:top_soil"))
                        .contains(world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getBlock())
                     && Math.random() < 0.4) {
                     BlockPos _bpx = new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz));
                     BlockState _bsx = FlavourfullModBlocks.WOLF_MYCELIUM_DAY.defaultBlockState();
                     world.setBlock(_bpx, _bsx, 3);
                  }

                  sz++;
               }

               sy++;
            }

            sx++;
         }
      }
   }
}
