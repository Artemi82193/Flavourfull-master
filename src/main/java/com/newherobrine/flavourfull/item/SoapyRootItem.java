package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class SoapyRootItem extends Item {
   public SoapyRootItem() {
      super(new Properties().tab(FlavourfullModTabs.TAB_FLAVOURFULL).stacksTo(64).rarity(Rarity.COMMON));
      this.setRegistryName("soapy_root");
   }

   public int getUseDuration(ItemStack itemstack) {
      return 0;
   }
}
