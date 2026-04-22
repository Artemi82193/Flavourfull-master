package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.material.Material;

public class WildThistleAdditionalGenerationConditionProcedure {
   public static boolean execute(LevelAccessor world, double x, double y, double z) {
      boolean canSpawn = false;
      canSpawn = false;
      if (new ResourceLocation("soul_sand_valley").equals(world.getBiome(new BlockPos((int)x, (int)y, (int)z)).getRegistryName())
         && world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getMaterial() == Material.AIR) {
         canSpawn = true;
      }

      return canSpawn;
   }
}
