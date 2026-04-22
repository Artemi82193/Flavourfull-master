package com.newherobrine.flavourfull.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import java.util.Map.Entry;
import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

@EventBusSubscriber
public class SugaringCaramelProcedure {
   @SubscribeEvent
   public static void onRightClickBlock(RightClickBlock event) {
      Player entity = event.getPlayer();
      if (event.getHand() == entity.getUsedItemHand()) {
         execute(event, event.getWorld(), (double)event.getPos().getX(), (double)event.getPos().getY(), (double)event.getPos().getZ(), entity);
      }
   }

   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      execute(null, world, x, y, z, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (!world.isClientSide() && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.SUGAR) {
            if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CARAMEL_BLOCK) {
               if (entity instanceof LivingEntity _entity) {
                  _entity.swing(InteractionHand.MAIN_HAND, true);
               }

               if (world instanceof Level _level) {
                  if (!_level.isClientSide()) {
                     _level.playSound(
                        null,
                        new BlockPos((int)x, (int)y, (int)z),
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                     );
                  } else {
                     _level.playLocalSound(
                        x,
                        y,
                        z,
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F,
                        false
                     );
                  }
               }

               if (!(new Object() {
                     public boolean checkGamemode(Entity _ent) {
                        if (_ent instanceof ServerPlayer _serverPlayer) {
                           return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                        } else {
                           return _ent.level.isClientSide() && _ent instanceof Player _player
                              ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                 && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE
                              : false;
                        }
                     }
                  })
                  .checkGamemode(entity)) {
                  (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
               }

               BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
               BlockState _bs = FlavourfullModBlocks.CRYSTALLIZED_CARAMEL_BLOCK.defaultBlockState();
               BlockState _bso = world.getBlockState(_bp);
               UnmodifiableIterator _iterator = _bso.getValues().entrySet().iterator();

               while (_iterator.hasNext()) {
                  Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)_iterator.next();
                  Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                  if (_property != null && _bs.getValue(_property) != null) {
                     try {
                        _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                     } catch (Exception var22) {
                     }
                  }
               }

               world.setBlock(_bp, _bs, 3);
               if (entity instanceof ServerPlayer _player) {
                  Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:daily_norm"));
                  AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                  if (!_ap.isDone()) {
                     Iterator _iteratorx = _ap.getRemainingCriteria().iterator();

                     while (_iteratorx.hasNext()) {
                        _player.getAdvancements().award(_adv, (String)_iteratorx.next());
                     }
                  }
               }
            }

            if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CARAMEL_BRICKS) {
               if (entity instanceof LivingEntity _entity) {
                  _entity.swing(InteractionHand.MAIN_HAND, true);
               }

               if (!(new Object() {
                     public boolean checkGamemode(Entity _ent) {
                        if (_ent instanceof ServerPlayer _serverPlayer) {
                           return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                        } else {
                           return _ent.level.isClientSide() && _ent instanceof Player _player
                              ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                 && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE
                              : false;
                        }
                     }
                  })
                  .checkGamemode(entity)) {
                  (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
               }

               if (world instanceof Level _levelx) {
                  if (!_levelx.isClientSide()) {
                     _levelx.playSound(
                        null,
                        new BlockPos((int)x, (int)y, (int)z),
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                     );
                  } else {
                     _levelx.playLocalSound(
                        x,
                        y,
                        z,
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F,
                        false
                     );
                  }
               }

               BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
               BlockState _bs = FlavourfullModBlocks.CRYSTALLIZED_CARAMEL_BRICKS.defaultBlockState();
               BlockState _bso = world.getBlockState(_bp);
               UnmodifiableIterator var75 = _bso.getValues().entrySet().iterator();

               while (var75.hasNext()) {
                  Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var75.next();
                  Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                  if (_property != null && _bs.getValue(_property) != null) {
                     try {
                        _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                     } catch (Exception var21) {
                     }
                  }
               }

               world.setBlock(_bp, _bs, 3);
               if (entity instanceof ServerPlayer _playerx) {
                  Advancement _adv = _playerx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:daily_norm"));
                  AdvancementProgress _ap = _playerx.getAdvancements().getOrStartProgress(_adv);
                  if (!_ap.isDone()) {
                     Iterator _iterator = _ap.getRemainingCriteria().iterator();

                     while (_iterator.hasNext()) {
                        _playerx.getAdvancements().award(_adv, (String)_iterator.next());
                     }
                  }
               }
            }

            if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CARAMEL_BLOCK_SLAB) {
               if (entity instanceof LivingEntity _entity) {
                  _entity.swing(InteractionHand.MAIN_HAND, true);
               }

               if (!(new Object() {
                     public boolean checkGamemode(Entity _ent) {
                        if (_ent instanceof ServerPlayer _serverPlayer) {
                           return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                        } else {
                           return _ent.level.isClientSide() && _ent instanceof Player _player
                              ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                 && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE
                              : false;
                        }
                     }
                  })
                  .checkGamemode(entity)) {
                  (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
               }

               if (world instanceof Level _levelxx) {
                  if (!_levelxx.isClientSide()) {
                     _levelxx.playSound(
                        null,
                        new BlockPos((int)x, (int)y, (int)z),
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                     );
                  } else {
                     _levelxx.playLocalSound(
                        x,
                        y,
                        z,
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F,
                        false
                     );
                  }
               }

               BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
               BlockState _bs = FlavourfullModBlocks.CRYSTALLIZED_CARAMEL_BLOCK_SLAB.defaultBlockState();
               BlockState _bso = world.getBlockState(_bp);
               UnmodifiableIterator var77 = _bso.getValues().entrySet().iterator();

               while (var77.hasNext()) {
                  Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var77.next();
                  Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                  if (_property != null && _bs.getValue(_property) != null) {
                     try {
                        _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                     } catch (Exception var20) {
                     }
                  }
               }

               world.setBlock(_bp, _bs, 3);
               if (entity instanceof ServerPlayer _playerxx) {
                  Advancement _adv = _playerxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:daily_norm"));
                  AdvancementProgress _ap = _playerxx.getAdvancements().getOrStartProgress(_adv);
                  if (!_ap.isDone()) {
                     Iterator _iterator = _ap.getRemainingCriteria().iterator();

                     while (_iterator.hasNext()) {
                        _playerxx.getAdvancements().award(_adv, (String)_iterator.next());
                     }
                  }
               }
            }

            if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CARAMEL_STAIRS) {
               if (entity instanceof LivingEntity _entity) {
                  _entity.swing(InteractionHand.MAIN_HAND, true);
               }

               if (world instanceof Level _levelxxx) {
                  if (!_levelxxx.isClientSide()) {
                     _levelxxx.playSound(
                        null,
                        new BlockPos((int)x, (int)y, (int)z),
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                     );
                  } else {
                     _levelxxx.playLocalSound(
                        x,
                        y,
                        z,
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F,
                        false
                     );
                  }
               }

               if (!(new Object() {
                     public boolean checkGamemode(Entity _ent) {
                        if (_ent instanceof ServerPlayer _serverPlayer) {
                           return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                        } else {
                           return _ent.level.isClientSide() && _ent instanceof Player _player
                              ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                 && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE
                              : false;
                        }
                     }
                  })
                  .checkGamemode(entity)) {
                  (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
               }

               BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
               BlockState _bs = FlavourfullModBlocks.CRYSTALLIZED_CARAMEL_BLOCK_STAIRS.defaultBlockState();
               BlockState _bso = world.getBlockState(_bp);
               UnmodifiableIterator var79 = _bso.getValues().entrySet().iterator();

               while (var79.hasNext()) {
                  Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var79.next();
                  Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                  if (_property != null && _bs.getValue(_property) != null) {
                     try {
                        _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                     } catch (Exception var19) {
                     }
                  }
               }

               world.setBlock(_bp, _bs, 3);
               if (entity instanceof ServerPlayer _playerxxx) {
                  Advancement _adv = _playerxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:daily_norm"));
                  AdvancementProgress _ap = _playerxxx.getAdvancements().getOrStartProgress(_adv);
                  if (!_ap.isDone()) {
                     Iterator _iterator = _ap.getRemainingCriteria().iterator();

                     while (_iterator.hasNext()) {
                        _playerxxx.getAdvancements().award(_adv, (String)_iterator.next());
                     }
                  }
               }
            }

            if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CARAMEL_BRICKS_SLAB) {
               if (entity instanceof LivingEntity _entity) {
                  _entity.swing(InteractionHand.MAIN_HAND, true);
               }

               if (world instanceof Level _levelxxxx) {
                  if (!_levelxxxx.isClientSide()) {
                     _levelxxxx.playSound(
                        null,
                        new BlockPos((int)x, (int)y, (int)z),
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                     );
                  } else {
                     _levelxxxx.playLocalSound(
                        x,
                        y,
                        z,
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F,
                        false
                     );
                  }
               }

               if (!(new Object() {
                     public boolean checkGamemode(Entity _ent) {
                        if (_ent instanceof ServerPlayer _serverPlayer) {
                           return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                        } else {
                           return _ent.level.isClientSide() && _ent instanceof Player _player
                              ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                 && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE
                              : false;
                        }
                     }
                  })
                  .checkGamemode(entity)) {
                  (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
               }

               BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
               BlockState _bs = FlavourfullModBlocks.CRYSTALLIZED_CARAMEL_BRICKS_SLAB.defaultBlockState();
               BlockState _bso = world.getBlockState(_bp);
               UnmodifiableIterator var81 = _bso.getValues().entrySet().iterator();

               while (var81.hasNext()) {
                  Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var81.next();
                  Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                  if (_property != null && _bs.getValue(_property) != null) {
                     try {
                        _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                     } catch (Exception var18) {
                     }
                  }
               }

               world.setBlock(_bp, _bs, 3);
               if (entity instanceof ServerPlayer _playerxxxx) {
                  Advancement _adv = _playerxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:daily_norm"));
                  AdvancementProgress _ap = _playerxxxx.getAdvancements().getOrStartProgress(_adv);
                  if (!_ap.isDone()) {
                     Iterator _iterator = _ap.getRemainingCriteria().iterator();

                     while (_iterator.hasNext()) {
                        _playerxxxx.getAdvancements().award(_adv, (String)_iterator.next());
                     }
                  }
               }
            }

            if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CARAMEL_BRICKS_STAIRS) {
               if (!(new Object() {
                     public boolean checkGamemode(Entity _ent) {
                        if (_ent instanceof ServerPlayer _serverPlayer) {
                           return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                        } else {
                           return _ent.level.isClientSide() && _ent instanceof Player _player
                              ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                 && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE
                              : false;
                        }
                     }
                  })
                  .checkGamemode(entity)) {
                  (entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).shrink(1);
               }

               if (entity instanceof LivingEntity _entity) {
                  _entity.swing(InteractionHand.MAIN_HAND, true);
               }

               if (world instanceof Level _levelxxxxx) {
                  if (!_levelxxxxx.isClientSide()) {
                     _levelxxxxx.playSound(
                        null,
                        new BlockPos((int)x, (int)y, (int)z),
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                     );
                  } else {
                     _levelxxxxx.playLocalSound(
                        x,
                        y,
                        z,
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.sand.place")),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F,
                        false
                     );
                  }
               }

               BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
               BlockState _bs = FlavourfullModBlocks.CRYSTALLIZED_CARAMEL_BRICKS_STAIRS.defaultBlockState();
               BlockState _bso = world.getBlockState(_bp);
               UnmodifiableIterator var83 = _bso.getValues().entrySet().iterator();

               while (var83.hasNext()) {
                  Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var83.next();
                  Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                  if (_property != null && _bs.getValue(_property) != null) {
                     try {
                        _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                     } catch (Exception var17) {
                     }
                  }
               }

               world.setBlock(_bp, _bs, 3);
               if (entity instanceof ServerPlayer _playerxxxxx) {
                  Advancement _adv = _playerxxxxx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:daily_norm"));
                  AdvancementProgress _ap = _playerxxxxx.getAdvancements().getOrStartProgress(_adv);
                  if (!_ap.isDone()) {
                     Iterator _iterator = _ap.getRemainingCriteria().iterator();

                     while (_iterator.hasNext()) {
                        _playerxxxxx.getAdvancements().award(_adv, (String)_iterator.next());
                     }
                  }
               }
            }
         }
      }
   }
}
