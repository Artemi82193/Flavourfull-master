package com.newherobrine.flavourfull.recipes.brewing;

import com.newherobrine.flavourfull.init.FlavourfullModItems;
import com.newherobrine.flavourfull.init.FlavourfullModPotions;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class PhotosynthesisPotionBrewingBrewingRecipe implements IBrewingRecipe {
   @SubscribeEvent
   public static void init(FMLCommonSetupEvent event) {
      event.enqueueWork(() -> BrewingRecipeRegistry.addRecipe(new PhotosynthesisPotionBrewingBrewingRecipe()));
   }

   public boolean isInput(ItemStack input) {
      Item inputItem = input.getItem();
      return (inputItem == Items.POTION || inputItem == Items.SPLASH_POTION || inputItem == Items.LINGERING_POTION)
         && PotionUtils.getPotion(input) == Potions.AWKWARD;
   }

   public boolean isIngredient(ItemStack ingredient) {
      return ingredient.getItem() == FlavourfullModItems.GOLDEN_CORN;
   }

   public ItemStack getOutput(ItemStack input, ItemStack ingredient) {
      return this.isInput(input) && this.isIngredient(ingredient)
         ? PotionUtils.setPotion(new ItemStack(input.getItem()), FlavourfullModPotions.PHOTOSYNTHESIS_POTION)
         : ItemStack.EMPTY;
   }
}
