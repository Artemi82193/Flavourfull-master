package com.newherobrine.flavourfull.init;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.event.RegistryEvent.Register;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class FlavourfullModPotions {
   private static final List<Potion> REGISTRY = new ArrayList<>();
   public static final Potion PHOTOSYNTHESIS_POTION = register(
      (Potion)new Potion(new MobEffectInstance[]{new MobEffectInstance(FlavourfullModMobEffects.PHOTOSYNTHESIS, 3600, 0, false, true)})
         .setRegistryName("photosynthesis_potion")
   );
   public static final Potion PHOTOSYNTHESIS_LONG = register(
      (Potion)new Potion(new MobEffectInstance[]{new MobEffectInstance(FlavourfullModMobEffects.PHOTOSYNTHESIS, 9600, 0, false, true)})
         .setRegistryName("photosynthesis_long")
   );
   public static final Potion SILK_SKIN_POTION_BOTTLE = register(
      (Potion)new Potion(new MobEffectInstance[]{new MobEffectInstance(FlavourfullModMobEffects.SILK_SKIN, 3600, 0, false, true)})
         .setRegistryName("silk_skin_potion_bottle")
   );
   public static final Potion SILK_SKIN_POTION_LONG = register(
      (Potion)new Potion(new MobEffectInstance[]{new MobEffectInstance(FlavourfullModMobEffects.SILK_SKIN, 9600, 0, false, true)})
         .setRegistryName("silk_skin_potion_long")
   );

   private static Potion register(Potion potion) {
      REGISTRY.add(potion);
      return potion;
   }

   @SubscribeEvent
   public static void registerPotions(Register<Potion> event) {
      event.getRegistry().registerAll((Potion[])REGISTRY.toArray(new Potion[0]));
   }
}
