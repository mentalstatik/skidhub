package Yuki.lumiclient.module.impl;

import Yuki.lumiclient.module.Category;
import Yuki.lumiclient.module.Module;
import Yuki.lumiclient.settings.BooleanSetting;
import Yuki.lumiclient.settings.SliderSetting;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.Generic3x3ContainerScreenHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;

public class GambleRiggerModule extends Module {
   private static final int GRID = 9;
   private static final int INV_START = 9;
   private static final int INV_END = 45;
   private static final int MOVE = 0;
   private static final int QMOVE = 1;
   public final SliderSetting clickDelay = (SliderSetting)this.addSetting((new SliderSetting("Click Delay", "Ticks between each moved stack. 0 = instant (whole grid in one tick); raise it only if a server flags rapid container clicks.", (double)0.0F, (double)0.0F, (double)10.0F, (double)1.0F)).withLabel((v) -> (int)v <= 0 ? "Instant" : (int)v + " tick"));
   public final BooleanSetting keepStays = (BooleanSetting)this.addSetting(new BooleanSetting("Keep Slot Stays", "Leave the picked slot untouched in the container (someone else refills it). Off: pull it out too and restore leaves it empty.", true));
   public final BooleanSetting chatFeedback = (BooleanSetting)this.addSetting(new BooleanSetting("Chat Feedback", "Print what the rigger is doing to chat.", true));
   private final MinecraftClient mc = MinecraftClient.getInstance();
   private Phase phase;
   private int keepSlot;
   private int containerId;
   private final ItemStack[] snapshot;
   private final int[] parked;
   private final Deque<int[]> queue;
   private int delay;

   public GambleRiggerModule() {
      super("GambleRigger", "Rig a dispenser/dropper gamble — a fake slot-panel keypad that pulls every slot but the one you keep, then restores the exact layout.", Category.MISC);
      this.phase = GambleRiggerModule.Phase.IDLE;
      this.keepSlot = -1;
      this.containerId = -1;
      this.snapshot = new ItemStack[9];
      this.parked = new int[9];
      this.queue = new ArrayDeque();
      this.delay = 0;
   }

   public Phase phase() {
      return this.phase;
   }

   public int keepSlot() {
      return this.keepSlot;
   }

   public int queued() {
      return this.queue.size();
   }

   public boolean busy() {
      return this.phase == GambleRiggerModule.Phase.EXTRACTING || this.phase == GambleRiggerModule.Phase.RESTORING;
   }

   public boolean canExtract() {
      return this.phase == GambleRiggerModule.Phase.IDLE && this.dispenserOpen();
   }

   public boolean canRestore() {
      return this.phase == GambleRiggerModule.Phase.EXTRACTED && this.dispenserOpen();
   }

   public void requestKeep(int slot) {
      if (this.canExtract() && slot >= 0 && slot < 9) {
         PlayerEntity p = this.mc.player;
         if (p != null) {
            ScreenHandler var4 = p.currentScreenHandler;
            if (var4 instanceof Generic3x3ContainerScreenHandler) {
               Generic3x3ContainerScreenHandler menu = (Generic3x3ContainerScreenHandler)var4;
               this.containerId = menu.syncId;
               this.keepSlot = slot;
               this.queue.clear();
               this.delay = 0;
               boolean[] var8 = new boolean[45];
               int fallback = 0;

               for(int j = 0; j < 9; ++j) {
                  this.snapshot[j] = menu.getSlot(j).getStack().copy();
                  this.parked[j] = -1;
               }

               for(int j = 0; j < 9; ++j) {
                  if ((!(Boolean)this.keepStays.get() || j != this.keepSlot) && !this.snapshot[j].isEmpty()) {
                     int target = this.firstEmptyInv(menu, var8);
                     if (target >= 0) {
                        var8[target] = true;
                        this.parked[j] = target;
                        this.queue.add(new int[]{0, j, target});
                     } else {
                        ++fallback;
                        this.queue.add(new int[]{1, j, 0});
                     }
                  }
               }

               if (this.queue.isEmpty()) {
                  this.phase = GambleRiggerModule.Phase.EXTRACTED;
                  this.feedback("§dGambleRigger §7» grid empty — nothing to take, click §fRestore §7when done");
                  return;
               }

               this.phase = GambleRiggerModule.Phase.EXTRACTING;
               if (fallback > 0) {
                  this.feedback("§eGambleRigger §7» your inventory is nearly full — " + fallback + " stack(s) fall back to shift-click and may not restore exactly");
               }

               return;
            }
         }
      }

   }

   public void requestRestore() {
      if (this.canRestore()) {
         PlayerEntity p = this.mc.player;
         if (p != null) {
            ScreenHandler var3 = p.currentScreenHandler;
            if (var3 instanceof Generic3x3ContainerScreenHandler) {
               Generic3x3ContainerScreenHandler menu = (Generic3x3ContainerScreenHandler)var3;
               if (menu.syncId == this.containerId) {
                  this.queue.clear();
                  this.delay = 0;
                  boolean[] used = new boolean[45];
                  int missing = 0;

                  for(int j = 0; j < 9; ++j) {
                     if (j != this.keepSlot) {
                        ItemStack want = this.snapshot[j];
                        if (want != null && !want.isEmpty()) {
                           int src = this.findSource(menu, want, j, used);
                           if (src < 0) {
                              ++missing;
                           } else {
                              used[src] = true;
                              this.queue.add(new int[]{0, src, j});
                           }
                        }
                     }
                  }

                  this.phase = GambleRiggerModule.Phase.RESTORING;
                  if (missing > 0) {
                     this.feedback("§eGambleRigger §7» restoring, but §c" + missing + " §7stack(s) were not found in your inventory");
                  }

                  return;
               }
            }
         }

         this.abort(true);
      }

   }

