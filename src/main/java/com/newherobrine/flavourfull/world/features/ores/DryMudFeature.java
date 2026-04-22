package com.newherobrine.flavourfull.world.features.ores;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.Set;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import com.newherobrine.flavourfull.procedures.DryMudAdditionalGenerationConditionProcedure;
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

public class DryMudFeature extends OreFeature {
   public static final DryMudFeature FEATURE = (DryMudFeature)new DryMudFeature().setRegistryName("flavourfull:dry_mud");
   public static final ConfiguredFeature<?, ?> CONFIGURED_FEATURE = (ConfiguredFeature<?, ?>)((ConfiguredFeature)((ConfiguredFeature)FEATURE.configured(
               new OreConfiguration(DryMudFeature.DryMudFeatureRuleTest.INSTANCE, FlavourfullModBlocks.DRY_MUD.defaultBlockState(), 24)
            )
            .range(new RangeDecoratorConfiguration(UniformHeight.of(VerticalAnchor.absolute(64), VerticalAnchor.absolute(96)))))
         .squared())
      .count(6);
   public static final Set<ResourceLocation> GENERATE_BIOMES = null;

   public DryMudFeature() {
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
         return !DryMudAdditionalGenerationConditionProcedure.execute(world, (double)x, (double)y, (double)z) ? false : super.place(context);
      }
   }

   private static class DryMudFeatureRuleTest extends RuleTest {
      static final DryMudFeature.DryMudFeatureRuleTest INSTANCE = new DryMudFeature.DryMudFeatureRuleTest();
      static final Codec<DryMudFeature.DryMudFeatureRuleTest> codec = Codec.unit(() -> INSTANCE);
      static final RuleTestType<DryMudFeature.DryMudFeatureRuleTest> CUSTOM_MATCH = (RuleTestType<DryMudFeature.DryMudFeatureRuleTest>)Registry.register(
         Registry.RULE_TEST, new ResourceLocation("flavourfull:dry_mud_match"), (RuleTestType)() -> codec
      );

      public boolean test(BlockState blockAt, Random random) {
         boolean blockCriteria = false;
         if (blockAt.getBlock() == Blocks.DIRT) {
            blockCriteria = true;
         }

         if (blockAt.getBlock() == Blocks.PODZOL) {
            blockCriteria = true;
         }

         if (blockAt.getBlock() == Blocks.GRASS_BLOCK) {
            blockCriteria = true;
         }

         return blockCriteria;
      }

      protected RuleTestType<?> getType() {
         return CUSTOM_MATCH;
      }
   }
}
