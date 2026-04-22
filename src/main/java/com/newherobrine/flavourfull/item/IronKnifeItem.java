package com.newherobrine.flavourfull.item;

import com.newherobrine.flavourfull.init.FlavourfullModTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.state.BlockState;

public class IronKnifeItem extends Item {
   public IronKnifeItem() {
      super(new Properties().tab(FlavourfullModTabs.TAB_FLAVOURFULL).stacksTo(64).rarity(Rarity.COMMON));
      this.setRegistryName("iron_knife");
   }

   public boolean hasCraftingRemainingItem() {
      return true;
   }

   public ItemStack getContainerItem(ItemStack itemstack) {
      return new ItemStack(this);
   }

   public int getUseDuration(ItemStack itemstack) {
      return 0;
   }

   public float getDestroySpeed(ItemStack par1ItemStack, BlockState par2Block) {
      return 1.5F;
   }
}
