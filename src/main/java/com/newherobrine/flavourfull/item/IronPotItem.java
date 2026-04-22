package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class IronPotItem extends Item {
   public IronPotItem() {
      super(new Properties().tab(FlavourfullModTabs.TAB_FLAVOURFULL).stacksTo(1).rarity(Rarity.COMMON));
      this.setRegistryName("iron_pot");
   }

   public int getUseDuration(ItemStack itemstack) {
      return 0;
   }
}
