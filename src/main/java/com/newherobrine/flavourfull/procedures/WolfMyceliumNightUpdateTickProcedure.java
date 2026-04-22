package com.newherobrine.flavourfull.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Map.Entry;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class WolfMyceliumNightUpdateTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (world instanceof Level _lvl && _lvl.isDay()) {
         BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
         BlockState _bs = FlavourfullModBlocks.WOLF_MYCELIUM_DAY.defaultBlockState();
         BlockState _bso = world.getBlockState(_bp);
         UnmodifiableIterator var11 = _bso.getValues().entrySet().iterator();

         while (var11.hasNext()) {
            Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var11.next();
            Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
            if (_property != null && _bs.getValue(_property) != null) {
               try {
                  _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
               } catch (Exception var15) {
               }
            }
         }

         world.setBlock(_bp, _bs, 3);
      }
   }
}
