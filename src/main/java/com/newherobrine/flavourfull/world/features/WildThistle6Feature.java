package com.newherobrine.flavourfull.world.features;

import java.util.List;
import java.util.Set;
import com.newherobrine.flavourfull.procedures.WildThistleAdditionalGenerationConditionProcedure;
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

public class WildThistle6Feature extends Feature<NoneFeatureConfiguration> {
   public static final WildThistle6Feature FEATURE = (WildThistle6Feature)new WildThistle6Feature().setRegistryName("flavourfull:wild_thistle_6");
   public static final ConfiguredFeature<?, ?> CONFIGURED_FEATURE = FEATURE.configured(FeatureConfiguration.NONE);
   public static final Set<ResourceLocation> GENERATE_BIOMES = null;
   private final List<Block> base_blocks = List.of(Blocks.SOUL_SAND);
   private StructureTemplate template = null;

   public WildThistle6Feature() {
      super(NoneFeatureConfiguration.CODEC);
   }

   public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
      boolean dimensionCriteria = false;
      ResourceKey<Level> dimensionType = context.level().getLevel().dimension();
      if (dimensionType == Level.NETHER) {
         dimensionCriteria = true;
      }

      if (!dimensionCriteria) {
         return false;
      } else {
         if (this.template == null) {
            this.template = context.level().getLevel().getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "wild_soul_whistle"));
         }

         if (this.template == null) {
            return false;
         } else if (context.random().nextInt(1000000) + 1 <= 1000000) {
            boolean anyPlaced = false;
            int count = context.random().nextInt(1) + 16;

            for (int a = 0; a < count; a++) {
               int i = context.origin().getX() + context.random().nextInt(16);
               int k = context.origin().getZ() + context.random().nextInt(16);
               int j = context.level().getHeight(Types.OCEAN_FLOOR_WG, i, k);
               j = Math.abs(context.random().nextInt(Math.max(1, j)) - 24);
               if (this.base_blocks.contains(context.level().getBlockState(new BlockPos(i, j, k)).getBlock())) {
                  BlockPos spawnTo = new BlockPos(i + 0, j + 0, k + 0);
                  WorldGenLevel world = context.level();
                  int x = spawnTo.getX();
                  int y = spawnTo.getY();
                  int z = spawnTo.getZ();
                  if (WildThistleAdditionalGenerationConditionProcedure.execute(world, (double)x, (double)y, (double)z)
                     && this.template
                        .placeInWorld(
                           context.level(),
                           spawnTo,
                           spawnTo,
                           new StructurePlaceSettings()
                              .setMirror(Mirror.values()[context.random().nextInt(2)])
                              .setRotation(Rotation.values()[context.random().nextInt(3)])
                              .setRandom(context.random())
                              .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK)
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
