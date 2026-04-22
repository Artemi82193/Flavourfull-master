package com.newherobrine.flavourfull.init;

import java.util.ArrayList;
import java.util.List;
import com.newherobrine.flavourfull.potion.EternalColdMobEffect;
import com.newherobrine.flavourfull.potion.HeatUpMobEffect;
import com.newherobrine.flavourfull.potion.InstabilityEffectMobEffect;
import com.newherobrine.flavourfull.potion.PhotosynthesisMobEffect;
import com.newherobrine.flavourfull.potion.ProteinEffectMobEffect;
import com.newherobrine.flavourfull.potion.SilkSkinMobEffect;
import com.newherobrine.flavourfull.potion.SpicyMobEffect;
import com.newherobrine.flavourfull.potion.SweetneesEffectMobEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.event.RegistryEvent.Register;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class FlavourfullModMobEffects {
   private static final List<MobEffect> REGISTRY = new ArrayList<>();
   public static final MobEffect SPICY = register(new SpicyMobEffect());
   public static final MobEffect SWEETNESS = register(new SweetneesEffectMobEffect());
   public static final MobEffect PROTEIN = register(new ProteinEffectMobEffect());
   public static final MobEffect INSTABILITY = register(new InstabilityEffectMobEffect());
   public static final MobEffect PHOTOSYNTHESIS = register(new PhotosynthesisMobEffect());
   public static final MobEffect SILK_SKIN = register(new SilkSkinMobEffect());
   public static final MobEffect ETERNAL_COLD = register(new EternalColdMobEffect());
   public static final MobEffect HEAT_UP = register(new HeatUpMobEffect());

   private static MobEffect register(MobEffect effect) {
      REGISTRY.add(effect);
      return effect;
   }

   @SubscribeEvent
   public static void registerMobEffects(Register<MobEffect> event) {
      event.getRegistry().registerAll((MobEffect[])REGISTRY.toArray(new MobEffect[0]));
   }
}
