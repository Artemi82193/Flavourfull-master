package com.newherobrine.flavourfull.world.biome;

import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Map;
import com.newherobrine.flavourfull.init.FlavourfullModBiomes;
import net.minecraft.core.Registry;
import net.minecraft.data.BuiltinRegistries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.StructureFeatures;
import net.minecraft.data.worldgen.Features.Configs;
import net.minecraft.data.worldgen.Features.Decorators;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.UniformInt;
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
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.blockplacers.SimpleBlockPlacer;
import net.minecraft.world.level.levelgen.feature.configurations.DiskConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.HugeMushroomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoiseDependantDecoratorConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.ProbabilityFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration.GrassConfigurationBuilder;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.placement.FeatureDecorator;
import net.minecraft.world.level.levelgen.surfacebuilders.ConfiguredSurfaceBuilder;
import net.minecraft.world.level.levelgen.surfacebuilders.SurfaceBuilder;
import net.minecraft.world.level.levelgen.surfacebuilders.SurfaceBuilderBaseConfiguration;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.common.BiomeDictionary.Type;
import net.minecraftforge.common.BiomeManager.BiomeEntry;
import net.minecraftforge.common.BiomeManager.BiomeType;

public class WolffirForestPeaksBiome {
   private static final ConfiguredSurfaceBuilder<?> SURFACE_BUILDER = SurfaceBuilder.DEFAULT
      .configured(new SurfaceBuilderBaseConfiguration(Blocks.GRASS_BLOCK.defaultBlockState(), Blocks.DIRT.defaultBlockState(), Blocks.DIRT.defaultBlockState()));
   private static final Map<ResourceLocation, ConfiguredFeature<?, ?>> CONFIGURED_FEATURES = new HashMap<>();

