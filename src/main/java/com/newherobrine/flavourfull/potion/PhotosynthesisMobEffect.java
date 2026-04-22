package com.newherobrine.flavourfull.potion;

import com.newherobrine.flavourfull.procedures.PhotosynthesisEffectExpiresProcedure;
import com.newherobrine.flavourfull.procedures.PhotosynthesisOnEffectActiveTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.level.Level;

public class PhotosynthesisMobEffect extends MobEffect {
   public PhotosynthesisMobEffect() {
      super(MobEffectCategory.BENEFICIAL, -16724941);
      this.setRegistryName("photosynthesis");
   }

   public String getDescriptionId() {
      return "effect.flavourfull.photosynthesis";
   }

   public void applyEffectTick(LivingEntity entity, int amplifier) {
      Level world = entity.level;
      double x = entity.getX();
      double y = entity.getY();
      double z = entity.getZ();
      PhotosynthesisOnEffectActiveTickProcedure.execute(world, x, y, z, entity);
   }

   public void removeAttributeModifiers(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
      super.removeAttributeModifiers(entity, attributeMap, amplifier);
      Level world = entity.level;
      double x = entity.getX();
      double y = entity.getY();
      double z = entity.getZ();
      PhotosynthesisEffectExpiresProcedure.execute(entity);
   }

   public boolean isDurationEffectTick(int duration, int amplifier) {
      return true;
   }
}
