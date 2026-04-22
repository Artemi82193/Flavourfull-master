package com.newherobrine.flavourfull.world.features.ores;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.Set;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RangeDecoratorConfiguration;
import net.minecraft.world.level.levelgen.heightproviders.UniformHeight;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTestType;

public class HighslateFeature extends OreFeature {
   public static final HighslateFeature FEATURE = (HighslateFeature)new HighslateFeature().setRegistryName("flavourfull:highslate");
   public static final ConfiguredFeature<?, ?> CONFIGURED_FEATURE = (ConfiguredFeature<?, ?>)((ConfiguredFeature)((ConfiguredFeature)FEATURE.configured(
               new OreConfiguration(HighslateFeature.HighslateFeatureRuleTest.INSTANCE, FlavourfullModBlocks.HIGHSLATE.defaultBlockState(), 28)
            )
            .range(new RangeDecoratorConfiguration(UniformHeight.of(VerticalAnchor.absolute(80), VerticalAnchor.absolute(160)))))
         .squared())
      .count(32);
   public static final Set<ResourceLocation> GENERATE_BIOMES = Set.of(new ResourceLocation("flavourfull:frosty_mountain_valley"));

   public HighslateFeature() {
      super(OreConfiguration.CODEC);
   }

   public boolean place(FeaturePlaceContext<OreConfiguration> context) {
      WorldGenLevel world = context.level();
      ResourceKey<Level> dimensionType = world.getLevel().dimension();
      boolean dimensionCriteria = false;
      if (dimensionType == Level.OVERWORLD) {
         dimensionCriteria = true;
      }

      return !dimensionCriteria ? false : super.place(context);
   }

   private static class HighslateFeatureRuleTest extends RuleTest {
      static final HighslateFeature.HighslateFeatureRuleTest INSTANCE = new HighslateFeature.HighslateFeatureRuleTest();
      static final Codec<HighslateFeature.HighslateFeatureRuleTest> codec = Codec.unit(() -> INSTANCE);
      static final RuleTestType<HighslateFeature.HighslateFeatureRuleTest> CUSTOM_MATCH = (RuleTestType<HighslateFeature.HighslateFeatureRuleTest>)Registry.register(
         Registry.RULE_TEST, new ResourceLocation("flavourfull:highslate_match"), (RuleTestType)() -> codec
      );

      public boolean test(BlockState blockAt, Random random) {
         boolean blockCriteria = false;
         if (blockAt.getBlock() == Blocks.STONE) {
            blockCriteria = true;
         }

         return blockCriteria;
      }

      protected RuleTestType<?> getType() {
         return CUSTOM_MATCH;
      }
   }
}
