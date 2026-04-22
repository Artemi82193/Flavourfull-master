package com.newherobrine.flavourfull.world.features.plants;

import java.util.Set;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import com.newherobrine.flavourfull.procedures.WildCucumberAdditionalGenerationConditionProcedure;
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

public class WildSpicyPepperFeature extends DefaultFlowerFeature {
   public static final WildSpicyPepperFeature FEATURE = (WildSpicyPepperFeature)new WildSpicyPepperFeature().setRegistryName("flavourfull:wild_spicy_pepper");
   public static final ConfiguredFeature<?, ?> CONFIGURED_FEATURE = (ConfiguredFeature<?, ?>)((ConfiguredFeature)((ConfiguredFeature)FEATURE.configured(
               new GrassConfigurationBuilder(new SimpleStateProvider(FlavourfullModBlocks.WILD_SPICY_PEPPER.defaultBlockState()), SimpleBlockPlacer.INSTANCE)
                  .tries(12)
                  .build()
            )
            .decorated(FeatureDecorator.HEIGHTMAP.configured(new HeightmapConfiguration(Types.MOTION_BLOCKING)))
            .squared())
         .rarity(32))
      .count(6);
   public static final Set<ResourceLocation> GENERATE_BIOMES = null;

   public WildSpicyPepperFeature() {
      super(RandomPatchConfiguration.CODEC);
   }

   public boolean place(FeaturePlaceContext<RandomPatchConfiguration> context) {
      WorldGenLevel world = context.level();
      ResourceKey<Level> dimensionType = world.getLevel().dimension();
      boolean dimensionCriteria = false;
      if (dimensionType == Level.OVERWORLD) {
         dimensionCriteria = true;
      }

      if (!dimensionCriteria) {
         return false;
      } else {
         int x = context.origin().getX();
         int y = context.origin().getY();
         int z = context.origin().getZ();
         return !WildCucumberAdditionalGenerationConditionProcedure.execute(world, (double)x, (double)y, (double)z) ? false : super.place(context);
      }
   }
}
