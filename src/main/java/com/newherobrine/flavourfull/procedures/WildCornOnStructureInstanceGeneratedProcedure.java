package com.newherobrine.flavourfull.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class WildCornOnStructureInstanceGeneratedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      double sx = 0.0;
      double sy = 0.0;
      double sz = 0.0;
      sx = -2.0;

      for (int index0 = 0; index0 < 5; index0++) {
         sy = -2.0;

         for (int index1 = 0; index1 < 5; index1++) {
            sz = -2.0;

            for (int index2 = 0; index2 < 5; index2++) {
               if (BlockTags.getAllTags()
                     .getTagOrEmpty(new ResourceLocation("flavourfull:corn_soil"))
                     .contains(world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getBlock())
                  && Math.random() < 0.6) {
                  BlockPos _bp = new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz));
                  BlockState _bs = Blocks.ROOTED_DIRT.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var19 = _bso.getValues().entrySet().iterator();

                  while (var19.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var19.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var23) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
               }

               sz++;
            }

            sy++;
         }

         sx++;
      }
   }
}
