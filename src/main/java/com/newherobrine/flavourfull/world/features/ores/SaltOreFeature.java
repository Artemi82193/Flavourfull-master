package com.newherobrine.flavourfull.world.features.ores;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.Set;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import com.newherobrine.flavourfull.procedures.SaltOreAdditionalGenerationConditionProcedure;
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

public class SaltOreFeature extends OreFeature {
   public static final SaltOreFeature FEATURE = (SaltOreFeature)new SaltOreFeature().setRegistryName("flavourfull:salt_ore");
   public static final ConfiguredFeature<?, ?> CONFIGURED_FEATURE = (ConfiguredFeature<?, ?>)((ConfiguredFeature)((ConfiguredFeature)FEATURE.configured(
               new OreConfiguration(SaltOreFeature.SaltOreFeatureRuleTest.INSTANCE, FlavourfullModBlocks.SALT_ORE.defaultBlockState(), 17)
            )
            .range(new RangeDecoratorConfiguration(UniformHeight.of(VerticalAnchor.absolute(32), VerticalAnchor.absolute(64)))))
         .squared())
      .count(10);
   public static final Set<ResourceLocation> GENERATE_BIOMES = null;

   public SaltOreFeature() {
      super(OreConfiguration.CODEC);
   }

   public boolean place(FeaturePlaceContext<OreConfiguration> context) {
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
         return !SaltOreAdditionalGenerationConditionProcedure.execute(world, (double)x, (double)y, (double)z) ? false : super.place(context);
      }
   }

   private static class SaltOreFeatureRuleTest extends RuleTest {
      static final SaltOreFeature.SaltOreFeatureRuleTest INSTANCE = new SaltOreFeature.SaltOreFeatureRuleTest();
      static final Codec<SaltOreFeature.SaltOreFeatureRuleTest> codec = Codec.unit(() -> INSTANCE);
      static final RuleTestType<SaltOreFeature.SaltOreFeatureRuleTest> CUSTOM_MATCH = (RuleTestType<SaltOreFeature.SaltOreFeatureRuleTest>)Registry.register(
         Registry.RULE_TEST, new ResourceLocation("flavourfull:salt_ore_match"), (RuleTestType)() -> codec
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
