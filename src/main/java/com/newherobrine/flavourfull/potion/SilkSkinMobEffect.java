package com.newherobrine.flavourfull.potion;

import com.newherobrine.flavourfull.procedures.SilkSkinOnEffectActiveTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class SilkSkinMobEffect extends MobEffect {
   public SilkSkinMobEffect() {
      super(MobEffectCategory.HARMFUL, -39373);
      this.setRegistryName("silk_skin");
   }

   public String getDescriptionId() {
      return "effect.flavourfull.silk_skin";
   }

   public void applyEffectTick(LivingEntity entity, int amplifier) {
      Level world = entity.level;
      double x = entity.getX();
      double y = entity.getY();
      double z = entity.getZ();
      SilkSkinOnEffectActiveTickProcedure.execute(world, x, y, z, entity);
   }

   public boolean isDurationEffectTick(int duration, int amplifier) {
      return true;
   }
}
