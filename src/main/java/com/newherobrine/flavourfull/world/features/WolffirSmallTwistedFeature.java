package com.newherobrine.flavourfull.world.features;

import java.util.List;
import java.util.Set;
import com.newherobrine.flavourfull.procedures.WolffirSmallNormalAdditionalGenerationConditionProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public class WolffirSmallTwistedFeature extends Feature<NoneFeatureConfiguration> {
   public static final WolffirSmallTwistedFeature FEATURE = (WolffirSmallTwistedFeature)new WolffirSmallTwistedFeature()
      .setRegistryName("flavourfull:wolffir_small_twisted");
   public static final ConfiguredFeature<?, ?> CONFIGURED_FEATURE = FEATURE.configured(FeatureConfiguration.NONE);
   public static final Set<ResourceLocation> GENERATE_BIOMES = Set.of(
      new ResourceLocation("flavourfull:wolffir_forest"), new ResourceLocation("flavourfull:wolffir_forest_peaks")
   );
   private final List<Block> base_blocks = List.of(Blocks.GRASS_BLOCK);
   private StructureTemplate template = null;

   public WolffirSmallTwistedFeature() {
      super(NoneFeatureConfiguration.CODEC);
   }

   public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
      boolean dimensionCriteria = false;
      ResourceKey<Level> dimensionType = context.level().getLevel().dimension();
      if (dimensionType == Level.OVERWORLD) {
         dimensionCriteria = true;
      }

      if (!dimensionCriteria) {
         return false;
      } else {
         if (this.template == null) {
            this.template = context.level().getLevel().getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "wolffir_twisted_small"));
         }

         if (this.template == null) {
            return false;
         } else if (context.random().nextInt(1000000) + 1 <= 800000) {
            boolean anyPlaced = false;
            int count = context.random().nextInt(3) + 1;

            for (int a = 0; a < count; a++) {
               int i = context.origin().getX() + context.random().nextInt(16);
               int k = context.origin().getZ() + context.random().nextInt(16);
               int j = context.level().getHeight(Types.OCEAN_FLOOR_WG, i, k);
               if (this.base_blocks.contains(context.level().getBlockState(new BlockPos(i, --j, k)).getBlock())) {
                  BlockPos spawnTo = new BlockPos(i + -2, j + 1, k + -2);
                  WorldGenLevel world = context.level();
                  int x = spawnTo.getX();
                  int y = spawnTo.getY();
                  int z = spawnTo.getZ();
                  if (WolffirSmallNormalAdditionalGenerationConditionProcedure.execute(world, (double)x, (double)y, (double)z)
                     && this.template
                        .placeInWorld(
                           context.level(),
                           spawnTo,
                           spawnTo,
                           new StructurePlaceSettings()
                              .setMirror(Mirror.NONE)
                              .setRotation(Rotation.NONE)
                              .setRandom(context.random())
                              .addProcessor(BlockIgnoreProcessor.STRUCTURE_AND_AIR)
                              .setIgnoreEntities(false),
                           context.random(),
                           2
                        )) {
                     anyPlaced = true;
                  }
               }
            }

            return anyPlaced;
         } else {
            return false;
         }
      }
   }
}
