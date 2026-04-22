package com.newherobrine.flavourfull.procedures;

import java.util.concurrent.atomic.AtomicReference;
import com.newherobrine.flavourfull.init.FlavourfullModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.registries.ForgeRegistries;

public class StoveCakeCraftProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      double slotcheck = 0.0;
      double remember1 = 0.0;
      double remember2 = 0.0;
      double remember3 = 0.0;
      double remember4 = 0.0;
      double remember5 = 0.0;
      double remember6 = 0.0;
      double rememberOir = 0.0;
      slotcheck = 0.0;

      label198:
      for (int index0 = 0; index0 < 6; index0++) {
         if ((new Object() {
                  public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                     AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                     BlockEntity _ent = world.getBlockEntity(pos);
                     if (_ent != null) {
                        _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                           .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                     }

                     return _retval.get();
                  }
               })
               .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
               .getItem()
            == Items.SWEET_BERRIES) {
            slotcheck = 0.0;

            for (int index1 = 0; index1 < 6; index1++) {
               if ((new Object() {
                        public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                           AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                           BlockEntity _ent = world.getBlockEntity(pos);
                           if (_ent != null) {
                              _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                 .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                           }

                           return _retval.get();
                        }
                     })
                     .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                     .getItem()
                  == FlavourfullModItems.BUTTER) {
                  slotcheck = 0.0;

                  for (int index2 = 0; index2 < 6; index2++) {
                     if ((new Object() {
                              public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                 AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                 BlockEntity _ent = world.getBlockEntity(pos);
                                 if (_ent != null) {
                                    _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                       .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                 }

                                 return _retval.get();
                              }
                           })
                           .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                           .getItem()
                        == Items.EGG) {
                        slotcheck = 0.0;

                        for (int index3 = 0; index3 < 6; index3++) {
                           if ((new Object() {
                                    public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                       AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                       BlockEntity _ent = world.getBlockEntity(pos);
                                       if (_ent != null) {
                                          _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                             .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                       }

                                       return _retval.get();
                                    }
                                 })
                                 .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                 .getItem()
                              == Items.SUGAR) {
                              slotcheck = 0.0;

                              for (int index4 = 0; index4 < 6; index4++) {
                                 if ((new Object() {
                                          public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                             AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                             BlockEntity _ent = world.getBlockEntity(pos);
                                             if (_ent != null) {
                                                _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                   .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                             }

                                             return _retval.get();
                                          }
                                       })
                                       .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                       .getItem()
                                    == FlavourfullModItems.MILK_BOTTLE) {
                                    remember5 = slotcheck;
                                    slotcheck = 0.0;
                                    if (ItemTags.getAllTags()
                                          .getTagOrEmpty(new ResourceLocation("flavourfull:oil"))
                                          .contains(
                                             (new Object() {
                                                   public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                      AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                      BlockEntity _ent = world.getBlockEntity(pos);
                                                      if (_ent != null) {
                                                         _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                            .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                      }

                                                      return _retval.get();
                                                   }
                                                })
                                                .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 6)
                                                .getItem()
                                          )
                                       || ItemTags.getAllTags()
                                          .getTagOrEmpty(new ResourceLocation("flavourfull:bottled_oil"))
                                          .contains(
                                             (new Object() {
                                                   public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                      AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                      BlockEntity _ent = world.getBlockEntity(pos);
                                                      if (_ent != null) {
                                                         _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                            .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                      }

                                                      return _retval.get();
                                                   }
                                                })
                                                .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 6)
                                                .getItem()
                                          )) {
                                       for (int index5 = 0; index5 < 6; index5++) {
                                          if ((
                                                (new Object() {
                                                            public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                               AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                               BlockEntity _ent = world.getBlockEntity(pos);
                                                               if (_ent != null) {
                                                                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                     .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                               }

                                                               return _retval.get();
                                                            }
                                                         })
                                                         .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 8)
                                                         .getItem()
                                                      == Blocks.AIR.asItem()
                                                   || (new Object() {
                                                            public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                               AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                               BlockEntity _ent = world.getBlockEntity(pos);
                                                               if (_ent != null) {
                                                                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                     .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                               }

                                                               return _retval.get();
                                                            }
                                                         })
                                                         .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 8)
                                                         .getItem()
                                                      == Items.CAKE
                                             )
                                             && (new Object() {
                                                      public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                         AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                         BlockEntity _ent = world.getBlockEntity(pos);
                                                         if (_ent != null) {
                                                            _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                               .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                         }

                                                         return _retval.get();
                                                      }
                                                   })
                                                   .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 8)
                                                   .getCount()
                                                != 1) {
                                             if (!world.isClientSide()) {
                                                BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
                                                BlockEntity _blockEntity = world.getBlockEntity(_bp);
                                                BlockState _bs = world.getBlockState(_bp);
                                                if (_blockEntity != null) {
                                                   _blockEntity.getTileData().putDouble("ready", (new Object() {
                                                      public double getValue(LevelAccessor world, BlockPos pos, String tag) {
                                                         BlockEntity blockEntity = world.getBlockEntity(pos);
                                                         return blockEntity != null ? blockEntity.getTileData().getDouble(tag) : -1.0;
                                                      }
                                                   }).getValue(world, new BlockPos((int)x, (int)y, (int)z), "ready") + 1.0);
                                                }

                                                if (world instanceof Level _level) {
                                                   _level.sendBlockUpdated(_bp, _bs, _bs, 3);
                                                }
                                             }

                                             slotcheck = 0.0;
                                             if ((new Object() {
                                                public double getValue(LevelAccessor world, BlockPos pos, String tag) {
                                                   BlockEntity blockEntity = world.getBlockEntity(pos);
                                                   return blockEntity != null ? blockEntity.getTileData().getDouble(tag) : -1.0;
                                                }
                                             }).getValue(world, new BlockPos((int)x, (int)y, (int)z), "ready") >= 12.0) {
                                                BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
                                                if (_ent != null) {
                                                   int _sltid = (int)slotcheck;
                                                   ItemStack _setstack = (new Object() {
                                                         public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                            AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                            BlockEntity _ent = world.getBlockEntity(pos);
                                                            if (_ent != null) {
                                                               _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                  .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                            }

                                                            return _retval.get();
                                                         }
                                                      })
                                                      .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck);
                                                   _setstack.setCount(
                                                      (new Object() {
                                                               public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                  AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                  BlockEntity _ent = world.getBlockEntity(pos);
                                                                  if (_ent != null) {
                                                                     _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                        .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                  }

                                                                  return _retval.get();
                                                               }
                                                            })
                                                            .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                            .getCount()
                                                         - 1
                                                   );
                                                   _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                                                      if (capability instanceof IItemHandlerModifiable) {
                                                         ((IItemHandlerModifiable)capability).setStackInSlot(_sltid, _setstack);
                                                      }
                                                   });
                                                }

                                                if (Math.random() < 0.5) {
                                                   if (ItemTags.getAllTags()
                                                      .getTagOrEmpty(new ResourceLocation("flavourfull:bottled_oil"))
                                                      .contains(
                                                         (new Object() {
                                                               public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                  AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                  BlockEntity _ent = world.getBlockEntity(pos);
                                                                  if (_ent != null) {
                                                                     _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                        .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                  }

                                                                  return _retval.get();
                                                               }
                                                            })
                                                            .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 6)
                                                            .getItem()
                                                      )) {
                                                      for (int index6 = 0; index6 < 6; index6++) {
                                                         if ((new Object() {
                                                                     public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                        AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                        BlockEntity _ent = world.getBlockEntity(pos);
                                                                        if (_ent != null) {
                                                                           _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                              .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                        }

                                                                        return _retval.get();
                                                                     }
                                                                  })
                                                                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                                  .getCount()
                                                               != 64
                                                            && (
                                                               (new Object() {
                                                                           public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                              AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                              BlockEntity _ent = world.getBlockEntity(pos);
                                                                              if (_ent != null) {
                                                                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                                    .ifPresent(
                                                                                       capability -> _retval.set(capability.getStackInSlot(sltid).copy())
                                                                                    );
                                                                              }

                                                                              return _retval.get();
                                                                           }
                                                                        })
                                                                        .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                                        .getItem()
                                                                     == Blocks.AIR.asItem()
                                                                  || (new Object() {
                                                                           public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                              AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                              BlockEntity _ent = world.getBlockEntity(pos);
                                                                              if (_ent != null) {
                                                                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                                    .ifPresent(
                                                                                       capability -> _retval.set(capability.getStackInSlot(sltid).copy())
                                                                                    );
                                                                              }

                                                                              return _retval.get();
                                                                           }
                                                                        })
                                                                        .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                                        .getItem()
                                                                     == Items.GLASS_BOTTLE
                                                            )) {
                                                            BlockEntity _entx = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
                                                            if (_entx != null) {
                                                               int _sltid = (int)slotcheck;
                                                               ItemStack _setstack = new ItemStack(Items.GLASS_BOTTLE);
                                                               _setstack.setCount(
                                                                  (new Object() {
                                                                           public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                              AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                              BlockEntity _ent = world.getBlockEntity(pos);
                                                                              if (_ent != null) {
                                                                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                                    .ifPresent(
                                                                                       capability -> _retval.set(capability.getStackInSlot(sltid).copy())
                                                                                    );
                                                                              }

                                                                              return _retval.get();
                                                                           }
                                                                        })
                                                                        .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                                        .getCount()
                                                                     + 1
                                                               );
                                                               _entx.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                  .ifPresent(capability -> {
                                                                     if (capability instanceof IItemHandlerModifiable) {
                                                                        ((IItemHandlerModifiable)capability).setStackInSlot(_sltid, _setstack);
                                                                     }
                                                                  });
                                                            }
                                                            break;
                                                         }

                                                         slotcheck++;
                                                      }
                                                   }

                                                   slotcheck = 0.0;
                                                   _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
                                                   if (_ent != null) {
                                                      int _sltid = 6;
                                                      ItemStack _setstack = (new Object() {
                                                            public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                               AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                               BlockEntity _ent = world.getBlockEntity(pos);
                                                               if (_ent != null) {
                                                                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                     .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                               }

                                                               return _retval.get();
                                                            }
                                                         })
                                                         .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 6);
                                                      _setstack.setCount(
                                                         (new Object() {
                                                                  public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                     AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                     BlockEntity _ent = world.getBlockEntity(pos);
                                                                     if (_ent != null) {
                                                                        _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                           .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                     }

                                                                     return _retval.get();
                                                                  }
                                                               })
                                                               .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 6)
                                                               .getCount()
                                                            - 1
                                                      );
                                                      _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                                                         if (capability instanceof IItemHandlerModifiable) {
                                                            ((IItemHandlerModifiable)capability).setStackInSlot(6, _setstack);
                                                         }
                                                      });
                                                   }
                                                }

                                                _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
                                                if (_ent != null) {
                                                   int _sltid = (int)slotcheck;
                                                   ItemStack _setstack = (new Object() {
                                                         public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                            AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                            BlockEntity _ent = world.getBlockEntity(pos);
                                                            if (_ent != null) {
                                                               _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                  .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                            }

                                                            return _retval.get();
                                                         }
                                                      })
                                                      .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck);
                                                   _setstack.setCount(
                                                      (new Object() {
                                                               public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                  AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                  BlockEntity _ent = world.getBlockEntity(pos);
                                                                  if (_ent != null) {
                                                                     _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                        .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                  }

                                                                  return _retval.get();
                                                               }
                                                            })
                                                            .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                            .getCount()
                                                         - 1
                                                   );
                                                   _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                                                      if (capability instanceof IItemHandlerModifiable) {
                                                         ((IItemHandlerModifiable)capability).setStackInSlot(_sltid, _setstack);
                                                      }
                                                   });
                                                }

                                                _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
                                                if (_ent != null) {
                                                   int _sltid = (int)slotcheck;
                                                   ItemStack _setstack = (new Object() {
                                                         public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                            AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                            BlockEntity _ent = world.getBlockEntity(pos);
                                                            if (_ent != null) {
                                                               _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                  .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                            }

                                                            return _retval.get();
                                                         }
                                                      })
                                                      .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck);
                                                   _setstack.setCount(
                                                      (new Object() {
                                                               public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                  AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                  BlockEntity _ent = world.getBlockEntity(pos);
                                                                  if (_ent != null) {
                                                                     _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                        .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                  }

                                                                  return _retval.get();
                                                               }
                                                            })
                                                            .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                            .getCount()
                                                         - 1
                                                   );
                                                   _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                                                      if (capability instanceof IItemHandlerModifiable) {
                                                         ((IItemHandlerModifiable)capability).setStackInSlot(_sltid, _setstack);
                                                      }
                                                   });
                                                }

                                                _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
                                                if (_ent != null) {
                                                   int _sltid = (int)slotcheck;
                                                   ItemStack _setstack = (new Object() {
                                                         public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                            AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                            BlockEntity _ent = world.getBlockEntity(pos);
                                                            if (_ent != null) {
                                                               _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                  .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                            }

                                                            return _retval.get();
                                                         }
                                                      })
                                                      .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck);
                                                   _setstack.setCount(
                                                      (new Object() {
                                                               public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                  AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                  BlockEntity _ent = world.getBlockEntity(pos);
                                                                  if (_ent != null) {
                                                                     _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                        .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                  }

                                                                  return _retval.get();
                                                               }
                                                            })
                                                            .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                            .getCount()
                                                         - 1
                                                   );
                                                   _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                                                      if (capability instanceof IItemHandlerModifiable) {
                                                         ((IItemHandlerModifiable)capability).setStackInSlot(_sltid, _setstack);
                                                      }
                                                   });
                                                }

                                                _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
                                                if (_ent != null) {
                                                   int _sltid = (int)remember5;
                                                   ItemStack _setstack = (new Object() {
                                                         public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                            AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                            BlockEntity _ent = world.getBlockEntity(pos);
                                                            if (_ent != null) {
                                                               _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                  .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                            }

                                                            return _retval.get();
                                                         }
                                                      })
                                                      .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)remember5);
                                                   _setstack.setCount(
                                                      (new Object() {
                                                               public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                  AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                  BlockEntity _ent = world.getBlockEntity(pos);
                                                                  if (_ent != null) {
                                                                     _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                        .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                  }

                                                                  return _retval.get();
                                                               }
                                                            })
                                                            .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)remember5)
                                                            .getCount()
                                                         - 1
                                                   );
                                                   _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                                                      if (capability instanceof IItemHandlerModifiable) {
                                                         ((IItemHandlerModifiable)capability).setStackInSlot(_sltid, _setstack);
                                                      }
                                                   });
                                                }

                                                _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
                                                if (_ent != null) {
                                                   int _sltid = 8;
                                                   ItemStack _setstack = new ItemStack(Items.CAKE);
                                                   _setstack.setCount(
                                                      (new Object() {
                                                               public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                  AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                  BlockEntity _ent = world.getBlockEntity(pos);
                                                                  if (_ent != null) {
                                                                     _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                        .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                  }

                                                                  return _retval.get();
                                                               }
                                                            })
                                                            .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 8)
                                                            .getCount()
                                                         + 1
                                                   );
                                                   _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                                                      if (capability instanceof IItemHandlerModifiable) {
                                                         ((IItemHandlerModifiable)capability).setStackInSlot(8, _setstack);
                                                      }
                                                   });
                                                }

                                                for (int index7 = 0; index7 < 6; index7++) {
                                                   if ((new Object() {
                                                               public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                  AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                  BlockEntity _ent = world.getBlockEntity(pos);
                                                                  if (_ent != null) {
                                                                     _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                        .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                  }

                                                                  return _retval.get();
                                                               }
                                                            })
                                                            .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                            .getCount()
                                                         != 64
                                                      && (
                                                         (new Object() {
                                                                     public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                        AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                        BlockEntity _ent = world.getBlockEntity(pos);
                                                                        if (_ent != null) {
                                                                           _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                              .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                        }

                                                                        return _retval.get();
                                                                     }
                                                                  })
                                                                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                                  .getItem()
                                                               == Blocks.AIR.asItem()
                                                            || (new Object() {
                                                                     public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                        AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                        BlockEntity _ent = world.getBlockEntity(pos);
                                                                        if (_ent != null) {
                                                                           _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                              .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                        }

                                                                        return _retval.get();
                                                                     }
                                                                  })
                                                                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                                  .getItem()
                                                               == Items.GLASS_BOTTLE
                                                      )) {
                                                      BlockEntity _entx = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
                                                      if (_entx != null) {
                                                         int _sltid = (int)slotcheck;
                                                         ItemStack _setstack = new ItemStack(Items.GLASS_BOTTLE);
                                                         _setstack.setCount(
                                                            (new Object() {
                                                                     public ItemStack getItemStack(LevelAccessor world, BlockPos pos, int sltid) {
                                                                        AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
                                                                        BlockEntity _ent = world.getBlockEntity(pos);
                                                                        if (_ent != null) {
                                                                           _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                                                              .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).copy()));
                                                                        }

                                                                        return _retval.get();
                                                                     }
                                                                  })
                                                                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), (int)slotcheck)
                                                                  .getCount()
                                                               + 1
                                                         );
                                                         _entx.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                                                            if (capability instanceof IItemHandlerModifiable) {
                                                               ((IItemHandlerModifiable)capability).setStackInSlot(_sltid, _setstack);
                                                            }
                                                         });
                                                      }
                                                      break;
                                                   }

                                                   slotcheck++;
                                                }

                                                slotcheck = 0.0;
                                                if (world instanceof Level _level) {
                                                   if (!_level.isClientSide()) {
                                                      _level.playSound(
                                                         null,
                                                         new BlockPos((int)x, (int)y, (int)z),
                                                         (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.brewing_stand.brew")),
                                                         SoundSource.BLOCKS,
                                                         1.0F,
                                                         1.0F
                                                      );
                                                   } else {
                                                      _level.playLocalSound(
                                                         x,
                                                         y,
                                                         z,
                                                         (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.brewing_stand.brew")),
                                                         SoundSource.BLOCKS,
                                                         1.0F,
                                                         1.0F,
                                                         false
                                                      );
                                                   }
                                                }

                                                if (!world.isClientSide()) {
                                                   BlockPos _bpx = new BlockPos((int)x, (int)y, (int)z);
                                                   BlockEntity _blockEntityx = world.getBlockEntity(_bpx);
                                                   BlockState _bsx = world.getBlockState(_bpx);
                                                   if (_blockEntityx != null) {
                                                      _blockEntityx.getTileData().putDouble("ready", 0.0);
                                                   }

                                                   if (world instanceof Level _levelx) {
                                                      _levelx.sendBlockUpdated(_bpx, _bsx, _bsx, 3);
                                                   }

                                                   return;
                                                }
                                             }

                                             return;
                                          }
                                       }
                                       break label198;
                                    }
                                 } else {
                                    slotcheck++;
                                 }
                              }
                              break label198;
                           }

                           slotcheck++;
                        }
                        break label198;
                     }

                     slotcheck++;
                  }
                  break label198;
               }

               slotcheck++;
            }
            break;
         }

         slotcheck++;
      }
   }
}
