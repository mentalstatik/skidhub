package com.nexonclient.modules.misc;

import com.nexonclient.NexonClient;
import com.nexonclient.gui.HudStyle;
import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Ui;
import com.nexonclient.keybinds.KeybindHandler;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ButtonSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.EspBoxRenderer;
import com.nexonclient.render.WorldLabel;
import com.nexonclient.schematic.BuildCamera;
import com.nexonclient.schematic.HumanLook;
import com.nexonclient.schematic.Pathfinder;
import com.nexonclient.schematic.Placement;
import com.nexonclient.util.BotDig;
import com.nexonclient.util.Colors;
import com.nexonclient.util.Guide;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FallingBlock;
import net.minecraft.block.FluidBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;

public class AutoAreaMineModule extends Module {
   private static AutoAreaMineModule instance;
   private static boolean hudRegistered;
   public final BooleanSetting drill = this.addSetting(
      new BooleanSetting("3x3 drill", "Turn on if your pickaxe breaks a 3x3 around the block you hit: it then digs 3x3 tunnels.", false)
   );
   public final ButtonSetting howTo = this.addSetting(new ButtonSetting("How to use", "Opens a step-by-step guide.", this::showGuide));
   private static final Set<String> FILLERS = Set.of(
      "cobblestone",
      "cobbled_deepslate",
      "stone",
      "deepslate",
      "tuff",
      "andesite",
      "diorite",
      "granite",
      "dirt",
      "coarse_dirt",
      "netherrack",
      "blackstone",
      "calcite",
      "smooth_stone",
      "stone_bricks",
      "deepslate_bricks",
      "sandstone",
      "end_stone",
      "mud_bricks",
      "basalt",
      "cobblestone_slab"
   );
   private final KeyBinding cornerKey;
   private final HumanLook look = new HumanLook();
   private boolean selecting;
   private BlockPos selA;
   private BlockPos selB;
   private int selDepth = 3;
   private BlockPos boxMin;
   private BlockPos boxMax;
   private List<BlockPos> leftovers;
   private long leftoversAt;
   private final Set<Long> gaveUp = new HashSet<>();
   private BlockPos cleanTarget;
   private int cleanTicks;
   private AutoAreaMineModule.Phase phase = AutoAreaMineModule.Phase.START;
   private final List<Integer> floors = new ArrayList<>();
   private List<AutoAreaMineModule.Step> route = List.of();
   private int routeIndex;
   private int lanesTotal;
   private BlockPos breaking;
   private int switchDelay;
   private int swapDelay;
   private int placeDelay;
   private int idleTicks;
   private int stuckTicks;
   private int digTicks;
   private int walkTicks;
   private int fallTicks;
   private int pillarBase = Integer.MIN_VALUE;
   private boolean triedWalk;
   private String status = "";
   private boolean camStarted;
   private boolean holdingKeys;
   private List<BlockPos> path;
   private int pathIndex;
   private BlockPos pathGoal;

