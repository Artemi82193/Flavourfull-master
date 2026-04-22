package com.newherobrine.flavourfull.procedures;

import java.util.concurrent.atomic.AtomicInteger;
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
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.registries.ForgeRegistries;

public class PicklingTubUpdateTick1Procedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      double randomChance = 0.0;
      double sx = 0.0;
      double sy = 0.0;
      double sz = 0.0;
      double lightcount = 0.0;
      if (!world.isClientSide()) {
         randomChance = Math.random();
         if (!(randomChance >= 0.1) && (new Object() {
            public double getValue(LevelAccessor world, BlockPos pos, String tag) {
               BlockEntity blockEntity = world.getBlockEntity(pos);
               return blockEntity != null ? blockEntity.getTileData().getDouble(tag) : -1.0;
            }
         }).getValue(world, new BlockPos((int)x, (int)y, (int)z), "modidAttemptsMade") != 10.0) {
            if (!world.isClientSide()) {
               BlockPos _bp = new BlockPos((int)x, (int)y, (int)z);
               BlockEntity _blockEntity = world.getBlockEntity(_bp);
               BlockState _bs = world.getBlockState(_bp);
               if (_blockEntity != null) {
                  _blockEntity.getTileData().putDouble("modidAttemptsMade", (new Object() {
                     public double getValue(LevelAccessor world, BlockPos pos, String tag) {
                        BlockEntity blockEntity = world.getBlockEntity(pos);
                        return blockEntity != null ? blockEntity.getTileData().getDouble(tag) : -1.0;
                     }
                  }).getValue(world, new BlockPos((int)x, (int)y, (int)z), "modidAttemptsMade") + 1.0);
               }

               if (world instanceof Level _level) {
                  _level.sendBlockUpdated(_bp, _bs, _bs, 3);
               }
            }
         } else if (world.getMaxLocalRawBrightness(new BlockPos((int)x, (int)y, (int)z)) <= 3
            && world.getBlockState(new BlockPos((int)x, (int)y, (int)z)).getLightEmission(world, new BlockPos((int)x, (int)y, (int)z)) <= 3) {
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
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 2)
                  .getItem()
               == FlavourfullModItems.CUCUMBER) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 2;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLE);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 2)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(2, _setstack);
                     }
                  });
               }
            }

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
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 1)
                  .getItem()
               == FlavourfullModItems.CUCUMBER) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 1;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLE);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 1)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(1, _setstack);
                     }
                  });
               }
            }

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
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 0)
                  .getItem()
               == FlavourfullModItems.CUCUMBER) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 0;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLE);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 0)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(0, _setstack);
                     }
                  });
               }
            }

            if (ItemTags.getAllTags()
               .getTagOrEmpty(new ResourceLocation("flavourfull:tomatoes"))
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
                     .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 2)
                     .getItem()
               )) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 2;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLED_TOMATO);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 2)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(2, _setstack);
                     }
                  });
               }
            }

            if (ItemTags.getAllTags()
               .getTagOrEmpty(new ResourceLocation("flavourfull:tomatoes"))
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
                     .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 1)
                     .getItem()
               )) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 1;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLED_TOMATO);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 1)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(1, _setstack);
                     }
                  });
               }
            }

            if (ItemTags.getAllTags()
               .getTagOrEmpty(new ResourceLocation("flavourfull:tomatoes"))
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
                     .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 0)
                     .getItem()
               )) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 0;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLED_TOMATO);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 0)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(0, _setstack);
                     }
                  });
               }
            }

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
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 2)
                  .getItem()
               == FlavourfullModItems.CABBAGE_LEAF) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 2;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLED_CABBAGE_LEAF);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 2)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(2, _setstack);
                     }
                  });
               }
            }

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
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 1)
                  .getItem()
               == FlavourfullModItems.CABBAGE_LEAF) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 1;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLED_CABBAGE_LEAF);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 1)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(1, _setstack);
                     }
                  });
               }
            }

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
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 0)
                  .getItem()
               == FlavourfullModItems.CABBAGE_LEAF) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 0;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLED_CABBAGE_LEAF);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 0)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(0, _setstack);
                     }
                  });
               }
            }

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
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 2)
                  .getItem()
               == Items.MELON_SLICE) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 2;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLED_MELON);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 2)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(2, _setstack);
                     }
                  });
               }
            }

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
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 1)
                  .getItem()
               == Items.MELON_SLICE) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 1;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLED_MELON);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 1)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(1, _setstack);
                     }
                  });
               }
            }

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
                  .getItemStack(world, new BlockPos((int)x, (int)y, (int)z), 0)
                  .getItem()
               == Items.MELON_SLICE) {
               BlockEntity _ent = world.getBlockEntity(new BlockPos((int)x, (int)y, (int)z));
               if (_ent != null) {
                  int _sltid = 0;
                  ItemStack _setstack = new ItemStack(FlavourfullModItems.PICKLED_MELON);
                  _setstack.setCount(
                     (new Object() {
                           public int getAmount(LevelAccessor world, BlockPos pos, int sltid) {
                              AtomicInteger _retval = new AtomicInteger(0);
                              BlockEntity _ent = world.getBlockEntity(pos);
                              if (_ent != null) {
                                 _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
                                    .ifPresent(capability -> _retval.set(capability.getStackInSlot(sltid).getCount()));
                              }

                              return _retval.get();
                           }
                        })
                        .getAmount(world, new BlockPos((int)x, (int)y, (int)z), 0)
                  );
                  _ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null).ifPresent(capability -> {
                     if (capability instanceof IItemHandlerModifiable) {
                        ((IItemHandlerModifiable)capability).setStackInSlot(0, _setstack);
                     }
                  });
               }
            }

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
         }
      }
   }
}
