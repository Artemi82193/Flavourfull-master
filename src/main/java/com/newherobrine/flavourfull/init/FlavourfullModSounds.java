package com.newherobrine.flavourfull.init;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.event.RegistryEvent.Register;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class FlavourfullModSounds {
   public static Map<ResourceLocation, SoundEvent> REGISTRY = new HashMap<>();

   @SubscribeEvent
   public static void registerSounds(Register<SoundEvent> event) {
      for (Entry<ResourceLocation, SoundEvent> sound : REGISTRY.entrySet()) {
         event.getRegistry().register((SoundEvent)sound.getValue().setRegistryName(sound.getKey()));
      }
   }

   static {
      REGISTRY.put(new ResourceLocation("flavourfull", "stove_cooking"), new SoundEvent(new ResourceLocation("flavourfull", "stove_cooking")));
      REGISTRY.put(new ResourceLocation("flavourfull", "ice_crack"), new SoundEvent(new ResourceLocation("flavourfull", "ice_crack")));
   }
}
