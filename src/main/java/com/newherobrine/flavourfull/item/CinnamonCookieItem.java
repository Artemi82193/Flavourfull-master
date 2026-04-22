package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import com.newherobrine.flavourfull.procedures.CinnamonCookieFoodEatenProcedure;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties.Builder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;

public class CinnamonCookieItem extends Item {
   public CinnamonCookieItem() {
      super(
         new Properties()
            .tab(FlavourfullModTabs.TAB_FLAVOURFULL)
            .stacksTo(64)
            .rarity(Rarity.COMMON)
            .food(new Builder().nutrition(2).saturationMod(0.2F).build())
      );
      this.setRegistryName("cinnamon_cookie");
   }

   public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
      ItemStack retval = super.finishUsingItem(itemstack, world, entity);
      double x = entity.getX();
      double y = entity.getY();
      double z = entity.getZ();
      CinnamonCookieFoodEatenProcedure.execute(entity);
      return retval;
   }
}
