package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import net.minecraft.world.food.FoodProperties.Builder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class SweetStuffedPumpkinItem extends Item {
   public SweetStuffedPumpkinItem() {
      super(
         new Properties()
            .tab(FlavourfullModTabs.TAB_FLAVOURFULL)
            .stacksTo(64)
            .rarity(Rarity.COMMON)
            .food(new Builder().nutrition(12).saturationMod(0.6F).build())
      );
      this.setRegistryName("sweet_stuffed_pumpkin");
   }

   public int getUseDuration(ItemStack stack) {
      return 48;
   }
}
