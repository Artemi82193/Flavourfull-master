package com.newherobrine.flavourfull.procedures;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import java.util.Random;
import java.util.Map.Entry;
import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModBlocks;
import com.newherobrine.flavourfull.init.FlavourfullModItems;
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
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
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
public class StrippingCinnamonProcedure {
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
         if (!world.isClientSide()) {
            if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() instanceof AxeItem) {
               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.ROWAN_WOOD) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_ROWAN_WOOD.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator _iterator = _bso.getValues().entrySet().iterator();

                  while (_iterator.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)_iterator.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var30) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _level) {
                     if (!_level.isClientSide()) {
                        _level.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _level.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.ROWAN_LOG) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_ROWAN_LOG.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var137 = _bso.getValues().entrySet().iterator();

                  while (var137.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var137.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var29) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelx) {
                     if (!_levelx.isClientSide()) {
                        _levelx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.SCRATCHED_WOLFFIR_LOG) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_WOLFFIR_LOG.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var138 = _bso.getValues().entrySet().iterator();

                  while (var138.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var138.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var28) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxx) {
                     if (!_levelxx.isClientSide()) {
                        _levelxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.WOLFFIR_WOOD) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_WOLFFIR_WOOD.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var139 = _bso.getValues().entrySet().iterator();

                  while (var139.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var139.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var27) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxxx) {
                     if (!_levelxxx.isClientSide()) {
                        _levelxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.WOLFFIR_LOG) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_WOLFFIR_LOG.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var140 = _bso.getValues().entrySet().iterator();

                  while (var140.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var140.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var26) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxxxx) {
                     if (!_levelxxxx.isClientSide()) {
                        _levelxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CINNAMON_LOG) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_CINNAMON_LOG.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var141 = _bso.getValues().entrySet().iterator();

                  while (var141.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var141.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var25) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxxxxx) {
                     if (!_levelxxxxx.isClientSide()) {
                        _levelxxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CINNAMON_WOOD) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_CINNAMON_WOOD.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var142 = _bso.getValues().entrySet().iterator();

                  while (var142.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var142.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var24) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxxxxxx) {
                     if (!_levelxxxxxx.isClientSide()) {
                        _levelxxxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("flavourfull:stove_cooking")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("flavourfull:stove_cooking")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.BARKLESS_CINNAMON_LOG) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_CINNAMON_LOG.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var143 = _bso.getValues().entrySet().iterator();

                  while (var143.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var143.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var23) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxxxxxxx) {
                     if (!_levelxxxxxxx.isClientSide()) {
                        _levelxxxxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.BARKLESS_CINNAMON_WOOD) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_CINNAMON_WOOD.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var144 = _bso.getValues().entrySet().iterator();

                  while (var144.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var144.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var22) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxxxxxxxx) {
                     if (!_levelxxxxxxxx.isClientSide()) {
                        _levelxxxxxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxxxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.NEUTRAL,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }
            }

            if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == FlavourfullModItems.IRON_KNIFE) {
               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.WOLFFIR_LOG) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.SCRATCHED_WOLFFIR_LOG.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var145 = _bso.getValues().entrySet().iterator();

                  while (var145.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var145.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var21) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxxxxxxxxx) {
                     if (!_levelxxxxxxxxx.isClientSide()) {
                        _levelxxxxxxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxxxxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.BARKLESS_CINNAMON_WOOD) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_CINNAMON_WOOD.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var146 = _bso.getValues().entrySet().iterator();

                  while (var146.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var146.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var20) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxxxxxxxxxx && !_levelxxxxxxxxxx.isClientSide()) {
                     ItemEntity entityToSpawn = new ItemEntity(_levelxxxxxxxxxx, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.CINNAMON_BARK));
                     entityToSpawn.setPickUpDelay(10);
                     _levelxxxxxxxxxx.addFreshEntity(entityToSpawn);
                  }

                  if (world instanceof Level _levelxxxxxxxxxx) {
                     if (!_levelxxxxxxxxxx.isClientSide()) {
                        _levelxxxxxxxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxxxxxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.BARKLESS_CINNAMON_LOG) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.STRIPPED_CINNAMON_LOG.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var147 = _bso.getValues().entrySet().iterator();

                  while (var147.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var147.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var19) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxxxxxxxxxxx && !_levelxxxxxxxxxxx.isClientSide()) {
                     ItemEntity entityToSpawn = new ItemEntity(_levelxxxxxxxxxxx, x + 0.5, y + 0.5, z + 0.5, new ItemStack(FlavourfullModItems.CINNAMON_BARK));
                     entityToSpawn.setPickUpDelay(10);
                     _levelxxxxxxxxxxx.addFreshEntity(entityToSpawn);
                  }

                  if (world instanceof Level _levelxxxxxxxxxxx) {
                     if (!_levelxxxxxxxxxxx.isClientSide()) {
                        _levelxxxxxxxxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("flavourfull:stove_cooking")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxxxxxxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("flavourfull:stove_cooking")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CINNAMON_LOG) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  if (world instanceof Level _levelxxxxxxxxxxxx) {
                     if (!_levelxxxxxxxxxxxx.isClientSide()) {
                        _levelxxxxxxxxxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxxxxxxxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.BARKLESS_CINNAMON_LOG.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var148 = _bso.getValues().entrySet().iterator();

                  while (var148.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var148.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var18) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (entity instanceof ServerPlayer _player) {
                     Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:striped_tree"));
                     AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                     if (!_ap.isDone()) {
                        Iterator _iterator = _ap.getRemainingCriteria().iterator();

                        while (_iterator.hasNext()) {
                           _player.getAdvancements().award(_adv, (String)_iterator.next());
                        }
                     }
                  }
               }

               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getBlock() == FlavourfullModBlocks.CINNAMON_WOOD) {
                  if (!(new Object() {
                        public boolean checkGamemode(Entity _ent) {
                           if (_ent instanceof ServerPlayer _serverPlayer) {
                              return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                           } else {
                              return _ent.level.isClientSide() && _ent instanceof Player _player
                                 ? Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null
                                    && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode()
                                       == GameType.CREATIVE
                                 : false;
                           }
                        }
                     })
                     .checkGamemode(entity)) {
                     ItemStack _ist = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     if (_ist.hurt(1, new Random(), null)) {
                        _ist.shrink(1);
                        _ist.setDamageValue(0);
                     }
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.swing(InteractionHand.MAIN_HAND, true);
                  }

                  BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                  BlockState _bs = FlavourfullModBlocks.BARKLESS_CINNAMON_WOOD.defaultBlockState();
                  BlockState _bso = world.getBlockState(_bp);
                  UnmodifiableIterator var150 = _bso.getValues().entrySet().iterator();

                  while (var150.hasNext()) {
                     Entry<Property<?>, Comparable<?>> entry = (Entry<Property<?>, Comparable<?>>)var150.next();
                     Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
                     if (_property != null && _bs.getValue(_property) != null) {
                        try {
                           _bs = (BlockState)_bs.setValue((Property)_property, (Comparable)entry.getValue());
                        } catch (Exception var17) {
                        }
                     }
                  }

                  world.setBlock(_bp, _bs, 3);
                  if (world instanceof Level _levelxxxxxxxxxxxxx) {
                     if (!_levelxxxxxxxxxxxxx.isClientSide()) {
                        _levelxxxxxxxxxxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxxxxxxxxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.axe.strip")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }

                  if (entity instanceof ServerPlayer _playerx) {
                     Advancement _adv = _playerx.server.getAdvancements().getAdvancement(new ResourceLocation("flavourfull:striped_tree"));
                     AdvancementProgress _ap = _playerx.getAdvancements().getOrStartProgress(_adv);
                     if (!_ap.isDone()) {
                        Iterator _iterator = _ap.getRemainingCriteria().iterator();

                        while (_iterator.hasNext()) {
                           _playerx.getAdvancements().award(_adv, (String)_iterator.next());
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
