package com.newherobrine.flavourfull.init;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import com.newherobrine.flavourfull.client.particle.SoapBubbleParticle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ParticleFactoryRegisterEvent;
import net.minecraftforge.event.RegistryEvent.Register;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(
   bus = Bus.MOD,
   value = {Dist.CLIENT}
)
public class FlavourfullModParticles {
   private static final Map<ParticleType<?>, Function<SpriteSet, ParticleProvider<SimpleParticleType>>> REGISTRY = new HashMap<>();
   public static final SimpleParticleType SOAP_BUBBLE = register(
      (ParticleType<?>)new SimpleParticleType(false).setRegistryName("soap_bubble"), SoapBubbleParticle::provider
   );

   private static SimpleParticleType register(ParticleType<?> particle, Function<SpriteSet, ParticleProvider<SimpleParticleType>> provider) {
      REGISTRY.put(particle, provider);
      return (SimpleParticleType)particle;
   }

   @SubscribeEvent
   public static void registerParticleTypes(Register<ParticleType<?>> event) {
      event.getRegistry().registerAll((ParticleType[])REGISTRY.keySet().toArray(new ParticleType[0]));
   }

   @SubscribeEvent
   public static void registerParticles(ParticleFactoryRegisterEvent event) {
      REGISTRY.forEach(
         (particle, provider) -> Minecraft.getInstance().particleEngine.register(particle, spriteSet -> (ParticleProvider)provider.apply(spriteSet))
      );
   }
}
