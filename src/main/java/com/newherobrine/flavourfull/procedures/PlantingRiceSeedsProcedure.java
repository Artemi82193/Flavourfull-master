package com.newherobrine.flavourfull.procedures;

import javax.annotation.Nullable;
import com.newherobrine.flavourfull.init.FlavourfullModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.registries.ForgeRegistries;

@EventBusSubscriber
public class PlantingRiceSeedsProcedure {
   @SubscribeEvent
   public static void onRightClickBlock(RightClickBlock event) {
      Player entity = event.getPlayer();
      if (event.getHand() == entity.getUsedItemHand()) {
         execute(event, event.getWorld(), (double)event.getPos().getX(), (double)event.getPos().getY(), (double)event.getPos().getZ(), event.getFace(), entity);
      }
   }

   public static void execute(LevelAccessor world, double x, double y, double z, Direction direction, Entity entity) {
      execute(null, world, x, y, z, direction, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Direction direction, Entity entity) {
      if (direction != null && entity != null) {
         if (!world.isClientSide()
            && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == FlavourfullModItems.RICE) {
            if (direction == Direction.UP && world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getMaterial() == Material.SAND) {
               if (world.getBlockState(new BlockPos((int)x, (int)(y + 1.0), (int)z)).getMaterial() == Material.WATER) {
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
                        .checkGamemode(entity)
                     && entity instanceof LivingEntity _entity) {
                     ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                     _entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                     if (_entity instanceof ServerPlayer _serverPlayer) {
                        _serverPlayer.getInventory().setChanged();
                     }
                  }

                  if (entity instanceof LivingEntity _entityx) {
                     _entityx.swing(InteractionHand.MAIN_HAND, true);
                  }

                  if (world instanceof ServerLevel _serverworld) {
                     StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "rice_stage1"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworld,
                           new BlockPos((int)x, (int)(y + 1.0), (int)z),
                           new BlockPos((int)x, (int)(y + 1.0), (int)z),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworld.random,
                           3
                        );
                     }
                  }

                  if (world instanceof Level _level) {
                     if (!_level.isClientSide()) {
                        _level.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _level.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }
               }
            } else if (direction == Direction.DOWN && world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getMaterial() == Material.SAND) {
               if (world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)z)).getMaterial() == Material.WATER) {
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
                        .checkGamemode(entity)
                     && entity instanceof LivingEntity _entityx) {
                     ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                     _entityx.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                     if (_entityx instanceof ServerPlayer _serverPlayer) {
                        _serverPlayer.getInventory().setChanged();
                     }
                  }