   public void reset() {
      boolean had = this.phase != GambleRiggerModule.Phase.IDLE || this.keepSlot >= 0;
      this.resetState();
      if (had) {
         this.feedback("§7GambleRigger » reset");
      }

   }

   public void onTick() {
      this.tickRigQueue();
   }

   private void tickRigQueue() {
      if (this.queue.isEmpty()) {
         this.finishIfDrained();
      } else {
         PlayerEntity p = this.mc.player;
         if (p != null && this.mc.interactionManager != null && p.currentScreenHandler instanceof Generic3x3ContainerScreenHandler && p.currentScreenHandler.syncId == this.containerId) {
            boolean instant = this.clickDelay.getInt() <= 0;

            while(!this.queue.isEmpty()) {
               if (this.delay > 0) {
                  --this.delay;
                  return;
               }

               this.executeStep(p, (int[])this.queue.poll());
               this.delay = this.clickDelay.getInt();
               if (!instant) {
                  return;
               }
            }

            this.finishIfDrained();
         } else {
            this.abort(true);
         }
      }

   }

   private void finishIfDrained() {
      if (this.queue.isEmpty()) {
         if (this.phase == GambleRiggerModule.Phase.EXTRACTING) {
            this.phase = GambleRiggerModule.Phase.EXTRACTED;
            this.feedback("§aGambleRigger §7» pulled the grid (kept §f#" + (this.keepSlot + 1) + "§7) — click §fRestore §7when ready");
         } else if (this.phase == GambleRiggerModule.Phase.RESTORING) {
            this.feedback("§aGambleRigger §7» layout restored — slot §f#" + (this.keepSlot + 1) + " §7left open");
            this.resetState();
         }
      }

   }

   private void executeStep(PlayerEntity p, int[] step) {
      ScreenHandler menu = p.currentScreenHandler;
      if (step[0] == 1) {
         this.click(p, step[1], 0, SlotActionType.QUICK_MOVE);
      } else {
         this.click(p, step[1], 0, SlotActionType.PICKUP);
         if (!menu.getCursorStack().isEmpty()) {
            this.click(p, step[2], 0, SlotActionType.PICKUP);
         }

         if (!menu.getCursorStack().isEmpty()) {
            this.click(p, step[1], 0, SlotActionType.PICKUP);
         }
      }

   }

   protected void onDisable() {
      this.abort(false);
   }

   private boolean dispenserOpen() {
      PlayerEntity p = this.mc.player;
      return p != null && p.currentScreenHandler instanceof Generic3x3ContainerScreenHandler;
   }

   private void click(PlayerEntity p, int slot, int button, SlotActionType type) {
      this.mc.interactionManager.clickSlot(this.containerId, slot, button, type, p);
   }

   private int firstEmptyInv(ScreenHandler menu, boolean[] reserved) {
      for(int i = 9; i < 45; ++i) {
         if (!reserved[i] && menu.getSlot(i).getStack().isEmpty()) {
            return i;
         }
      }

      return -1;
   }

   private int findSource(ScreenHandler menu, ItemStack want, int j, boolean[] used) {
      int pk = this.parked[j];
      if (pk >= 9 && pk < 45 && !used[pk] && ItemStack.areEqual(menu.getSlot(pk).getStack(), want)) {
         return pk;
      } else {
         for(int i = 9; i < 45; ++i) {
            if (!used[i] && ItemStack.areEqual(menu.getSlot(i).getStack(), want)) {
               return i;
            }
         }

         for(int i = 9; i < 45; ++i) {
            if (!used[i]) {
               ItemStack s = menu.getSlot(i).getStack();
               if (!s.isEmpty() && ItemStack.areItemsAndComponentsEqual(s, want)) {
                  return i;
               }
            }
         }

         return -1;
      }
   }

   private void abort(boolean warn) {
      boolean wasActive = this.phase != GambleRiggerModule.Phase.IDLE;
      this.resetState();
      if (warn && wasActive) {
         this.feedback("§cGambleRigger §7» aborted (the container closed or changed)");
      }

   }

   private void resetState() {
      this.phase = GambleRiggerModule.Phase.IDLE;
      this.keepSlot = -1;
      this.containerId = -1;
      this.queue.clear();
      this.delay = 0;

      for(int j = 0; j < 9; ++j) {
         this.snapshot[j] = null;
         this.parked[j] = -1;
      }

   }

   private void feedback(String msg) {
      if ((Boolean)this.chatFeedback.get()) {
         PlayerEntity p = this.mc.player;
         if (p != null) {
            p.sendMessage(Text.literal(msg), false);
         }
      }

   }

   public static enum Phase {
      IDLE,
      EXTRACTING,
      EXTRACTED,
      RESTORING;

      private static Phase[] $values() {
         return new Phase[]{IDLE, EXTRACTING, EXTRACTED, RESTORING};
      }

      // $FF: synthetic method
      private static Phase[] $values$() {
         return new Phase[]{IDLE, EXTRACTING, EXTRACTED, RESTORING};
      }
   }
}
