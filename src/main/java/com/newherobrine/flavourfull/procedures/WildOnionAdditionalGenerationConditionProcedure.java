package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeDictionary.Type;

public class WildOnionAdditionalGenerationConditionProcedure {
   public static boolean execute(LevelAccessor world, double x, double y, double z) {
      boolean canSpawn = false;
      canSpawn = false;
      if (!new ResourceLocation("flavourfull:wolffir_forest").equals(world.getBiome(new BlockPos((int)x, (int)y, (int)z)).getRegistryName())
         && world.getBiome(new BlockPos((int)x, (int)y, (int)z)).getRegistryName() != null
         && BiomeDictionary.hasType(
            ResourceKey.create(
               Registry.BIOME_REGISTRY,
               world.registryAccess().registryOrThrow(Registry.BIOME_REGISTRY).getKey(world.getBiome(new BlockPos((int)x, (int)y, (int)z)))
            ),
            Type.FOREST
         )) {
         canSpawn = true;
      }

      return canSpawn;
   }
}