   public static Biome createBiome() {
      BiomeSpecialEffects effects = new Builder()
         .fogColor(12638463)
         .waterColor(4159204)
         .waterFogColor(-14679986)
         .skyColor(7972607)
         .foliageColorOverride(-16749760)
         .grassColorOverride(-11826054)
         .build();
      net.minecraft.world.level.biome.BiomeGenerationSettings.Builder biomeGenerationSettings = new net.minecraft.world.level.biome.BiomeGenerationSettings.Builder()
         .surfaceBuilder(SURFACE_BUILDER);
      biomeGenerationSettings.addStructureStart(StructureFeatures.STRONGHOLD);
      biomeGenerationSettings.addStructureStart(StructureFeatures.MINESHAFT);
      biomeGenerationSettings.addStructureStart(StructureFeatures.PILLAGER_OUTPOST);
      biomeGenerationSettings.addStructureStart(StructureFeatures.VILLAGE_TAIGA);
      biomeGenerationSettings.addStructureStart(StructureFeatures.RUINED_PORTAL_STANDARD);
      biomeGenerationSettings.addFeature(
         Decoration.VEGETAL_DECORATION,
         register(
            "grass",
            Feature.RANDOM_PATCH
               .configured(Configs.DEFAULT_GRASS_CONFIG)
               .decorated(Decorators.HEIGHTMAP_DOUBLE_SQUARE)
               .decorated(FeatureDecorator.COUNT_NOISE.configured(new NoiseDependantDecoratorConfiguration(-0.8, 5, 4)))
         )
      );
      biomeGenerationSettings.addFeature(
         Decoration.VEGETAL_DECORATION,
         register(
            "seagrass",
            ((ConfiguredFeature)Feature.SEAGRASS.configured(new ProbabilityFeatureConfiguration(0.3F)).count(2))
               .decorated(Decorators.TOP_SOLID_HEIGHTMAP_SQUARE)
         )
      );
      biomeGenerationSettings.addFeature(
         Decoration.VEGETAL_DECORATION,
         register(
            "flower",
            (ConfiguredFeature<?, ?>)Feature.FLOWER
               .configured(Configs.DEFAULT_FLOWER_CONFIG)
               .decorated(Decorators.ADD_32)
               .decorated(Decorators.HEIGHTMAP_SQUARE)
               .count(1)
         )
      );
      biomeGenerationSettings.addFeature(
         Decoration.VEGETAL_DECORATION,
         register(
            "brown_mushroom",
            Feature.RANDOM_PATCH
               .configured(
                  new GrassConfigurationBuilder(new SimpleStateProvider(Blocks.BROWN_MUSHROOM.defaultBlockState()), SimpleBlockPlacer.INSTANCE)
                     .tries(6)
                     .noProjection()
                     .build()
               )
         )
      );
      biomeGenerationSettings.addFeature(
         Decoration.VEGETAL_DECORATION,
         register(
            "red_mushroom",
            Feature.RANDOM_PATCH
               .configured(
                  new GrassConfigurationBuilder(new SimpleStateProvider(Blocks.RED_MUSHROOM.defaultBlockState()), SimpleBlockPlacer.INSTANCE)
                     .tries(6)
                     .noProjection()
                     .build()
               )
         )
      );
      biomeGenerationSettings.addFeature(
         Decoration.VEGETAL_DECORATION,
         register(
            "brown_mushroom_huge",
            Feature.HUGE_BROWN_MUSHROOM
               .configured(
                  new HugeMushroomFeatureConfiguration(
                     new SimpleStateProvider(
                        (BlockState)((BlockState)Blocks.BROWN_MUSHROOM_BLOCK.defaultBlockState().setValue((Property)HugeMushroomBlock.UP, (Comparable)Boolean.TRUE))
                           .setValue((Property)HugeMushroomBlock.DOWN, (Comparable)Boolean.FALSE)
                     ),
                     new SimpleStateProvider(
                        (BlockState)((BlockState)Blocks.MUSHROOM_STEM.defaultBlockState().setValue((Property)HugeMushroomBlock.UP, (Comparable)Boolean.FALSE))
                           .setValue((Property)HugeMushroomBlock.DOWN, (Comparable)Boolean.FALSE)
                     ),
                     1
                  )
               )
         )
      );
      biomeGenerationSettings.addFeature(
         Decoration.VEGETAL_DECORATION,
         register(
            "red_mushroom_huge",
            Feature.HUGE_RED_MUSHROOM
               .configured(
                  new HugeMushroomFeatureConfiguration(
                     new SimpleStateProvider((BlockState)Blocks.RED_MUSHROOM_BLOCK.defaultBlockState().setValue((Property)HugeMushroomBlock.DOWN, (Comparable)Boolean.FALSE)),
                     new SimpleStateProvider(
                        (BlockState)((BlockState)Blocks.MUSHROOM_STEM.defaultBlockState().setValue((Property)HugeMushroomBlock.UP, (Comparable)Boolean.FALSE))
                           .setValue((Property)HugeMushroomBlock.DOWN, (Comparable)Boolean.FALSE)
                     ),
                     1
                  )
               )
         )
      );
      biomeGenerationSettings.addFeature(
         Decoration.VEGETAL_DECORATION,
         register(
            "disk_sand",
            (ConfiguredFeature<?, ?>)Feature.DISK
               .configured(
                  new DiskConfiguration(
                     Blocks.SAND.defaultBlockState(),
                     UniformInt.of(2, 4),
                     2,
                     ImmutableList.of(Blocks.GRASS_BLOCK.defaultBlockState(), Blocks.DIRT.defaultBlockState())
                  )
               )
               .decorated(Decorators.TOP_SOLID_HEIGHTMAP_SQUARE)
               .count(4)
         )
      );
      biomeGenerationSettings.addFeature(
         Decoration.VEGETAL_DECORATION,
         register(
            "patch_sugar_cane",
            (ConfiguredFeature<?, ?>)Feature.RANDOM_PATCH.configured(Configs.SUGAR_CANE_CONFIG).decorated(Decorators.HEIGHTMAP_DOUBLE_SQUARE).count(4)
         )
      );
      BiomeDefaultFeatures.addDefaultCarvers(biomeGenerationSettings);
      BiomeDefaultFeatures.addDefaultOres(biomeGenerationSettings);
      BiomeDefaultFeatures.addDefaultCrystalFormations(biomeGenerationSettings);
      BiomeDefaultFeatures.addFossilDecoration(biomeGenerationSettings);
      BiomeDefaultFeatures.addInfestedStone(biomeGenerationSettings);
      BiomeDefaultFeatures.addDefaultLakes(biomeGenerationSettings);
      BiomeDefaultFeatures.addDefaultMonsterRoom(biomeGenerationSettings);
      BiomeDefaultFeatures.addMossyStoneBlock(biomeGenerationSettings);
      BiomeDefaultFeatures.addSavannaGrass(biomeGenerationSettings);
      BiomeDefaultFeatures.addFerns(biomeGenerationSettings);
      BiomeDefaultFeatures.addTaigaGrass(biomeGenerationSettings);
      BiomeDefaultFeatures.addDefaultSoftDisks(biomeGenerationSettings);
      net.minecraft.world.level.biome.MobSpawnSettings.Builder mobSpawnInfo = new net.minecraft.world.level.biome.MobSpawnSettings.Builder()
         .setPlayerCanSpawn();
      mobSpawnInfo.addSpawn(MobCategory.MONSTER, new SpawnerData(EntityType.ZOMBIE, 5, 1, 4));
      mobSpawnInfo.addSpawn(MobCategory.CREATURE, new SpawnerData(EntityType.WOLF, 14, 2, 6));
      mobSpawnInfo.addSpawn(MobCategory.AMBIENT, new SpawnerData(EntityType.BAT, 5, 1, 1));
      mobSpawnInfo.addSpawn(MobCategory.CREATURE, new SpawnerData(EntityType.FOX, 2, 1, 1));
      mobSpawnInfo.addSpawn(MobCategory.MONSTER, new SpawnerData(EntityType.CREEPER, 2, 1, 2));
      mobSpawnInfo.addSpawn(MobCategory.MONSTER, new SpawnerData(EntityType.SPIDER, 3, 2, 3));
      mobSpawnInfo.addSpawn(MobCategory.CREATURE, new SpawnerData(EntityType.PIG, 5, 3, 6));
      return new BiomeBuilder()
         .precipitation(Precipitation.RAIN)
         .biomeCategory(BiomeCategory.FOREST)
         .depth(0.3F)
         .scale(0.4F)
         .temperature(0.2F)
         .downfall(0.5F)
         .specialEffects(effects)
         .mobSpawnSettings(mobSpawnInfo.build())
         .generationSettings(biomeGenerationSettings.build())
         .build();
   }