                  if (world instanceof ServerLevel _serverworldx) {
                     StructureTemplate template = _serverworldx.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "rice_stage1"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworldx,
                           new BlockPos((int)x, (int)(y - 1.0), (int)z),
                           new BlockPos((int)x, (int)(y - 1.0), (int)z),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworldx.random,
                           3
                        );
                     }
                  }

                  if (world instanceof Level _levelx) {
                     if (!_levelx.isClientSide()) {
                        _levelx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }

                  if (entity instanceof LivingEntity _entityxx) {
                     _entityxx.swing(InteractionHand.MAIN_HAND, true);
                  }
               }
            } else if (direction == Direction.NORTH && world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)(z - 1.0))).getMaterial() == Material.SAND
               )
             {
               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)(z - 1.0))).getMaterial() == Material.WATER) {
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
                        .checkGamemode(entity)
                     && entity instanceof LivingEntity _entityxx) {
                     ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                     _entityxx.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                     if (_entityxx instanceof ServerPlayer _serverPlayer) {
                        _serverPlayer.getInventory().setChanged();
                     }
                  }

                  if (world instanceof ServerLevel _serverworldxx) {
                     StructureTemplate template = _serverworldxx.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "rice_stage1"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworldxx,
                           new BlockPos((int)x, (int)y, (int)(z - 1.0)),
                           new BlockPos((int)x, (int)y, (int)(z - 1.0)),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworldxx.random,
                           3
                        );
                     }
                  }

                  if (world instanceof Level _levelxx) {
                     if (!_levelxx.isClientSide()) {
                        _levelxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }

                  if (entity instanceof LivingEntity _entityxxx) {
                     _entityxxx.swing(InteractionHand.MAIN_HAND, true);
                  }
               }
            } else if (direction == Direction.EAST && world.getBlockState(new BlockPos((int)(x + 1.0), (int)(y - 1.0), (int)z)).getMaterial() == Material.SAND) {
               if (world.getBlockState(new BlockPos((int)(x + 1.0), (int)y, (int)z)).getMaterial() == Material.WATER) {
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
                        .checkGamemode(entity)
                     && entity instanceof LivingEntity _entityxxx) {
                     ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                     _entityxxx.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                     if (_entityxxx instanceof ServerPlayer _serverPlayer) {
                        _serverPlayer.getInventory().setChanged();
                     }
                  }

                  if (world instanceof ServerLevel _serverworldxxx) {
                     StructureTemplate template = _serverworldxxx.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "rice_stage1"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworldxxx,
                           new BlockPos((int)(x + 1.0), (int)y, (int)z),
                           new BlockPos((int)(x + 1.0), (int)y, (int)z),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworldxxx.random,
                           3
                        );
                     }
                  }

                  if (world instanceof Level _levelxxx) {
                     if (!_levelxxx.isClientSide()) {
                        _levelxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }

                  if (entity instanceof LivingEntity _entityxxxx) {
                     _entityxxxx.swing(InteractionHand.MAIN_HAND, true);
                  }
               }
            } else if (direction == Direction.SOUTH && world.getBlockState(new BlockPos((int)x, (int)(y - 1.0), (int)(z + 1.0))).getMaterial() == Material.SAND
               )
             {
               if (world.getBlockState(new BlockPos((int)x, (int)y, (int)(z + 1.0))).getMaterial() == Material.WATER) {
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
                        .checkGamemode(entity)
                     && entity instanceof LivingEntity _entityxxxx) {
                     ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                     _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                     _entityxxxx.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                     if (_entityxxxx instanceof ServerPlayer _serverPlayer) {
                        _serverPlayer.getInventory().setChanged();
                     }
                  }

                  if (world instanceof ServerLevel _serverworldxxxx) {
                     StructureTemplate template = _serverworldxxxx.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "rice_stage1"));
                     if (template != null) {
                        template.placeInWorld(
                           _serverworldxxxx,
                           new BlockPos((int)x, (int)y, (int)(z + 1.0)),
                           new BlockPos((int)x, (int)y, (int)(z + 1.0)),
                           new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                           _serverworldxxxx.random,
                           3
                        );
                     }
                  }

                  if (world instanceof Level _levelxxxx) {
                     if (!_levelxxxx.isClientSide()) {
                        _levelxxxx.playSound(
                           null,
                           new BlockPos((int)x, (int)y, (int)z),
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F
                        );
                     } else {
                        _levelxxxx.playLocalSound(
                           x,
                           y,
                           z,
                           (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                           SoundSource.BLOCKS,
                           1.0F,
                           1.0F,
                           false
                        );
                     }
                  }

                  if (entity instanceof LivingEntity _entityxxxxx) {
                     _entityxxxxx.swing(InteractionHand.MAIN_HAND, true);
                  }
               }
            } else if (direction == Direction.WEST
               && world.getBlockState(new BlockPos((int)(x - 1.0), (int)(y - 1.0), (int)z)).getMaterial() == Material.SAND
               && world.getBlockState(new BlockPos((int)(x - 1.0), (int)y, (int)z)).getMaterial() == Material.WATER) {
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
                     .checkGamemode(entity)
                  && entity instanceof LivingEntity _entityxxxxx) {
                  ItemStack _setstack = entity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY;
                  _setstack.setCount((entity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getCount() - 1);
                  _entityxxxxx.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
                  if (_entityxxxxx instanceof ServerPlayer _serverPlayer) {
                     _serverPlayer.getInventory().setChanged();
                  }
               }

               if (world instanceof ServerLevel _serverworldxxxxx) {
                  StructureTemplate template = _serverworldxxxxx.getStructureManager().getOrCreate(new ResourceLocation("flavourfull", "rice_stage1"));
                  if (template != null) {
                     template.placeInWorld(
                        _serverworldxxxxx,
                        new BlockPos((int)(x - 1.0), (int)y, (int)z),
                        new BlockPos((int)(x - 1.0), (int)y, (int)z),
                        new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
                        _serverworldxxxxx.random,
                        3
                     );
                  }
               }

               if (world instanceof Level _levelxxxxx) {
                  if (!_levelxxxxx.isClientSide()) {
                     _levelxxxxx.playSound(
                        null,
                        new BlockPos((int)x, (int)y, (int)z),
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                        SoundSource.BLOCKS,
                        1.0F,
                        1.0F
                     );
                  } else {
                     _levelxxxxx.playLocalSound(
                        x,
                        y,
                        z,
                        (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.azalea_leaves.place")),
                        SoundSource.BLOCKS,
                        1.0F,
                        1.0F,
                        false
                     );
                  }
               }

               if (entity instanceof LivingEntity _entityxxxxxx) {
                  _entityxxxxxx.swing(InteractionHand.MAIN_HAND, true);
               }
            }
         }
      }
   }
}
