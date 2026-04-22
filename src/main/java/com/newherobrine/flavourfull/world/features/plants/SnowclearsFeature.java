package com.newherobrine.flavourfull.world.features.plants;

import java.util.Set;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.DefaultFlowerFeature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.blockplacers.SimpleBlockPlacer;
import net.minecraft.world.level.levelgen.feature.configurations.HeightmapConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration.GrassConfigurationBuilder;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.placement.FeatureDecorator;

public class SnowclearsFeature extends DefaultFlowerFeature {
   public static final SnowclearsFeature FEATURE = (SnowclearsFeature)new SnowclearsFeature().setRegistryName("flavourfull:snowclears");
   public static final ConfiguredFeature<?, ?> CONFIGURED_FEATURE = (ConfiguredFeature<?, ?>)((ConfiguredFeature)((ConfiguredFeature)FEATURE.configured(
               new GrassConfigurationBuilder(new SimpleStateProvider(FlavourfullModBlocks.SNOWCLEARS.defaultBlockState()), SimpleBlockPlacer.INSTANCE)
                  .tries(48)
                  .build()
            )
            .decorated(FeatureDecorator.HEIGHTMAP.configured(new HeightmapConfiguration(Types.MOTION_BLOCKING)))
            .squared())
         .rarity(32))
      .count(28);
   public static final Set<ResourceLocation> GENERATE_BIOMES = Set.of(new ResourceLocation("flavourfull:frosty_mountain_valley"));

   public SnowclearsFeature() {
      super(RandomPatchConfiguration.CODEC);
   }

   public boolean place(FeaturePlaceContext<RandomPatchConfiguration> context) {
      WorldGenLevel world = context.level();
      ResourceKey<Level> dimensionType = world.getLevel().dimension();
      boolean dimensionCriteria = false;
      if (dimensionType == Level.OVERWORLD) {
         dimensionCriteria = true;
      }

      return !dimensionCriteria ? false : super.place(context);
   }
}
