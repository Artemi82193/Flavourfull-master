package com.newherobrine.flavourfull.procedures;

import java.util.Iterator;
import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import com.newherobrine.flavourfull.init.FlavourfullModItems;
import com.newherobrine.flavourfull.init.FlavourfullModMobEffects;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.PlayerTickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class IsThatWolfendomCompleteProcedure {
   @SubscribeEvent
   public static void onPlayerTick(PlayerTickEvent event) {
      if (event.phase == Phase.END) {
         Entity entity = event.player;
         execute(event, entity.level, entity.getX(), entity.getY(), entity.getZ(), entity);
      }
   }

   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      execute(null, world, x, y, z, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if ((
               !(entity instanceof ServerPlayer _plr)
                  || !(_plr.level instanceof ServerLevel)
                  || !_plr.getAdvancements()
                     .getOrStartProgress(_plr.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:is_that_wolfendom")))
                     .isDone()
            )
            && (
               new ResourceLocation("flavourfull:wolffir_forest").equals(world.getBiome(new BlockPos((int)x, (int)y, (int)z)).getRegistryName())
                  || new ResourceLocation("flavourfull:wolffir_forest_peaks").equals(world.getBiome(new BlockPos((int)x, (int)y, (int)z)).getRegistryName())
            )
            && entity instanceof ServerPlayer _player) {
            Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:is_that_wolfendom"));
            AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _player.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrx)
                  || !(_plrx.level instanceof ServerLevel)
                  || !_plrx.getAdvancements()
                     .getOrStartProgress(_plrx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:flavourfull_adv")))
                     .isDone()
            )
            && entity instanceof ServerPlayer _playerx) {
            Advancement _adv = _playerx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:flavourfull_adv"));
            AdvancementProgress _ap = _playerx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxx)
                  || !(_plrxx.level instanceof ServerLevel)
                  || !_plrxx.getAdvancements()
                     .getOrStartProgress(_plrxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:mushroom_flashback")))
                     .isDone()
            )
            && (
               entity instanceof Player _playerHasItemxx && _playerHasItemxx.getInventory().contains(new ItemStack(FlavourfullModBlocks.FANGSHROOM))
                  || entity instanceof Player _playerHasItemx
                     && _playerHasItemx.getInventory().contains(new ItemStack(FlavourfullModBlocks.WOLF_MYCELIUM_NIGHT))
                  || entity instanceof Player _playerHasItem && _playerHasItem.getInventory().contains(new ItemStack(FlavourfullModBlocks.WOLF_MYCELIUM_DAY))
            )
            && entity instanceof ServerPlayer _playerxx) {
            Advancement _adv = _playerxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:mushroom_flashback"));
            AdvancementProgress _ap = _playerxx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerxx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxxx)
                  || !(_plrxxx.level instanceof ServerLevel)
                  || !_plrxxx.getAdvancements()
                     .getOrStartProgress(_plrxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:cinnamon_spoon_challenge")))
                     .isDone()
            )
            && entity instanceof Player _playerHasItemxxx
            && _playerHasItemxxx.getInventory().contains(new ItemStack(FlavourfullModItems.CINNAMON))
            && entity instanceof ServerPlayer _playerxxx) {
            Advancement _adv = _playerxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:cinnamon_spoon_challenge"));
            AdvancementProgress _ap = _playerxxx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerxxx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxxxx)
                  || !(_plrxxxx.level instanceof ServerLevel)
                  || !_plrxxxx.getAdvancements()
                     .getOrStartProgress(_plrxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:morty_look")))
                     .isDone()
            )
            && entity instanceof Player _playerHasItemxxxx
            && _playerHasItemxxxx.getInventory().contains(new ItemStack(FlavourfullModItems.PICKLE))
            && entity instanceof ServerPlayer _playerxxxx) {
            Advancement _adv = _playerxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:morty_look"));
            AdvancementProgress _ap = _playerxxxx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerxxxx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxxxxx)
                  || !(_plrxxxxx.level instanceof ServerLevel)
                  || !_plrxxxxx.getAdvancements()
                     .getOrStartProgress(_plrxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:kinda_corny")))
                     .isDone()
            )
            && entity instanceof Player _playerHasItemxxxxx
            && _playerHasItemxxxxx.getInventory().contains(new ItemStack(FlavourfullModItems.CORN))
            && entity instanceof ServerPlayer _playerxxxxx) {
            Advancement _adv = _playerxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:kinda_corny"));
            AdvancementProgress _ap = _playerxxxxx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerxxxxx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxxxxxx)
                  || !(_plrxxxxxx.level instanceof ServerLevel)
                  || !_plrxxxxxx.getAdvancements()
                     .getOrStartProgress(_plrxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:like_butterflies")))
                     .isDone()
            )
            && entity instanceof LivingEntity _livEnt
            && _livEnt.hasEffect(FlavourfullModMobEffects.PHOTOSYNTHESIS)
            && entity instanceof ServerPlayer _playerxxxxxx) {
            Advancement _adv = _playerxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:like_butterflies"));
            AdvancementProgress _ap = _playerxxxxxx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerxxxxxx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxxxxxxx)
                  || !(_plrxxxxxxx.level instanceof ServerLevel)
                  || !_plrxxxxxxx.getAdvancements()
                     .getOrStartProgress(_plrxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:souls_to_save")))
                     .isDone()
            )
            && (
               entity instanceof Player _playerHasItemxxxxxxx
                     && _playerHasItemxxxxxxx.getInventory().contains(new ItemStack(FlavourfullModItems.SINFULL_BURDOCK))
                  || entity instanceof Player _playerHasItemxxxxxx
                     && _playerHasItemxxxxxx.getInventory().contains(new ItemStack(FlavourfullModBlocks.PECCATUM_CARDUUS))
            )
            && entity instanceof ServerPlayer _playerxxxxxxx) {
            Advancement _adv = _playerxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:souls_to_save"));
            AdvancementProgress _ap = _playerxxxxxxx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerxxxxxxx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxxxxxxxx)
                  || !(_plrxxxxxxxx.level instanceof ServerLevel)
                  || !_plrxxxxxxxx.getAdvancements()
                     .getOrStartProgress(_plrxxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:gordon_ramsay")))
                     .isDone()
            )
            && entity instanceof Player _playerHasItemxxxxxxxx
            && _playerHasItemxxxxxxxx.getInventory().contains(new ItemStack(FlavourfullModBlocks.STOVE))
            && entity instanceof ServerPlayer _playerxxxxxxxx) {
            Advancement _adv = _playerxxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:gordon_ramsay"));
            AdvancementProgress _ap = _playerxxxxxxxx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerxxxxxxxx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxxxxxxxxx)
                  || !(_plrxxxxxxxxx.level instanceof ServerLevel)
                  || !_plrxxxxxxxxx.getAdvancements()
                     .getOrStartProgress(_plrxxxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:fry")))
                     .isDone()
            )
            && entity instanceof Player _playerHasItemxxxxxxxxx
            && _playerHasItemxxxxxxxxx.getInventory().contains(new ItemStack(FlavourfullModItems.IRON_PAN))
            && entity instanceof ServerPlayer _playerxxxxxxxxx) {
            Advancement _adv = _playerxxxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:fry"));
            AdvancementProgress _ap = _playerxxxxxxxxx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerxxxxxxxxx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxxxxxxxxxx)
                  || !(_plrxxxxxxxxxx.level instanceof ServerLevel)
                  || !_plrxxxxxxxxxx.getAdvancements()
                     .getOrStartProgress(_plrxxxxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:boil")))
                     .isDone()
            )
            && entity instanceof Player _playerHasItemxxxxxxxxxx
            && _playerHasItemxxxxxxxxxx.getInventory().contains(new ItemStack(FlavourfullModItems.IRON_POT))
            && entity instanceof ServerPlayer _playerxxxxxxxxxx) {
            Advancement _adv = _playerxxxxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:boil"));
            AdvancementProgress _ap = _playerxxxxxxxxxx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerxxxxxxxxxx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxxxxxxxxxxx)
                  || !(_plrxxxxxxxxxxx.level instanceof ServerLevel)
                  || !_plrxxxxxxxxxxx.getAdvancements()
                     .getOrStartProgress(_plrxxxxxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:winter_is_coming")))
                     .isDone()
            )
            && entity instanceof LivingEntity _livEntx
            && _livEntx.hasEffect(FlavourfullModMobEffects.ETERNAL_COLD)
            && entity instanceof ServerPlayer _playerxxxxxxxxxxx) {
            Advancement _adv = _playerxxxxxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:winter_is_coming"));
            AdvancementProgress _ap = _playerxxxxxxxxxxx.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
               Iterator _iterator = _ap.getRemainingCriteria().iterator();

               while (_iterator.hasNext()) {
                  _playerxxxxxxxxxxx.getAdvancements().award(_adv, (String)_iterator.next());
               }
            }
         }

         if ((
               !(entity instanceof ServerPlayer _plrxxxxxxxxxxxx)
                  || !(_plrxxxxxxxxxxxx.level instanceof ServerLevel)
                  || !_plrxxxxxxxxxxxx.getAdvancements()
                     .getOrStartProgress(_plrxxxxxxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:chill_vibes")))
                     .isDone()
            )
            && entity instanceof LivingEntity _livEntxx
            && _livEntxx.hasEffect(FlavourfullModMobEffects.ETERNAL_COLD)) {
            int var10000;
            label174: {
               if (entity instanceof LivingEntity _livEntxxx && _livEntxxx.hasEffect(FlavourfullModMobEffects.ETERNAL_COLD)) {
                  var10000 = _livEntxxx.getEffect(FlavourfullModMobEffects.ETERNAL_COLD).getAmplifier();
                  break label174;
               }

               var10000 = 0;
            }

            if (var10000 >= 2 && entity instanceof ServerPlayer _playerxxxxxxxxxxxx) {
               Advancement _adv = _playerxxxxxxxxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:chill_vibes"));
               AdvancementProgress _ap = _playerxxxxxxxxxxxx.getAdvancements().getOrStartProgress(_adv);
               if (!_ap.isDone()) {
                  Iterator _iterator = _ap.getRemainingCriteria().iterator();

                  while (_iterator.hasNext()) {
                     _playerxxxxxxxxxxxx.getAdvancements().award(_adv, (String)_iterator.next());
                  }
               }
            }
         }
      }
   }
}
