package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import net.minecraft.world.food.FoodProperties.Builder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class CaramelItem extends Item {
   public CaramelItem() {
      super(
         new Properties()
            .tab(FlavourfullModTabs.TAB_FLAVOURFULL)
            .stacksTo(64)
            .rarity(Rarity.COMMON)
            .food(new Builder().nutrition(1).saturationMod(0.5F).build())
      );
      this.setRegistryName("caramel");
   }

   public int getUseDuration(ItemStack stack) {
      return 24;
   }
}