   public AutoAreaMineModule() {
      super(
         "Auto Area Mine", "DONUT", "Mines out an area you pick like strip-mining by hand: zigzags through it lane by lane holding W and dig, layer by layer."
      );
      this.cornerKey = new KeyBinding("key.nexonclient.area_corner", Type.KEYSYM, 66, KeybindHandler.CATEGORY);
      instance = this;
      ClientTickEvents.END_CLIENT_TICK.register(this::clientTick);
      WorldRenderEvents.AFTER_ENTITIES.register(this::render);
      if (!hudRegistered) {
         hudRegistered = true;
         HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, Identifier.of("nexonclient", "area_mine_hint"), this::renderHud);
      }
   }

   public static AutoAreaMineModule get() {
      return instance;
   }

   public static float[] headView(float partial) {
      AutoAreaMineModule m = instance;
      if (m != null && m.camStarted) {
         ClientPlayerEntity p = MinecraftClient.getInstance().player;
         return p == null ? null : m.look.view(p, partial);
      } else {
         return null;
      }
   }

   public static boolean onScroll(double vertical) {
      AutoAreaMineModule m = instance;
      if (m != null && m.selecting && vertical != 0.0) {
         m.selDepth = Math.max(1, Math.min(64, m.selDepth + (vertical > 0.0 ? 1 : -1)));
         return true;
      } else {
         return false;
      }
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      if (this.phase == AutoAreaMineModule.Phase.START) {
         this.resetRun();
      }

      this.path = null;
      this.breaking = null;
      this.stuckTicks = 0;
      this.digTicks = 0;
      this.walkTicks = 0;
      this.pillarBase = Integer.MIN_VALUE;
      this.look.reset();
      Guide.showOnce("auto_area_mine_v4", "Auto Area Mine", Icons.Type.GRID, this::guideSteps);
   }

   private void showGuide() {
      Guide.open("Auto Area Mine", Icons.Type.GRID, this.guideSteps());
   }

   private List<Guide.Step> guideSteps() {
      String k = Guide.key(this.cornerKey);
      return List.of(
         new Guide.Step(Guide.Visual.KEY, "First corner", "Look at a block at one corner of the area (the top of it) and press " + k + ".", k),
         new Guide.Step(
            Guide.Visual.AREA,
            "Far corner, from right here",
            "Now just look at the far corner, however far away: the box follows your crosshair and shows its size. Scroll to set how deep. Press "
               + k
               + " to confirm (crouch + "
               + k
               + " cancels).",
            k
         ),
         new Guide.Step(
            Guide.Visual.TUNNEL,
            "Turn it on",
            "It walks or tunnels to the nearest corner, then strip-mines: along a lane holding W and dig, turn 90 degrees, one across, turn 90 degrees, back again. Then the next layer down."
         ),
         new Guide.Step(
            Guide.Visual.TOOL,
            "Tools and blocks",
            "Keep a pickaxe in the hotbar (a shovel anywhere in your inventory is used for gravel). Carry some cobblestone or deepslate: it fills holes in the floor. Pickaxe breaks 3x3? Turn on \"3x3 drill\"."
         ),
         new Guide.Step(
            Guide.Visual.DONE,
            "That's it",
            "It stops by itself at lava, and when the area's done. Turn it off to stop any time; turn it on again and it carries on."
         )
      );
   }

   private void resetRun() {
      this.phase = AutoAreaMineModule.Phase.START;
      this.floors.clear();
      this.route = List.of();
      this.routeIndex = 0;
      this.breaking = null;
      this.idleTicks = 0;
      this.stuckTicks = 0;
      this.digTicks = 0;
      this.walkTicks = 0;
      this.triedWalk = false;
      this.pillarBase = Integer.MIN_VALUE;
      this.path = null;
      this.pathGoal = null;
      this.status = "";
      this.leftovers = null;
      this.gaveUp.clear();
      this.cleanTarget = null;
      this.cleanTicks = 0;
      this.look.reset();
   }

   private void onCornerKey(MinecraftClient mc) {
      ClientPlayerEntity p = mc.player;
      if (p != null) {
         if (this.selecting) {
            if (p.isSneaking()) {
               this.selecting = false;
               this.message(mc, "Area picking cancelled.");
            } else {
               int[] b = this.selBox();
               this.boxMin = new BlockPos(b[0], b[1], b[2]);
               this.boxMax = new BlockPos(b[3], b[4], b[5]);
               this.selecting = false;
               this.resetRun();
               this.message(mc, "Area set: " + this.size() + ". Turn on Auto Area Mine to start.");
            }
         } else {
            if (mc.crosshairTarget instanceof BlockHitResult bh && bh.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK) {
               this.selA = bh.getBlockPos();
               this.selB = this.selA;
               this.selecting = true;
               if (this.isEnabled()) {
                  this.turnOff();
               }
            } else {
               this.message(mc, "Look at a block (a corner of the area) and press " + Guide.key(this.cornerKey) + ".");
            }
         }
      }
   }

   private int[] selBox() {
      int top = this.selA.getY();
      int bottom = top - this.selDepth + 1;
      return new int[]{
         Math.min(this.selA.getX(), this.selB.getX()),
         bottom,
         Math.min(this.selA.getZ(), this.selB.getZ()),
         Math.max(this.selA.getX(), this.selB.getX()),
         top,
         Math.max(this.selA.getZ(), this.selB.getZ())
      };
   }

   private String size() {
      return this.boxMin == null
         ? ""
         : this.boxMax.getX()
            - this.boxMin.getX()
            + 1
            + " x "
            + (this.boxMax.getZ() - this.boxMin.getZ() + 1)
            + ", "
            + (this.boxMax.getY() - this.boxMin.getY() + 1)
            + " deep";
   }

   private void clientTick(MinecraftClient mc) {
      this.howTo.poll();

      while (this.cornerKey.wasPressed()) {
         this.onCornerKey(mc);
      }

      ClientPlayerEntity p = mc.player;
      ClientWorld world = mc.world;
      if (p != null && world != null) {
         if (this.selecting) {
            HitResult hit = p.raycast(160.0, 1.0F, false);
            if (hit instanceof BlockHitResult bh && hit.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK) {
               this.selB = bh.getBlockPos();
            }
         }

         if (!this.isEnabled() || this.selecting) {
            this.stopKeys(mc);
            this.cancelBreaking(mc);
            this.endCam(p);
         } else if (this.boxMin == null) {
            this.message(mc, "Pick an area first: look at a corner block and press " + Guide.key(this.cornerKey) + ".");
            this.turnOff();
         } else {
            this.startCam(p);
            this.look.tick(p);
            if (this.switchDelay > 0) {
               this.switchDelay--;
            }

            if (this.swapDelay > 0) {
               this.swapDelay--;
            }

            if (this.placeDelay > 0) {
               this.placeDelay--;
            }

            if (this.breaking != null && !needsMining(world, this.breaking)) {
               this.breaking = null;
            }

            if (mc.currentScreen != null) {
               this.stopKeys(mc);
            } else {
               switch (this.phase) {
                  case START:
                     this.startTick(mc, p, world);
                     break;
                  case RUN:
                     this.runTick(mc, p, world);
                     break;
                  case CLEANUP:
                     this.cleanupTick(mc, p, world);
               }
            }
         }
      } else {
         this.selecting = false;
      }
   }

   private int sliceHeight() {
      return this.drill.get() ? 3 : 2;
   }

   private int laneWidth() {
      return this.drill.get() ? 3 : 1;
   }

   private void planFloors() {
      this.floors.clear();
      int y = this.boxMax.getY();

      while (y >= this.boxMin.getY()) {
         int floor = Math.max(this.boxMin.getY(), y - this.sliceHeight() + 1);
         this.floors.add(floor);
         y = floor - 1;
      }
   }

   private int sliceTop(int i) {
      return i == 0 ? this.boxMax.getY() : this.floors.get(i - 1) - 1;
   }

   private BlockPos inside(int x, int y, int z) {
      int in = this.laneWidth() / 2;
      x = Math.max(Math.min(this.boxMin.getX() + in, this.boxMax.getX()), Math.min(x, Math.max(this.boxMax.getX() - in, this.boxMin.getX())));
      z = Math.max(Math.min(this.boxMin.getZ() + in, this.boxMax.getZ()), Math.min(z, Math.max(this.boxMax.getZ() - in, this.boxMin.getZ())));
      return new BlockPos(x, y, z);
   }

   private BlockPos[] corners(int y) {
      int x0 = this.boxMin.getX();
      int x1 = this.boxMax.getX();
      int z0 = this.boxMin.getZ();
      int z1 = this.boxMax.getZ();
      return new BlockPos[]{this.inside(x0, y, z0), this.inside(x1, y, z0), this.inside(x0, y, z1), this.inside(x1, y, z1)};
   }

   private void startTick(MinecraftClient mc, ClientPlayerEntity p, ClientWorld world) {
      this.planFloors();
      int f0 = this.floors.get(0);
      int top = this.boxMax.getY() + 1;
      BlockPos feet = feet(p);
      int fy = feetY(p);
      if (!this.triedWalk) {
         BlockPos c = null;
         double best = Double.MAX_VALUE;

         for (BlockPos k : this.corners(f0)) {
            double d = Math.hypot(k.getX() + 0.5 - p.getX(), k.getZ() + 0.5 - p.getZ());
            if (d < best) {
               best = d;
               c = k;
            }
         }

         boolean there = feet.getX() == c.getX() && feet.getZ() == c.getZ() && fy >= f0 && fy <= top;
         if (!there && ++this.walkTicks < 600 && this.walkTo(mc, p, world, c, f0, top)) {
            this.status = "Walking to the corner…";
            return;
         }

         this.triedWalk = true;
         this.path = null;
         this.stopKeys(mc);
         if (!p.isOnGround()) {
            return;
         }
      }

      if (!this.planAll(feet(p))) {
         this.message(mc, "You're below the area with no room to dig stairs up to it. Stand at its level (or above) and turn it on again.");
         this.resetRun();
         this.turnOff();
      } else {
         this.phase = AutoAreaMineModule.Phase.RUN;
      }
   }

   private boolean planAll(BlockPos from) {
      int f0 = this.floors.get(0);
      BlockPos corner = null;
      int best = Integer.MAX_VALUE;

      for (BlockPos c : this.corners(f0)) {
         int h = Math.abs(c.getX() - from.getX()) + Math.abs(c.getZ() - from.getZ());
         if (f0 - from.getY() <= h && h < best) {
            best = h;
            corner = c;
         }
      }

      if (corner == null) {
         return false;
      } else {
         List<AutoAreaMineModule.Step> out = new ArrayList<>();
         approach(out, from, corner);
         BlockPos at = corner;

         for (int i = 0; i < this.floors.size(); i++) {
            at = this.addLayer(out, i, at);
            if (i + 1 < this.floors.size()) {
               BlockPos in = this.inside(at.getX(), at.getY(), at.getZ());
               int lane = out.isEmpty() ? 0 : out.get(out.size() - 1).lane();
               if (in.getX() != at.getX()) {
                  out.add(new AutoAreaMineModule.Step(new BlockPos(in.getX(), at.getY(), at.getZ()), this.sliceTop(i), lane, i, null));
               }

               if (in.getZ() != at.getZ()) {
                  out.add(new AutoAreaMineModule.Step(new BlockPos(in.getX(), at.getY(), in.getZ()), this.sliceTop(i), lane, i, null));
               }

               for (int y = at.getY() - 1; y >= this.floors.get(i + 1); y--) {
                  out.add(new AutoAreaMineModule.Step(new BlockPos(in.getX(), y, in.getZ()), y, 0, i + 1, null));
               }

               at = new BlockPos(in.getX(), this.floors.get(i + 1), in.getZ());
            }
         }

         this.route = out;
         this.routeIndex = 0;
         this.stuckTicks = 0;
         this.digTicks = 0;
         this.path = null;
         return true;
      }
   }

   private static void approach(List<AutoAreaMineModule.Step> out, BlockPos from, BlockPos goal) {
      int x = from.getX();
      int y = from.getY();
      int z = from.getZ();
      int gx = goal.getX();
      int gz = goal.getZ();
      int h = Math.abs(gx - x) + Math.abs(gz - z);
      boolean xFirst = Math.abs(gx - x) >= Math.abs(gz - z);

      for (int k = 0; k < h; k++) {
         int left = h - k;
         int vrem = goal.getY() - y;
         int nx = x;
         int nz = z;
         boolean moveX = xFirst ? x != gx : z == gz;
         if (moveX) {
            nx = x + Integer.signum(gx - x);
         } else {
            nz = z + Integer.signum(gz - z);
         }

         int ny = vrem != 0 && Math.abs(vrem) >= left ? y + Integer.signum(vrem) : y;
         BlockPos next = new BlockPos(nx, ny, nz);
         if (ny < y) {
            out.add(new AutoAreaMineModule.Step(next, y + 1, 0, -1, null));
         } else if (ny > y) {
            out.add(new AutoAreaMineModule.Step(next, ny + 1, 0, -1, new BlockPos(x, y + 2, z)));
         } else {
            out.add(new AutoAreaMineModule.Step(next, ny + 1, 0, -1, null));
         }

         x = nx;
         y = ny;
         z = nz;
      }

      for (int yy = y - 1; yy >= goal.getY(); yy--) {
         out.add(new AutoAreaMineModule.Step(new BlockPos(x, yy, z), yy, 0, -1, null));
      }
   }

   private BlockPos addLayer(List<AutoAreaMineModule.Step> out, int layer, BlockPos at) {
      int W = this.laneWidth();
      int half = W / 2;
      boolean alongX = this.boxMax.getX() - this.boxMin.getX() >= this.boxMax.getZ() - this.boxMin.getZ();
      int aMin = alongX ? this.boxMin.getX() : this.boxMin.getZ();
      int aMax = alongX ? this.boxMax.getX() : this.boxMax.getZ();
      int pMin = alongX ? this.boxMin.getZ() : this.boxMin.getX();
      int pMax = alongX ? this.boxMax.getZ() : this.boxMax.getX();
      int atA = alongX ? at.getX() : at.getZ();
      int atP = alongX ? at.getZ() : at.getX();
      List<Integer> lanes = new ArrayList<>();
      if (pMax - pMin + 1 <= W) {
         lanes.add((pMin + pMax) / 2);
      } else {
         int c = pMin + half;

         while (true) {
            int m = Math.min(c, pMax - half);
            lanes.add(m);
            if (m >= pMax - half) {
               break;
            }

            c += W;
         }
      }

      if (Math.abs(atP - pMin) > Math.abs(atP - pMax)) {
         Collections.reverse(lanes);
      }

      int dir = Math.abs(atA - aMin) <= Math.abs(atA - aMax) ? 1 : -1;
      int y = this.floors.get(layer);
      int top = this.sliceTop(layer);
      BlockPos last = at;

      for (int i = 0; i < lanes.size(); i++) {
         int c = lanes.get(i);
         int from = dir > 0 ? aMin : aMax;
         int to = dir > 0 ? aMax : aMin;
         if (i == 0) {
            from = Math.max(aMin, Math.min(aMax, atA));
         }

         for (int a = from; dir > 0 ? a <= to : a >= to; a += dir) {
            last = alongX ? new BlockPos(a, y, c) : new BlockPos(c, y, a);
            out.add(new AutoAreaMineModule.Step(last, top, i + 1, layer, null));
         }

         if (i + 1 < lanes.size()) {
            int next = lanes.get(i + 1);
            int s = Integer.signum(next - c);

            for (int q = c + s; s > 0 ? q < next : q > next; q += s) {
               last = alongX ? new BlockPos(to, y, q) : new BlockPos(q, y, to);
               out.add(new AutoAreaMineModule.Step(last, top, i + 2, layer, null));
            }
         }

         dir = -dir;
      }

      this.lanesTotal = lanes.size();
      return last;
   }

   private String stepStatus(AutoAreaMineModule.Step s) {
      if (s.layer() < 0) {
         return "Tunnelling to the corner of the area…";
      } else {
         return s.lane() == 0
            ? "Digging down to layer " + (s.layer() + 1) + " of " + this.floors.size() + "…"
            : "Lane " + s.lane() + " of " + this.lanesTotal + "  ·  layer " + (s.layer() + 1) + " of " + this.floors.size();
      }
   }

   private void runTick(MinecraftClient mc, ClientPlayerEntity p, ClientWorld world) {
      if (this.routeIndex >= this.route.size()) {
         this.cancelBreaking(mc);
         this.stopKeys(mc);
         this.leftovers = null;
         this.path = null;
         this.phase = AutoAreaMineModule.Phase.CLEANUP;
      } else {
         BlockPos f = feet(p);
         int fy = feetY(p);
         BlockPos head = f.up();
         if (needsMining(world, head)) {
            this.stopKeys(mc);
            this.look.lookAt(p, p.getYaw(), -50.0F);
            this.mine(mc, p, head);
            this.status = "Digging out the gravel that fell in…";
         } else if (!p.isOnGround()) {
            if (this.pillarBase != Integer.MIN_VALUE) {
               this.pillarAir(mc, p, world);
            } else {
               this.status = "Landing…";
            }
         } else {
            AutoAreaMineModule.Step s = this.route.get(this.routeIndex);
            BlockPos t = s.feet();
            BlockPos prev = this.routeIndex > 0 ? this.route.get(this.routeIndex - 1).feet() : f;
            int dx = Integer.signum(t.getX() - prev.getX());
            int dz = Integer.signum(t.getZ() - prev.getZ());
            double ox = t.getX() + 0.5 - p.getX();
            double oz = t.getZ() + 0.5 - p.getZ();
            if (dx == 0 && dz == 0 && Math.max(Math.abs(ox), Math.abs(oz)) > 0.7) {
               if (Math.abs(ox) >= Math.abs(oz)) {
                  dx = ox >= 0.0 ? 1 : -1;
               } else {
                  dz = oz >= 0.0 ? 1 : -1;
               }
            }

            if (this.path != null) {
               if (this.walkTo(mc, p, world, t, t.getY() - 1, t.getY() + 1) && this.path != null) {
                  this.status = "Going round…";
                  return;
               }

               this.path = null;
            }

            List<BlockPos> dig = this.toDig(world, s, dx, dz);

            for (BlockPos q : dig) {
               if (lavaAt(world, q) || nearLava(world, q)) {
                  this.stopHere(
                     mc,
                     "Lava ahead at "
                        + q.getX()
                        + " "
                        + q.getY()
                        + " "
                        + q.getZ()
                        + ". Stopped so it doesn't pour in. Deal with it, then turn it on again: it carries on from here."
                  );
                  return;
               }
            }

            this.status = this.stepStatus(s);
            if (dx == 0 && dz == 0) {
               this.columnTick(mc, p, world, s, dig, fy);
            } else {
               this.stepTick(mc, p, world, s, dig, dx, dz, fy);
            }
         }
      }
   }

   private void advance() {
      this.routeIndex++;
      this.stuckTicks = 0;
      this.digTicks = 0;
      this.fallTicks = 0;
   }

   private void columnTick(MinecraftClient mc, ClientPlayerEntity p, ClientWorld world, AutoAreaMineModule.Step s, List<BlockPos> dig, int fy) {
      BlockPos t = s.feet();
      this.pillarBase = Integer.MIN_VALUE;
      if (dig.isEmpty()) {
         this.cancelBreaking(mc);
         if (fy <= t.getY()) {
            this.advance();
         } else {
            this.centre(mc, p, t);
            if (++this.stuckTicks > 60) {
               this.advance();
            }
         }
      } else {
         BlockPos q = dig.get(0);
         boolean below = q.getY() < fy;
         if (below) {
            int drop = 0;

            for (BlockPos d = q.down(); drop < 6 && Pathfinder.passable(world, d); d = d.down()) {
               drop++;
            }

            if (drop > 3) {
               this.stopHere(mc, "A big drop under " + q.getX() + " " + q.getY() + " " + q.getZ() + ". Stopped so you don't fall.");
               return;
            }
         }

         boolean centred = this.centre(mc, p, t);
         Vec3d aim = new Vec3d(q.getX() + 0.5, below ? q.getY() + 1.0 : q.getY(), q.getZ() + 0.5);
         float[] a = Placement.angles(p.getEyePos(), aim);
         this.look.lookAt(p, p.getYaw(), below ? Math.max(80.0F, a[1]) : Math.min(-70.0F, a[1]));
         if (!centred && below) {
            this.cancelBreaking(mc);
         } else {
            this.mine(mc, p, q);
         }

         if (this.breaking == null && ++this.digTicks > 140) {
            this.advance();
         }
      }
   }

   private boolean centre(MinecraftClient mc, ClientPlayerEntity p, BlockPos t) {
      double dx = t.getX() + 0.5 - p.getX();
      double dz = t.getZ() + 0.5 - p.getZ();
      boolean move = Math.hypot(dx, dz) > 0.2;
      boolean[] k = shuffleKeys(p, dx, dz);
      this.setKeys(mc, move && k[0], move && k[1], move && k[2], move && k[3], false);
      return !move;
   }

   private void stepTick(MinecraftClient mc, ClientPlayerEntity p, ClientWorld world, AutoAreaMineModule.Step s, List<BlockPos> dig, int dx, int dz, int fy) {
      BlockPos t = s.feet();
      int rise = t.getY() - fy;
      if (rise >= 2) {
         this.pillarTick(mc, p, world);
      } else {
         this.pillarBase = Integer.MIN_VALUE;
         float yaw = dx > 0 ? -90.0F : (dx < 0 ? 90.0F : (dz > 0 ? 0.0F : 180.0F));
         boolean facing = Math.abs(HumanLook.wrap(yaw - p.getYaw())) < 20.0F;
         double ox = t.getX() + 0.5 - p.getX();
         double oz = t.getZ() + 0.5 - p.getZ();
         double along = ox * dx + oz * dz;
         double side = dx != 0 ? oz : ox;
         boolean left = false;
         boolean right = false;
         if (Math.abs(side) > 0.12) {
            boolean[] k = shuffleKeys(p, dx != 0 ? 0.0 : ox, dx != 0 ? oz : 0.0);
            left = k[2];
            right = k[3];
         }

         boolean edge = Pathfinder.passable(world, t.add(dx, -1, dz)) && Pathfinder.passable(world, t.add(dx, -2, dz));
         BlockPos floor = t.down();
         boolean floorMissing = Pathfinder.passable(world, floor);
         BlockPos f = feet(p);
         if (!dig.isEmpty()) {
            BlockPos q = dig.get(0);
            Vec3d eye = p.getEyePos();
            boolean own = q.getX() == f.getX() && q.getZ() == f.getZ();
            boolean ahead = q.getX() == t.getX() && q.getZ() == t.getZ();
            Vec3d aimAt;
            boolean squareOn;
            if (own) {
               aimAt = new Vec3d(q.getX() + 0.5, q.getY() > fy ? q.getY() : q.getY() + 1.0, q.getZ() + 0.5);
               squareOn = true;
            } else if (ahead && this.digTicks <= 40) {
               aimAt = new Vec3d(q.getX() + 0.5 - dx * 0.5, q.getY() + 0.5, q.getZ() + 0.5 - dz * 0.5);
               squareOn = true;
            } else {
               Vec3d vf = visibleFace(world, p, eye, q);
               aimAt = vf != null ? vf : Vec3d.ofCenter(q);
               squareOn = false;
            }

            float[] a = Placement.angles(eye, aimAt);
            this.look.lookAt(p, squareOn ? yaw : a[0], a[1]);
            this.setKeys(mc, facing && ahead && !floorMissing && along > -0.2, false, left, right, edge || floorMissing);
            if (facing || !squareOn) {
               this.mine(mc, p, q);
            }

            if (this.breaking == null && ++this.digTicks > 140) {
               this.advance();
            }
         } else {
            this.cancelBreaking(mc);
            if (floorMissing) {
               Box body = p.getBoundingBox();

               for (int k = 0; k < 3; k++) {
                  BlockPos c = floor.down(k);
                  if (body.intersects(new Box(c.getX(), c.getY(), c.getZ(), c.getX() + 1.0, c.getY() + 1.0, c.getZ() + 1.0))) {
                     boolean[] k2 = shuffleKeys(p, -dx, -dz);
                     this.setKeys(mc, k2[0], k2[1], k2[2], k2[3], true);
                     this.look.lookAt(p, yaw, 60.0F);
                     this.status = "Stepping back to fill a hole…";
                     return;
                  }
               }

               this.setKeys(mc, false, false, false, false, true);
               if (++this.stuckTicks > 200) {
                  this.stopHere(
                     mc,
                     "Can't get a block into the hole at "
                        + floor.getX()
                        + " "
                        + floor.getY()
                        + " "
                        + floor.getZ()
                        + ". Fill it, then turn it on again: it carries on from here."
                  );
               } else if (this.fillHole(mc, p, world, floor)) {
                  this.status = "Filling a hole in the floor…";
               } else {
                  this.stopHere(
                     mc,
                     "Hole in the floor at "
                        + floor.getX()
                        + " "
                        + floor.getY()
                        + " "
                        + floor.getZ()
                        + " and no blocks to fill it (cobblestone, deepslate, dirt…). Grab some and turn it on again: it carries on from here."
                  );
               }
            } else if (++this.fallTicks < 50 && fallingInto(world, t, s.top())) {
               this.setKeys(mc, false, false, left, right, edge);
               this.status = "Waiting for the gravel to drop…";
            } else {
               this.look.lookAt(p, yaw, rise > 0 ? -5.0F : 8.0F);
               this.setKeys(mc, facing && along > -0.2, false, left, right, edge);
               if (rise == 1 && facing && along < 1.4) {
                  mc.options.jumpKey.setPressed(true);
               }

               if (along < 0.3 && Math.abs(side) < 0.45 && fy == t.getY()) {
                  this.advance();
               } else {
                  if (++this.stuckTicks > 50) {
                     this.stuckTicks = 0;
                     this.path = null;
                     if (!this.walkTo(mc, p, world, t, t.getY() - 1, t.getY() + 1)) {
                        this.advance();
                     }
                  }
               }
            }
         }
      }
   }

   private List<BlockPos> toDig(ClientWorld world, AutoAreaMineModule.Step s, int dx, int dz) {
      List<BlockPos> out = new ArrayList<>();
      if (s.extra() != null && world.isChunkLoaded(s.extra()) && needsMining(world, s.extra())) {
         out.add(s.extra());
      }

      BlockPos t = s.feet();
      List<BlockPos> col = new ArrayList<>();

      for (int y = s.top(); y >= t.getY(); y--) {
         BlockPos q = new BlockPos(t.getX(), y, t.getZ());
         if (world.isChunkLoaded(q) && needsMining(world, q)) {
            col.add(q);
         }
      }

      if (this.drill.get() && col.size() > 1 && s.lane() > 0) {
         int mid = t.getY() + 1;
         col.sort(Comparator.comparingInt(qx -> Math.abs(qx.getY() - mid)));
      }

      out.addAll(col);
      if (this.drill.get() && s.lane() > 0 && (dx != 0 || dz != 0)) {
         int px = dz != 0 ? 1 : 0;
         int pz = dx != 0 ? 1 : 0;

         for (int side = -1; side <= 1; side += 2) {
            for (int yx = s.top(); yx >= t.getY(); yx--) {
               BlockPos q = new BlockPos(t.getX() + px * side, yx, t.getZ() + pz * side);
               if (this.inBox(q) && world.isChunkLoaded(q) && needsMining(world, q)) {
                  out.add(q);
               }
            }
         }
      }

      return out;
   }

   private boolean inBox(BlockPos q) {
      return this.boxMin != null
         && q.getX() >= this.boxMin.getX()
         && q.getX() <= this.boxMax.getX()
         && q.getY() >= this.boxMin.getY()
         && q.getY() <= this.boxMax.getY()
         && q.getZ() >= this.boxMin.getZ()
         && q.getZ() <= this.boxMax.getZ();
   }

   private static Vec3d visibleFace(ClientWorld world, ClientPlayerEntity p, Vec3d eye, BlockPos pos) {
      Vec3d best = null;
      double bestD = Double.MAX_VALUE;

      for (Direction d : Direction.values()) {
         Vec3d f = new Vec3d(pos.getX() + 0.5 + d.getOffsetX() * 0.5, pos.getY() + 0.5 + d.getOffsetY() * 0.5, pos.getZ() + 0.5 + d.getOffsetZ() * 0.5);
         Vec3d to = f.subtract(eye);
         if (!(to.x * d.getOffsetX() + to.y * d.getOffsetY() + to.z * d.getOffsetZ() >= -0.02)) {
            double dist = to.length();
            if (!(dist >= 4.4) && !(dist >= bestD)) {
               BlockHitResult r = world.raycast(new RaycastContext(eye, f.add(to.normalize().multiply(0.1)), ShapeType.OUTLINE, FluidHandling.NONE, p));
               if (r.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK && r.getBlockPos().equals(pos)) {
                  bestD = dist;
                  best = f;
               }
            }
         }
      }

      return best;
   }

   private static boolean fallingInto(ClientWorld world, BlockPos t, int top) {
      if (world.getBlockState(new BlockPos(t.getX(), top + 1, t.getZ())).getBlock() instanceof FallingBlock
         && top + 1 > t.getY() + 1
         && Pathfinder.passable(world, new BlockPos(t.getX(), top, t.getZ()))) {
         return true;
      } else {
         Box box = new Box(t.getX(), t.getY(), t.getZ(), t.getX() + 1.0, top + 24.0, t.getZ() + 1.0);
         return !world.getEntitiesByClass(FallingBlockEntity.class, box, e -> true).isEmpty();
      }
   }

   private void cleanupTick(MinecraftClient mc, ClientPlayerEntity p, ClientWorld world) {
      long now = System.currentTimeMillis();
      if (this.leftovers == null || now - this.leftoversAt > 1500L) {
         this.leftovers = new ArrayList<>();
         this.leftoversAt = now;

         for (int y = this.boxMax.getY(); y >= this.boxMin.getY() && this.leftovers.size() < 4000; y--) {
            for (int x = this.boxMin.getX(); x <= this.boxMax.getX(); x++) {
               for (int z = this.boxMin.getZ(); z <= this.boxMax.getZ(); z++) {
                  BlockPos q = new BlockPos(x, y, z);
                  if (world.isChunkLoaded(q) && needsMining(world, q) && !this.gaveUp.contains(q.asLong())) {
                     this.leftovers.add(q);
                  }
               }
            }
         }
      }

      this.leftovers.removeIf(q -> !needsMining(world, q) || this.gaveUp.contains(q.asLong()));
      if (this.leftovers.isEmpty()) {
         this.cancelBreaking(mc);
         this.stopKeys(mc);
         int left = this.gaveUp.size();
         this.message(
            mc,
            "Done: the area ("
               + this.size()
               + ") is mined out"
               + (left > 0 ? ", except " + left + " block" + (left == 1 ? "" : "s") + " next to lava or out of reach." : ".")
         );
         this.resetRun();
         this.boxMin = this.boxMax = null;
         this.turnOff();
      } else {
         this.status = "Clearing what's left: " + this.leftovers.size() + " block" + (this.leftovers.size() == 1 ? "" : "s");
         BlockPos head = feet(p).up();
         if (needsMining(world, head)) {
            this.stopKeys(mc);
            this.look.lookAt(p, p.getYaw(), -50.0F);
            this.mine(mc, p, head);
         } else if (p.isOnGround()) {
            Vec3d eye = p.getEyePos();
            BlockPos best = null;
            Vec3d bestFace = null;
            double bestScore = Double.MAX_VALUE;

            for (BlockPos q : this.leftovers) {
               double d = eye.distanceTo(Vec3d.ofCenter(q));
               if (!(d > 5.2)) {
                  Vec3d face = visibleFace(world, p, eye, q);
                  if (face != null) {
                     double score = -q.getY() * 10.0 + d;
                     if (score < bestScore) {
                        bestScore = score;
                        best = q;
                        bestFace = face;
                     }
                  }
               }
            }

            if (best == null) {
               this.cancelBreaking(mc);
               BlockPos goal = null;
               double bestD = Double.MAX_VALUE;

               for (BlockPos qx : this.leftovers) {
                  double d = qx.getSquaredDistanceFromCenter(p.getX(), p.getY(), p.getZ());
                  if (d < bestD) {
                     bestD = d;
                     goal = qx;
                  }
               }

               BlockPos g = goal;
               boolean going = this.walkPath(mc, p, world, g, n -> {
                  if (!n.equals(g) && !n.up().equals(g)) {
                     Vec3d e = new Vec3d(n.getX() + 0.5, n.getY() + 1.62, n.getZ() + 0.5);
                     return e.distanceTo(Vec3d.ofCenter(g)) <= 4.3 && visibleFace(world, p, e, g) != null;
                  } else {
                     return false;
                  }
               });
               if (!going) {
                  this.gaveUp.add(g.asLong());
               } else if (this.path == null && ++this.cleanTicks > 60) {
                  this.gaveUp.add(g.asLong());
                  this.cleanTicks = 0;
               }
            } else if (!lavaAt(world, best) && !nearLava(world, best)) {
               this.path = null;
               this.stopKeys(mc);
               float[] a = Placement.angles(eye, bestFace);
               this.look.lookAt(p, a[0], a[1]);
               if (!best.equals(this.cleanTarget)) {
                  this.cleanTarget = best;
                  this.cleanTicks = 0;
               }

               this.mine(mc, p, best);
               if (this.breaking == null && ++this.cleanTicks > 80) {
                  this.gaveUp.add(best.asLong());
                  this.cleanTicks = 0;
               }
            } else {
               this.gaveUp.add(best.asLong());
            }
         }
      }
   }

   private void stopHere(MinecraftClient mc, String why) {
      this.cancelBreaking(mc);
      this.stopKeys(mc);
      this.message(mc, why);
      this.turnOff();
   }

   private void turnOff() {
      if (this.isEnabled()) {
         NexonClient.moduleManager.setEnabled(this, false);
      }
   }

   private static boolean isFiller(ItemStack s) {
      return !s.isEmpty() && s.getItem() instanceof BlockItem bi && FILLERS.contains(Pathfinder.id(bi.getBlock()));
   }

   private int fillerSlot(MinecraftClient mc, ClientPlayerEntity p) {
      PlayerInventory inv = p.getInventory();

      for (int i = 0; i < 9; i++) {
         if (isFiller(inv.getStack(i))) {
            return i;
         }
      }

      for (int ix = 9; ix < 36; ix++) {
         if (isFiller(inv.getStack(ix))) {
            if (this.swapDelay == 0) {
               this.swapToHotbar(mc, p, ix);
            }

            return -2;
         }
      }

      return -1;
   }

   private void swapToHotbar(MinecraftClient mc, ClientPlayerEntity p, int i) {
      PlayerInventory inv = p.getInventory();
      int target = -1;

      for (int h = 0; h < 9 && target < 0; h++) {
         if (inv.getStack(h).isEmpty()) {
            target = h;
         }
      }

      for (int hx = 8; hx >= 0 && target < 0; hx--) {
         ItemStack st = inv.getStack(hx);
         if (hx != inv.getSelectedSlot() && !st.isDamageable() && !isFiller(st)) {
            target = hx;
         }
      }

      if (target < 0) {
         target = inv.getSelectedSlot() == 8 ? 7 : 8;
      }

      mc.interactionManager.clickSlot(p.playerScreenHandler.syncId, i, target, SlotActionType.SWAP, p);
      this.swapDelay = 8;
      this.switchDelay = 3;
   }

   private boolean fillHole(MinecraftClient mc, ClientPlayerEntity p, ClientWorld world, BlockPos h) {
      int slot = this.fillerSlot(mc, p);
      if (slot == -2) {
         return true;
      } else if (slot < 0) {
         return false;
      } else {
         PlayerInventory inv = p.getInventory();
         ItemStack stack = inv.getStack(slot);
         BlockState any = Blocks.STONE.getDefaultState();
         Vec3d eye = p.getEyePos();

         for (int k = 0; k < 3; k++) {
            BlockPos c = h.down(k);
            if (!world.getBlockState(c).isReplaceable()) {
               break;
            }

            Placement.Choice ch = Placement.choose(Placement.options(p, world, c, any, stack), world, c, eye, 4.5);
            if (ch != null) {
               float[] a = Placement.angles(eye, ch.hit());
               this.look.lookAt(p, a[0], a[1]);
               if (inv.getSelectedSlot() != slot) {
                  inv.setSelectedSlot(slot);
                  this.switchDelay = 2;
                  return true;
               }

               if (this.placeDelay <= 0 && this.switchDelay <= 0) {
                  HitResult r = p.raycast(4.5, 1.0F, false);
                  if (r instanceof BlockHitResult bh
                     && r.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK
                     && bh.getBlockPos().equals(ch.option().neighbour())
                     && bh.getSide() == ch.option().side()) {
                     mc.interactionManager.interactBlock(p, Hand.MAIN_HAND, bh);
                     p.swingHand(Hand.MAIN_HAND);
                     this.placeDelay = 4;
                     this.stuckTicks = 0;
                  }

                  return true;
               }

               return true;
            }
         }

         return false;
      }
   }

   private void pillarTick(MinecraftClient mc, ClientPlayerEntity p, ClientWorld world) {
      int slot = this.fillerSlot(mc, p);
      if (slot != -2) {
         if (slot < 0) {
            this.stopHere(mc, "Fell into a hole and have no blocks to climb out with (cobblestone, deepslate, dirt…).");
         } else {
            this.status = "Climbing back up…";
            BlockPos f = feet(p);
            BlockPos above = f.up(2);
            if (needsMining(world, above)) {
               this.centre(mc, p, f);
               this.look.lookAt(p, p.getYaw(), -85.0F);
               this.mine(mc, p, above);
            } else {
               this.cancelBreaking(mc);
               PlayerInventory inv = p.getInventory();
               if (inv.getSelectedSlot() != slot) {
                  inv.setSelectedSlot(slot);
                  this.switchDelay = 2;
               } else {
                  this.look.lookAt(p, p.getYaw(), 90.0F);
                  boolean centred = this.centre(mc, p, f);
                  if (centred && p.getPitch() > 80.0F && this.switchDelay == 0) {
                     this.pillarBase = feetY(p);
                     mc.options.jumpKey.setPressed(true);
                  }
               }
            }
         }
      }
   }

   private void pillarAir(MinecraftClient mc, ClientPlayerEntity p, ClientWorld world) {
      this.status = "Climbing back up…";
      this.setKeys(mc, false, false, false, false, false);
      this.look.lookAt(p, p.getYaw(), 90.0F);
      BlockPos base = new BlockPos((int)Math.floor(p.getX()), this.pillarBase, (int)Math.floor(p.getZ()));
      if (!(p.getY() < this.pillarBase + 1.0) && world.getBlockState(base).isReplaceable() && this.placeDelay <= 0) {
         HitResult r = p.raycast(4.5, 1.0F, false);
         if (r instanceof BlockHitResult bh
            && r.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK
            && bh.getBlockPos().equals(base.down())
            && bh.getSide() == Direction.UP) {
            mc.interactionManager.interactBlock(p, Hand.MAIN_HAND, bh);
            p.swingHand(Hand.MAIN_HAND);
            this.placeDelay = 3;
         }
      }
   }

   private static boolean needsMining(ClientWorld world, BlockPos pos) {
      BlockState s = world.getBlockState(pos);
      if (!s.isAir() && !(s.getBlock() instanceof FluidBlock)) {
         return s.getHardness(world, pos) < 0.0F ? false : !s.getOutlineShape(world, pos).isEmpty();
      } else {
         return false;
      }
   }

   private static boolean lavaAt(ClientWorld world, BlockPos q) {
      return Pathfinder.id(world.getBlockState(q).getBlock()).equals("lava");
   }

   private static boolean nearLava(ClientWorld world, BlockPos q) {
      for (Direction d : Direction.values()) {
         if (lavaAt(world, q.offset(d))) {
            return true;
         }
      }

      return false;
   }

   private void mine(MinecraftClient mc, ClientPlayerEntity p, BlockPos pos) {
      if (pos.equals(this.breaking) || this.switchDelay <= 0 && !this.pickTool(mc, p, mc.world.getBlockState(pos))) {
         HitResult r = p.raycast(4.5, 1.0F, false);
         if (r instanceof BlockHitResult bh && r.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK && bh.getBlockPos().equals(pos)) {
            BotDig.dig(mc, pos, bh.getSide());
            this.breaking = pos;
         } else {
            this.cancelBreaking(mc);
         }
      }
   }

   private void cancelBreaking(MinecraftClient mc) {
      if (this.breaking != null && mc.interactionManager != null) {
         BotDig.stop(mc);
         this.breaking = null;
      }
   }

   private boolean pickTool(MinecraftClient mc, ClientPlayerEntity p, BlockState s) {
      PlayerInventory inv = p.getInventory();
      int cur = inv.getSelectedSlot();
      int best = cur;
      float bestSpeed = inv.getStack(cur).getMiningSpeedMultiplier(s);

      for (int i = 0; i < 9; i++) {
         float speed = inv.getStack(i).getMiningSpeedMultiplier(s);
         if (speed > bestSpeed + 0.01F) {
            bestSpeed = speed;
            best = i;
         }
      }

      if (this.swapDelay == 0) {
         int bi = -1;
         float bs = bestSpeed;

         for (int ix = 9; ix < 36; ix++) {
            float speed = inv.getStack(ix).getMiningSpeedMultiplier(s);
            if (speed > bs * 1.5F && speed > bs + 1.0F) {
               bs = speed;
               bi = ix;
            }
         }

         if (bi >= 0) {
            this.swapToHotbar(mc, p, bi);
            return true;
         }
      }

      if (best == cur) {
         return false;
      } else {
         inv.setSelectedSlot(best);
         this.switchDelay = 2;
         return true;
      }
   }

   private boolean walkTo(MinecraftClient mc, ClientPlayerEntity p, ClientWorld world, BlockPos goal, int yMin, int yMax) {
      int gx = goal.getX();
      int gz = goal.getZ();
      return this.walkPath(mc, p, world, goal, n -> n.getX() == gx && n.getZ() == gz && n.getY() >= yMin && n.getY() <= yMax);
   }

   private boolean walkPath(MinecraftClient mc, ClientPlayerEntity p, ClientWorld world, BlockPos goal, Predicate<BlockPos> ok) {
      if (this.path == null || !goal.equals(this.pathGoal)) {
         this.pathGoal = goal;
         Pathfinder.maxDrop = 2;
         Pathfinder.stayOn = null;
         this.path = Pathfinder.find(world, feet(p), ok, nx -> Math.sqrt(nx.getSquaredDistance(goal)), Set.of(), 6000);
         if (this.path == null || this.path.isEmpty()) {
            this.path = null;
            return false;
         }

         this.pathIndex = this.path.size() > 1 ? 1 : 0;
      }

      while (this.pathIndex < this.path.size() - 1) {
         BlockPos n = this.path.get(this.pathIndex);
         if (!(Math.hypot(n.getX() + 0.5 - p.getX(), n.getZ() + 0.5 - p.getZ()) < 0.5)) {
            break;
         }

         this.pathIndex++;
      }

      BlockPos n = this.path.get(this.pathIndex);
      boolean last = this.pathIndex == this.path.size() - 1;
      double dx = n.getX() + 0.5 - p.getX();
      double dz = n.getZ() + 0.5 - p.getZ();
      double dist = Math.hypot(dx, dz);
      if (last && dist < 0.25) {
         this.stopKeys(mc);
         this.path = null;
         return true;
      } else {
         boolean up = n.getY() > feetY(p) && p.isOnGround();
         if (dist > 0.9) {
            float yaw = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
            this.look.steer(p, yaw, 10.0F);
            this.setKeys(mc, Math.abs(HumanLook.wrap(yaw - p.getYaw())) < 50.0F, false, false, false, false);
         } else {
            boolean[] k = shuffleKeys(p, dx, dz);
            this.setKeys(mc, k[0], k[1], k[2], k[3], false);
         }

         mc.options.jumpKey.setPressed(up && dist < 1.6 || this.unstick(p));
         return true;
      }
   }

   private boolean unstick(ClientPlayerEntity p) {
      Vec3d v = p.getVelocity();
      if (p.isOnGround() && v.x * v.x + v.z * v.z < 9.0E-4) {
         if (++this.idleTicks >= 6) {
            this.idleTicks = 0;
            return true;
         }
      } else {
         this.idleTicks = 0;
      }

      return false;
   }

   private static boolean[] shuffleKeys(ClientPlayerEntity p, double dx, double dz) {
      double len = Math.hypot(dx, dz);
      if (len < 0.05) {
         return new boolean[4];
      } else {
         double r = Math.toRadians(p.getYaw());
         double sin = Math.sin(r);
         double cos = Math.cos(r);
         double f = (-dx * sin + dz * cos) / len;
         double s = (dx * cos + dz * sin) / len;
         return new boolean[]{f > 0.38, f < -0.38, s > 0.38, s < -0.38};
      }
   }

   private static int feetY(ClientPlayerEntity p) {
      return (int)Math.floor(p.getY() + 0.01);
   }

   private static BlockPos feet(ClientPlayerEntity p) {
      return new BlockPos((int)Math.floor(p.getX()), feetY(p), (int)Math.floor(p.getZ()));
   }

   private void setKeys(MinecraftClient mc, boolean forward, boolean back, boolean left, boolean right, boolean sneak) {
      GameOptions o = mc.options;
      o.forwardKey.setPressed(forward);
      o.backKey.setPressed(back);
      o.leftKey.setPressed(left);
      o.rightKey.setPressed(right);
      o.jumpKey.setPressed(false);
      o.sneakKey.setPressed(sneak);
      this.holdingKeys = true;
   }

   private void stopKeys(MinecraftClient mc) {
      if (this.holdingKeys && mc.options != null) {
         GameOptions o = mc.options;
         o.forwardKey.setPressed(false);
         o.backKey.setPressed(false);
         o.leftKey.setPressed(false);
         o.rightKey.setPressed(false);
         o.jumpKey.setPressed(false);
         o.sneakKey.setPressed(false);
         this.holdingKeys = false;
      }
   }

   private void startCam(ClientPlayerEntity p) {
      if (BuildCamera.takenBy(this)) {
         this.camStarted = false;
      } else {
         BuildCamera.begin(this, p, true);
         this.camStarted = true;
      }
   }

   private void endCam(ClientPlayerEntity p) {
      if (this.camStarted) {
         BuildCamera.end(this, p);
         this.camStarted = false;
      }
   }

   private void message(MinecraftClient mc, String text) {
      this.status = text;
      if (mc.player != null) {
         mc.player.sendMessage(Text.literal("§8[§fNexon§8] §7" + text), false);
      }
   }

   private void render(WorldRenderContext context) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null) {
         boolean picking = this.selecting && this.selA != null && this.selB != null;
         int[] b;
         if (picking) {
            b = this.selBox();
         } else {
            if (this.boxMin == null) {
               return;
            }

            b = new int[]{this.boxMin.getX(), this.boxMin.getY(), this.boxMin.getZ(), this.boxMax.getX(), this.boxMax.getY(), this.boxMax.getZ()};
         }

         Matrix4f m = Esp3D.matrix(context);
         double x1 = b[0];
         double y1 = b[1];
         double z1 = b[2];
         double x2 = b[3] + 1.0;
         double y2 = b[4] + 1.0;
         double z2 = b[5] + 1.0;
         float pulse = 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 380.0);
         int col = picking ? -10827521 : (this.isEnabled() ? -12131429 : -7358209);
         VertexConsumer quads = Esp3D.quads(context);
         EspBoxRenderer.fill(quads, m, x1, y1, z1, x2, y2, z2, Colors.withAlpha(col, picking ? 0.09F + 0.05F * pulse : 0.06F));
         VertexConsumer lines = Esp3D.lines(context);
         EspBoxRenderer.outline(lines, m, x1, y1, z1, x2, y2, z2, Colors.withAlpha(col, picking ? 0.75F + 0.25F * pulse : 0.8F), 2.4F);
         VertexConsumer soft = Esp3D.softLines(context);
         int gw = b[3] - b[0] + 1;
         int gl = b[5] - b[2] + 1;
         if (gw <= 96 && gl <= 96) {
            int grid = Colors.withAlpha(col, 0.28F);
            double gy = y2 + 0.01;

            for (int i = 1; i < gw; i++) {
               EspBoxRenderer.tracer(soft, m, x1 + i, gy, z1, x1 + i, gy, z2, grid, 1.0F);
            }

            for (int i = 1; i < gl; i++) {
               EspBoxRenderer.tracer(soft, m, x1, gy, z1 + i, x2, gy, z1 + i, grid, 1.0F);
            }
         }

         if (picking) {
            for (BlockPos c : new BlockPos[]{this.selA, this.selB}) {
               EspBoxRenderer.outline(lines, m, c.getX() - 0.02, c.getY() - 0.02, c.getZ() - 0.02, c.getX() + 1.02, c.getY() + 1.02, c.getZ() + 1.02, -1, 2.6F);
            }
         }

         if (picking || !this.isEnabled()) {
            Text big = Ui.bold(gw + " x " + gl + "  ·  " + (b[4] - b[1] + 1) + " deep");
            Text small = Ui.t(picking ? "Scroll: depth  ·  " + Guide.key(this.cornerKey) + ": confirm" : "Turn on Auto Area Mine to start");
            WorldLabel.draw(context, (x1 + x2) / 2.0, y2 + 1.6, (z1 + z2) / 2.0, big, small, col | 0xFF000000, -4670526, -1206906346, 0.9F, true);
         }

         if (this.isEnabled() && this.breaking != null) {
            BlockPos q = this.breaking;
            EspBoxRenderer.outline(lines, m, q.getX(), q.getY(), q.getZ(), q.getX() + 1.0, q.getY() + 1.0, q.getZ() + 1.0, -855638017, 1.6F);
         }
      }
   }

   private void renderHud(DrawContext ctx, RenderTickCounter tick) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && !mc.options.hudHidden) {
         String k = Guide.key(this.cornerKey);
         String text;
         if (this.selecting) {
            text = "Look at the far corner  ·  Scroll: " + this.selDepth + " deep  ·  " + k + ": confirm  ·  Crouch + " + k + ": cancel";
         } else {
            if (!this.isEnabled() || this.boxMin == null || this.status.isEmpty()) {
               return;
            }

            text = "Auto Area Mine  ·  " + this.status;
         }

         HudStyle.frame();
         Text t = Ui.t(text);
         float s = 0.85F;
         float w = Ui.width(t, s) + 16.0F;
         float h = 16.0F;
         float x = (ctx.getScaledWindowWidth() - w) / 2.0F;
         float y = ctx.getScaledWindowHeight() - 64.0F;
         HudStyle.glass(ctx, x, y, w, h, 5.0F, 0.62F, true);
         Ui.text(ctx, t, x + 8.0F, y + (h - 8.0F * s) / 2.0F, s, -855308);
      }
   }

   private static enum Phase {
      START,
      RUN,
      CLEANUP;
   }

   private record Step(BlockPos feet, int top, int lane, int layer, BlockPos extra) {
   }
}
