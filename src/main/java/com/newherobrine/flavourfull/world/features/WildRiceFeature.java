package com.newherobrine.flavourfull.world.features;

import java.util.Set;
import com.newherobrine.flavourfull.procedures.WildRiceAdditionalGenerationConditionProcedure;
import com.newherobrine.flavourfull.procedures.WildRiceOnStructureInstanceGeneratedProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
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

public class WildRiceFeature extends Feature<NoneFeatureConfiguration> {
   public static final WildRiceFeature FEATURE = (WildRiceFeature)new WildRiceFeature().setRegistryName("flavourfull:wild_rice");
   public static final ConfiguredFeature<?, ?> CONFIGURED_FEATURE = FEATURE.configured(FeatureConfiguration.NONE);
   public static final Set<ResourceLocation> GENERATE_BIOMES = null;
   private StructureTemplate template = null;

   public WildRiceFeature() {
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
            this.template = context.level().getLevel().getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "rice_stage6"));
         }

         if (this.template == null) {
            return false;
         } else if (context.random().nextInt(1000000) + 1 <= 100000) {
            boolean anyPlaced = false;
            int count = context.random().nextInt(5) + 4;

            for (int a = 0; a < count; a++) {
               int i = context.origin().getX() + context.random().nextInt(16);
               int k = context.origin().getZ() + context.random().nextInt(16);
               int j = context.level().getHeight(Types.WORLD_SURFACE_WG, i, k);
               BlockPos spawnTo = new BlockPos(i + 0, --j + 0, k + 0);
               WorldGenLevel world = context.level();
               int x = spawnTo.getX();
               int y = spawnTo.getY();
               int z = spawnTo.getZ();
               if (WildRiceAdditionalGenerationConditionProcedure.execute(world, (double)x, (double)y, (double)z)
                  && this.template
                     .placeInWorld(
                        context.level(),
                        spawnTo,
                        spawnTo,
                        new StructurePlaceSettings()
                           .setMirror(Mirror.NONE)
                           .setRotation(Rotation.NONE)
                           .setRandom(context.random())
                           .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK)
                           .setIgnoreEntities(false),
                        context.random(),
                        2
                     )) {
                  WildRiceOnStructureInstanceGeneratedProcedure.execute(world, (double)x, (double)y, (double)z);
                  anyPlaced = true;
               }
            }

            return anyPlaced;
         } else {
            return false;
         }
      }
   }
}
