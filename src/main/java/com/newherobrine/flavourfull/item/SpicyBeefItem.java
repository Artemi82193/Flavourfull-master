package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import com.newherobrine.flavourfull.procedures.SpicyBeefFoodEatenProcedure;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties.Builder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;

public class SpicyBeefItem extends Item {
   public SpicyBeefItem() {
      super(
         new Properties()
            .tab(FlavourfullModTabs.TAB_FLAVOURFULL)
            .stacksTo(64)
            .rarity(Rarity.COMMON)
            .food(new Builder().nutrition(12).saturationMod(0.6F).build())
      );
      this.setRegistryName("spicy_beef");
   }

   public int getUseDuration(ItemStack stack) {
      return 48;
   }

   public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
      ItemStack retval = super.finishUsingItem(itemstack, world, entity);
      double x = entity.getX();
      double y = entity.getY();
      double z = entity.getZ();
      SpicyBeefFoodEatenProcedure.execute(entity);
      return retval;
   }
}
