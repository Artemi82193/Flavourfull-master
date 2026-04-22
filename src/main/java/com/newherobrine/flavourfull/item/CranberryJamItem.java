package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import net.minecraft.world.food.FoodProperties.Builder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class CranberryJamItem extends Item {
   public CranberryJamItem() {
      super(
         new Properties()
            .tab(FlavourfullModTabs.TAB_FLAVOURFULL)
            .stacksTo(64)
            .rarity(Rarity.COMMON)
            .food(new Builder().nutrition(6).saturationMod(0.2F).alwaysEat().build())
      );
      this.setRegistryName("cranberry_jam");
   }

   public int getUseDuration(ItemStack stack) {
      return 36;
   }
}
