package com.newherobrine.flavourfull.procedures;

import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class ProteinActiveProcedure {
   @SubscribeEvent
   public static void onEntityHealed(LivingHealEvent event) {
      Entity entity = event.getEntity();
      execute(event, entity);
   }

   public static void execute(Entity entity) {
      execute(null, entity);
   }

   private static void execute(@Nullable Event event, Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(FlavourfullModMobEffects.PROTEIN) && entity instanceof LivingEntity _entity) {
            float var10001;
            int var10002;
            label23: {
               var10001 = entity instanceof LivingEntity _livEntx ? _livEntx.getHealth() : -1.0F;
               if (entity instanceof LivingEntity _livEntxx && _livEntxx.hasEffect(FlavourfullModMobEffects.PROTEIN)) {
                  var10002 = _livEntxx.getEffect(FlavourfullModMobEffects.PROTEIN).getAmplifier();
                  break label23;
               }

               var10002 = 0;
            }

            _entity.setHealth(var10001 + (float)var10002 + 1.0F);
         }
      }
   }
}
