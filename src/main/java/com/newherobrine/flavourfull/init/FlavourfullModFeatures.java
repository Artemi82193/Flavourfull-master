package com.newherobrine.flavourfull.init;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import com.newherobrine.flavourfull.world.features.CinnamonTreeFeature;
import com.newherobrine.flavourfull.world.features.CranberryWildFeature;
import com.newherobrine.flavourfull.world.features.MediumCinnamonTreeFeature;
import com.newherobrine.flavourfull.world.features.RowanTreeSpawn2Feature;
import com.newherobrine.flavourfull.world.features.RowanTreeSpawn3Feature;
import com.newherobrine.flavourfull.world.features.RowanTreeSpawnFeature;
import com.newherobrine.flavourfull.world.features.SmallCinnamonTreeFeature;
import com.newherobrine.flavourfull.world.features.WildBlueberryFeature;
import com.newherobrine.flavourfull.world.features.WildCabbageFeature;
import com.newherobrine.flavourfull.world.features.WildCornFeature;
import com.newherobrine.flavourfull.world.features.WildFanshroomFeature;
import com.newherobrine.flavourfull.world.features.WildRiceFeature;
import com.newherobrine.flavourfull.world.features.WildThistle2Feature;
import com.newherobrine.flavourfull.world.features.WildThistle3Feature;
import com.newherobrine.flavourfull.world.features.WildThistle4Feature;
import com.newherobrine.flavourfull.world.features.WildThistle5Feature;
import com.newherobrine.flavourfull.world.features.WildThistle6Feature;
import com.newherobrine.flavourfull.world.features.WildThistleFeature;
import com.newherobrine.flavourfull.world.features.WolffirBigNormalFeature;
import com.newherobrine.flavourfull.world.features.WolffirBigTwistedFeature;
import com.newherobrine.flavourfull.world.features.WolffirSmallNormalFeature;
import com.newherobrine.flavourfull.world.features.WolffirSmallTwistedFeature;
import com.newherobrine.flavourfull.world.features.WolffirSmallWeirdFeature;
import com.newherobrine.flavourfull.world.features.ores.DryMudFeature;
import com.newherobrine.flavourfull.world.features.ores.EnchantedSnowFeature;
import com.newherobrine.flavourfull.world.features.ores.HighslateFeature;
import com.newherobrine.flavourfull.world.features.ores.SaltOreFeature;
import com.newherobrine.flavourfull.world.features.plants.FrozenTallGrassFeature;
import com.newherobrine.flavourfull.world.features.plants.MintFeature;
import com.newherobrine.flavourfull.world.features.plants.SaponariaFeature;
import com.newherobrine.flavourfull.world.features.plants.SnowclearsFeature;
import com.newherobrine.flavourfull.world.features.plants.WildCarrotFeature;
import com.newherobrine.flavourfull.world.features.plants.WildCucumberFeature;
import com.newherobrine.flavourfull.world.features.plants.WildOnionFeature;
import com.newherobrine.flavourfull.world.features.plants.WildSpicyPepperFeature;
import com.newherobrine.flavourfull.world.features.plants.WildTomatoFeature;
import net.minecraft.core.Registry;
import net.minecraft.data.BuiltinRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.event.RegistryEvent.Register;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class FlavourfullModFeatures {
   private static final Map<Feature<?>, FlavourfullModFeatures.FeatureRegistration> REGISTRY = new HashMap<>();

   @SubscribeEvent
   public static void registerFeature(Register<Feature<?>> event) {
      event.getRegistry().registerAll((Feature[])REGISTRY.keySet().toArray(new Feature[0]));
      REGISTRY.forEach(
         (feature, registration) -> Registry.register(BuiltinRegistries.CONFIGURED_FEATURE, feature.getRegistryName(), registration.configuredFeature())
      );
   }

   static {
      REGISTRY.put(
         WildCucumberFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.VEGETAL_DECORATION, WildCucumberFeature.GENERATE_BIOMES, WildCucumberFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WildSpicyPepperFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.VEGETAL_DECORATION, WildSpicyPepperFeature.GENERATE_BIOMES, WildSpicyPepperFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WildOnionFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.VEGETAL_DECORATION, WildOnionFeature.GENERATE_BIOMES, WildOnionFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         SaponariaFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.VEGETAL_DECORATION, SaponariaFeature.GENERATE_BIOMES, SaponariaFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         WildTomatoFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.VEGETAL_DECORATION, WildTomatoFeature.GENERATE_BIOMES, WildTomatoFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         WildCarrotFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.VEGETAL_DECORATION, WildCarrotFeature.GENERATE_BIOMES, WildCarrotFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         FrozenTallGrassFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.VEGETAL_DECORATION, FrozenTallGrassFeature.GENERATE_BIOMES, FrozenTallGrassFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         SnowclearsFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.VEGETAL_DECORATION, SnowclearsFeature.GENERATE_BIOMES, SnowclearsFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         MintFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.VEGETAL_DECORATION, MintFeature.GENERATE_BIOMES, MintFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         EnchantedSnowFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.UNDERGROUND_ORES, EnchantedSnowFeature.GENERATE_BIOMES, EnchantedSnowFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         HighslateFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.UNDERGROUND_ORES, HighslateFeature.GENERATE_BIOMES, HighslateFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         DryMudFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.UNDERGROUND_ORES, DryMudFeature.GENERATE_BIOMES, DryMudFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         SaltOreFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.UNDERGROUND_ORES, SaltOreFeature.GENERATE_BIOMES, SaltOreFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         WildCornFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.SURFACE_STRUCTURES, WildCornFeature.GENERATE_BIOMES, WildCornFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         WildRiceFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(Decoration.SURFACE_STRUCTURES, WildRiceFeature.GENERATE_BIOMES, WildRiceFeature.CONFIGURED_FEATURE)
      );
      REGISTRY.put(
         WildCabbageFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, WildCabbageFeature.GENERATE_BIOMES, WildCabbageFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         SmallCinnamonTreeFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, SmallCinnamonTreeFeature.GENERATE_BIOMES, SmallCinnamonTreeFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         CinnamonTreeFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, CinnamonTreeFeature.GENERATE_BIOMES, CinnamonTreeFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         MediumCinnamonTreeFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, MediumCinnamonTreeFeature.GENERATE_BIOMES, MediumCinnamonTreeFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WildBlueberryFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, WildBlueberryFeature.GENERATE_BIOMES, WildBlueberryFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WildThistleFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.UNDERGROUND_STRUCTURES, WildThistleFeature.GENERATE_BIOMES, WildThistleFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WildThistle2Feature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.UNDERGROUND_STRUCTURES, WildThistle2Feature.GENERATE_BIOMES, WildThistle2Feature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WildThistle3Feature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.UNDERGROUND_STRUCTURES, WildThistle3Feature.GENERATE_BIOMES, WildThistle3Feature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WildThistle4Feature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.UNDERGROUND_STRUCTURES, WildThistle4Feature.GENERATE_BIOMES, WildThistle4Feature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WildThistle5Feature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.UNDERGROUND_STRUCTURES, WildThistle5Feature.GENERATE_BIOMES, WildThistle5Feature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WildThistle6Feature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.UNDERGROUND_STRUCTURES, WildThistle6Feature.GENERATE_BIOMES, WildThistle6Feature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WolffirSmallNormalFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, WolffirSmallNormalFeature.GENERATE_BIOMES, WolffirSmallNormalFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WolffirSmallWeirdFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, WolffirSmallWeirdFeature.GENERATE_BIOMES, WolffirSmallWeirdFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WolffirSmallTwistedFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, WolffirSmallTwistedFeature.GENERATE_BIOMES, WolffirSmallTwistedFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WolffirBigNormalFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, WolffirBigNormalFeature.GENERATE_BIOMES, WolffirBigNormalFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WolffirBigTwistedFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, WolffirBigTwistedFeature.GENERATE_BIOMES, WolffirBigTwistedFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         WildFanshroomFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, WildFanshroomFeature.GENERATE_BIOMES, WildFanshroomFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         CranberryWildFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, CranberryWildFeature.GENERATE_BIOMES, CranberryWildFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         RowanTreeSpawnFeature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, RowanTreeSpawnFeature.GENERATE_BIOMES, RowanTreeSpawnFeature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         RowanTreeSpawn2Feature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, RowanTreeSpawn2Feature.GENERATE_BIOMES, RowanTreeSpawn2Feature.CONFIGURED_FEATURE
         )
      );
      REGISTRY.put(
         RowanTreeSpawn3Feature.FEATURE,
         new FlavourfullModFeatures.FeatureRegistration(
            Decoration.SURFACE_STRUCTURES, RowanTreeSpawn3Feature.GENERATE_BIOMES, RowanTreeSpawn3Feature.CONFIGURED_FEATURE
         )
      );
   }

   @EventBusSubscriber
   private static class BiomeFeatureLoader {
      @SubscribeEvent
      public static void addFeatureToBiomes(BiomeLoadingEvent event) {
         for (FlavourfullModFeatures.FeatureRegistration registration : FlavourfullModFeatures.REGISTRY.values()) {
            if (registration.biomes() == null || registration.biomes().contains(event.getName())) {
               event.getGeneration().getFeatures(registration.stage()).add(() -> registration.configuredFeature());
            }
         }
      }
   }

   private static record FeatureRegistration(Decoration stage, Set<ResourceLocation> biomes, ConfiguredFeature<?, ?> configuredFeature) {
   }
}
