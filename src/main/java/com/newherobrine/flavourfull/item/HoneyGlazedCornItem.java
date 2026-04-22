package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import net.minecraft.world.food.FoodProperties.Builder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class HoneyGlazedCornItem extends Item {
   public HoneyGlazedCornItem() {
      super(
         new Properties()
            .tab(FlavourfullModTabs.TAB_FLAVOURFULL)
            .stacksTo(64)
            .rarity(Rarity.COMMON)
            .food(new Builder().nutrition(8).saturationMod(1.2F).build())
      );
      this.setRegistryName("honey_glazed_corn");
   }

   public int getUseDuration(ItemStack stack) {
      return 48;
   }
}
