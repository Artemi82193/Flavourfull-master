package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class SpicyPepperSeedsItem extends Item {
   public SpicyPepperSeedsItem() {
      super(new Properties().tab(FlavourfullModTabs.TAB_FLAVOURFULL).stacksTo(64).rarity(Rarity.COMMON));
      this.setRegistryName("spicy_pepper_seeds");
   }

   public int getUseDuration(ItemStack itemstack) {
      return 0;
   }
}
