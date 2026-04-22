package com.newherobrine.flavourfull.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeDictionary.Type;

public class RowanTreeSpawnAdditionalGenerationConditionProcedure {
   public static boolean execute(LevelAccessor world, double x, double y, double z) {
      boolean canSpawn = false;
      canSpawn = false;
      if (TreeSpawnConditionProcedure.execute(world, x, y, z)
         && world.getBiome(new BlockPos((int)x, (int)y, (int)z)).getRegistryName() != null
         && BiomeDictionary.hasType(
            ResourceKey.create(
               Registry.BIOME_REGISTRY,
               world.registryAccess().registryOrThrow(Registry.BIOME_REGISTRY).getKey(world.getBiome(new BlockPos((int)x, (int)y, (int)z)))
            ),
            Type.SNOWY
         )
         && world.getBiome(new BlockPos((int)x, (int)y, (int)z)).getRegistryName() != null
         && BiomeDictionary.hasType(
            ResourceKey.create(
               Registry.BIOME_REGISTRY,
               world.registryAccess().registryOrThrow(Registry.BIOME_REGISTRY).getKey(world.getBiome(new BlockPos((int)x, (int)y, (int)z)))
            ),
            Type.MOUNTAIN
         )
         && y <= 111.0
         && (
            world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getMaterial() == Material.STONE
               || world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getMaterial() == Material.DIRT
               || world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getMaterial() == Material.GRASS
               || world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getMaterial() == Material.TOP_SNOW
         )) {
         canSpawn = true;
      }

      return canSpawn;
   }
}
