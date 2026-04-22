package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import net.minecraft.world.food.FoodProperties.Builder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class OnionRingsItem extends Item {
   public OnionRingsItem() {
      super(
         new Properties()
            .tab(FlavourfullModTabs.TAB_FLAVOURFULL)
            .stacksTo(64)
            .rarity(Rarity.COMMON)
            .food(new Builder().nutrition(2).saturationMod(0.3F).alwaysEat().build())
      );
      this.setRegistryName("onion_rings");
   }

   public int getUseDuration(ItemStack stack) {
      return 16;
   }
}
