package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeDictionary.Type;

public class SaponariaAdditionalGenerationConditionProcedure {
   public static boolean execute(LevelAccessor world, double x, double y, double z) {
      boolean canSpawn = false;
      boolean found = false;
      double sx = 0.0;
      double sy = 0.0;
      double sz = 0.0;
      canSpawn = false;
      if (world.getBiome(new BlockPos((int)x, (int)y, (int)z)).getRegistryName() != null
         && BiomeDictionary.hasType(
            ResourceKey.create(
               Registry.BIOME_REGISTRY,
               world.registryAccess().registryOrThrow(Registry.BIOME_REGISTRY).getKey(world.getBiome(new BlockPos((int)x, (int)y, (int)z)))
            ),
            Type.SWAMP
         )) {
         sx = -1.0;
         found = false;

         for (int index0 = 0; index0 < 3; index0++) {
            sy = -1.0;

            for (int index1 = 0; index1 < 3; index1++) {
               sz = -1.0;

               for (int index2 = 0; index2 < 3; index2++) {
                  if (world.getBlockState(new BlockPos((int)(x + sx), (int)(y + sy), (int)(z + sz))).getBlock() == Blocks.WATER) {
                     found = true;
                  }

                  sz++;
               }

               sy++;
            }

            sx++;
         }

         if (found) {
            canSpawn = true;
         }
      }

      return canSpawn;
   }
}
