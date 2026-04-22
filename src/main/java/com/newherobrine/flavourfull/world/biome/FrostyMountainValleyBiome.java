package com.newherobrine.flavourfull.world.biome;

import com.newherobrine.flavourfull.init.FlavourfullModBiomes;
import net.minecraft.core.Registry;
import net.minecraft.data.BuiltinRegistries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.StructureFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.Biome.BiomeBuilder;
import net.minecraft.world.level.biome.Biome.BiomeCategory;
import net.minecraft.world.level.biome.Biome.Precipitation;
import net.minecraft.world.level.biome.BiomeSpecialEffects.Builder;
import net.minecraft.world.level.biome.MobSpawnSettings.SpawnerData;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.surfacebuilders.ConfiguredSurfaceBuilder;
import net.minecraft.world.level.levelgen.surfacebuilders.SurfaceBuilder;
import net.minecraft.world.level.levelgen.surfacebuilders.SurfaceBuilderBaseConfiguration;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.common.BiomeDictionary.Type;
import net.minecraftforge.common.BiomeManager.BiomeEntry;
import net.minecraftforge.common.BiomeManager.BiomeType;

public class FrostyMountainValleyBiome {
   private static final ConfiguredSurfaceBuilder<?> SURFACE_BUILDER = SurfaceBuilder.DEFAULT
      .configured(
         new SurfaceBuilderBaseConfiguration(
            Blocks.SNOW_BLOCK.defaultBlockState(), Blocks.SNOW_BLOCK.defaultBlockState(), Blocks.SNOW_BLOCK.defaultBlockState()
         )
      );

   public static Biome createBiome() {
      BiomeSpecialEffects effects = new Builder()
         .fogColor(-4735277)
         .waterColor(4159204)
         .waterFogColor(329011)
         .skyColor(-4735277)
         .foliageColorOverride(-6828875)
         .grassColorOverride(-5844802)
         .build();
      net.minecraft.world.level.biome.BiomeGenerationSettings.Builder biomeGenerationSettings = new net.minecraft.world.level.biome.BiomeGenerationSettings.Builder()
         .surfaceBuilder(SURFACE_BUILDER);
      biomeGenerationSettings.addStructureStart(StructureFeatures.STRONGHOLD);
      biomeGenerationSettings.addStructureStart(StructureFeatures.MINESHAFT);
      biomeGenerationSettings.addStructureStart(StructureFeatures.PILLAGER_OUTPOST);
      biomeGenerationSettings.addStructureStart(StructureFeatures.RUINED_PORTAL_MOUNTAIN);
      BiomeDefaultFeatures.addDefaultCarvers(biomeGenerationSettings);
      BiomeDefaultFeatures.addDefaultOres(biomeGenerationSettings);
      BiomeDefaultFeatures.addIcebergs(biomeGenerationSettings);
      BiomeDefaultFeatures.addDefaultCrystalFormations(biomeGenerationSettings);
      BiomeDefaultFeatures.addExtraEmeralds(biomeGenerationSettings);
      BiomeDefaultFeatures.addDefaultMonsterRoom(biomeGenerationSettings);
      BiomeDefaultFeatures.addInfestedStone(biomeGenerationSettings);
      BiomeDefaultFeatures.addDefaultSoftDisks(biomeGenerationSettings);
      BiomeDefaultFeatures.addSurfaceFreezing(biomeGenerationSettings);
      BiomeDefaultFeatures.addFossilDecoration(biomeGenerationSettings);
      net.minecraft.world.level.biome.MobSpawnSettings.Builder mobSpawnInfo = new net.minecraft.world.level.biome.MobSpawnSettings.Builder()
         .setPlayerCanSpawn();
      mobSpawnInfo.addSpawn(MobCategory.MONSTER, new SpawnerData(EntityType.ZOMBIE, 10, 1, 4));
      mobSpawnInfo.addSpawn(MobCategory.CREATURE, new SpawnerData(EntityType.GOAT, 16, 2, 4));
      mobSpawnInfo.addSpawn(MobCategory.AMBIENT, new SpawnerData(EntityType.BAT, 10, 1, 1));
      mobSpawnInfo.addSpawn(MobCategory.MONSTER, new SpawnerData(EntityType.CREEPER, 4, 1, 2));
      mobSpawnInfo.addSpawn(MobCategory.MONSTER, new SpawnerData(EntityType.SPIDER, 6, 2, 3));
      mobSpawnInfo.addSpawn(MobCategory.MONSTER, new SpawnerData(EntityType.STRAY, 8, 1, 1));
      mobSpawnInfo.addSpawn(MobCategory.CREATURE, new SpawnerData(EntityType.FOX, 6, 2, 4));
      mobSpawnInfo.addSpawn(MobCategory.CREATURE, new SpawnerData(EntityType.LLAMA, 4, 4, 4));
      mobSpawnInfo.addSpawn(MobCategory.MONSTER, new SpawnerData(EntityType.VEX, 1, 1, 2));
      return new BiomeBuilder()
         .precipitation(Precipitation.SNOW)
         .biomeCategory(BiomeCategory.EXTREME_HILLS)
         .depth(1.2F)
         .scale(1.0F)
         .temperature(0.0F)
         .downfall(1.0F)
         .specialEffects(effects)
         .mobSpawnSettings(mobSpawnInfo.build())
         .generationSettings(biomeGenerationSettings.build())
         .build();
   }

   public static void init() {
      Registry.register(BuiltinRegistries.CONFIGURED_SURFACE_BUILDER, new ResourceLocation("flavourfull", "frosty_mountain_valley"), SURFACE_BUILDER);
      BiomeDictionary.addTypes(
         ResourceKey.create(Registry.BIOME_REGISTRY, BuiltinRegistries.BIOME.getKey(FlavourfullModBiomes.FROSTY_MOUNTAIN_VALLEY)),
         new Type[]{Type.MOUNTAIN, Type.HILLS, Type.SNOWY, Type.OVERWORLD, Type.RARE, Type.DEAD, Type.MAGICAL}
      );
      BiomeManager.addBiome(
         BiomeType.ICY,
         new BiomeEntry(ResourceKey.create(Registry.BIOME_REGISTRY, BuiltinRegistries.BIOME.getKey(FlavourfullModBiomes.FROSTY_MOUNTAIN_VALLEY)), 4)
      );
   }
}
