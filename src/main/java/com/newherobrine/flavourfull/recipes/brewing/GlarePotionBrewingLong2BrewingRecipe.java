package com.newherobrine.flavourfull.recipes.brewing;

import com.newherobrine.flavourfull.init.FlavourfullModPotions;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class GlarePotionBrewingLong2BrewingRecipe implements IBrewingRecipe {
   @SubscribeEvent
   public static void init(FMLCommonSetupEvent event) {
      event.enqueueWork(() -> BrewingRecipeRegistry.addRecipe(new GlarePotionBrewingLong2BrewingRecipe()));
   }

   public boolean isInput(ItemStack input) {
      Item inputItem = input.getItem();
      return (inputItem == Items.POTION || inputItem == Items.SPLASH_POTION || inputItem == Items.LINGERING_POTION)
         && PotionUtils.getPotion(input) == FlavourfullModPotions.SILK_SKIN_POTION_BOTTLE;
   }

   public boolean isIngredient(ItemStack ingredient) {
      return ingredient.getItem() == Items.REDSTONE;
   }

   public ItemStack getOutput(ItemStack input, ItemStack ingredient) {
      return this.isInput(input) && this.isIngredient(ingredient)
         ? PotionUtils.setPotion(new ItemStack(input.getItem()), FlavourfullModPotions.SILK_SKIN_POTION_LONG)
         : ItemStack.EMPTY;
   }
}
