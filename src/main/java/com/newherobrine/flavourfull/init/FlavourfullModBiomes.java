package com.newherobrine.flavourfull.init;

import java.util.ArrayList;
import java.util.List;
import com.newherobrine.flavourfull.world.biome.FrostyMountainValleyBiome;
import com.newherobrine.flavourfull.world.biome.WolffirForestBiome;
import com.newherobrine.flavourfull.world.biome.WolffirForestPeaksBiome;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.event.RegistryEvent.Register;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class FlavourfullModBiomes {
   private static final List<Biome> REGISTRY = new ArrayList<>();
   public static Biome WOLFFIR_FOREST = register("wolffir_forest", WolffirForestBiome.createBiome());
   public static Biome WOLFFIR_FOREST_PEAKS = register("wolffir_forest_peaks", WolffirForestPeaksBiome.createBiome());
   public static Biome FROSTY_MOUNTAIN_VALLEY = register("frosty_mountain_valley", FrostyMountainValleyBiome.createBiome());

   private static Biome register(String registryname, Biome biome) {
      REGISTRY.add((Biome)biome.setRegistryName(new ResourceLocation("flavourfull", registryname)));
      return biome;
   }

   @SubscribeEvent
   public static void registerBiomes(Register<Biome> event) {
      event.getRegistry().registerAll((Biome[])REGISTRY.toArray(new Biome[0]));
   }

   @SubscribeEvent
   public static void init(FMLCommonSetupEvent event) {
      event.enqueueWork(() -> {
         WolffirForestBiome.init();
         WolffirForestPeaksBiome.init();
         FrostyMountainValleyBiome.init();
      });
   }
}