   public static void init() {
      Registry.register(BuiltinRegistries.CONFIGURED_SURFACE_BUILDER, new ResourceLocation("flavourfull", "wolffir_forest_peaks"), SURFACE_BUILDER);
      CONFIGURED_FEATURES.forEach(
         (resourceLocation, configuredFeature) -> Registry.register(BuiltinRegistries.CONFIGURED_FEATURE, resourceLocation, configuredFeature)
      );
      BiomeDictionary.addTypes(
         ResourceKey.create(Registry.BIOME_REGISTRY, BuiltinRegistries.BIOME.getKey(FlavourfullModBiomes.WOLFFIR_FOREST_PEAKS)),
         new Type[]{Type.RARE, Type.OVERWORLD, Type.MAGICAL, Type.FOREST, Type.MUSHROOM}
      );
      BiomeManager.addBiome(
         BiomeType.WARM,
         new BiomeEntry(ResourceKey.create(Registry.BIOME_REGISTRY, BuiltinRegistries.BIOME.getKey(FlavourfullModBiomes.WOLFFIR_FOREST_PEAKS)), 2)
      );
   }

   private static ConfiguredFeature<?, ?> register(String name, ConfiguredFeature<?, ?> configuredFeature) {
      CONFIGURED_FEATURES.put(new ResourceLocation("flavourfull", name + "_wolffir_forest_peaks"), configuredFeature);
      return configuredFeature;
   }
}
