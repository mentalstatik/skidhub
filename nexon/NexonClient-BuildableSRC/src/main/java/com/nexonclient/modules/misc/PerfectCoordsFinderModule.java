package com.nexonclient.modules.misc;

import com.nexonclient.NexonClient;
import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ButtonSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.modules.StringSetting;
import com.nexonclient.schematic.Pathfinder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class PerfectCoordsFinderModule extends Module {
   private static final String[] REGIONS = new String[]{"EU West", "EU Central", "NA East", "NA West", "Asia", "Oceania", "Custom"};
   public final ModeSetting region = this.addSetting(
      new ModeSetting("Region", "Where each /rtp sends you. A bare /rtp keeps you in the region you're in, so the region is always given.", REGIONS, "EU West")
   );
   public final StringSetting customCommand = this.addSetting(
      new StringSetting("Custom command", "The command to run when Region is Custom, without the slash.", "rtp eu west")
   );
   public final SliderSetting delay = this.addSetting(
      new SliderSetting("RTP delay", "Seconds between one /rtp and the next. Set it to the server's cooldown or more.", 3.0F, 120.0F, 15.0F, 1.0F, " s")
   );
   public final SliderSetting target = this.addSetting(
      new SliderSetting(
         "Target", "How far out both X and Z must be, in any direction (200000 = 200k by 200k).", 10000.0F, 1000000.0F, 200000.0F, 5000.0F, " blocks"
      )
   );
   public final SliderSetting margin = this.addSetting(
      new SliderSetting("Near margin", "How far short of the target still counts as near it.", 0.0F, 50000.0F, 10000.0F, 1000.0F, " blocks")
   );
   public final ModeSetting lookFor = this.addSetting(
      new ModeSetting(
         "Looking for",
         "Destroyed land: lots of digging and player blocks (where bases usually are). Untouched land: nobody's been there.",
         new String[]{"Destroyed land", "Untouched land"},
         "Destroyed land"
      )
   );
   public final SliderSetting destroyedMin = this.addSetting(new SliderSetting("Destroyed at least", 5.0F, 100.0F, 40.0F, 5.0F, "%"));
   public final SliderSetting untouchedMax = this.addSetting(new SliderSetting("Destroyed at most", 0.0F, 50.0F, 10.0F, 1.0F, "%"));
   public final SliderSetting radius = this.addSetting(
      new SliderSetting("Check radius", "Chunks around you that are checked for destroyed land.", 1.0F, 6.0F, 3.0F, 1.0F, " chunks")
   );
   public final StringSetting excluded = this.addSetting(
      new StringSetting(
         "Excluded chunks", "Places to skip, as block coords: 200000 -150000; 210k 199k. The chunk each is in (and Exclude radius around it) is skipped.", ""
      )
   );
   public final SliderSetting excludeRadius = this.addSetting(new SliderSetting("Exclude radius", 0.0F, 32.0F, 4.0F, 1.0F, " chunks"));
   public final ButtonSetting excludeHere = this.addSetting(
      new ButtonSetting("Exclude this chunk", "Adds where you are now to Excluded chunks.", this::excludeHere)
   );
   public final BooleanSetting skipChecked = this.addSetting(
      new BooleanSetting("Skip checked spots", "Don't check a spot again if you land on one already checked this session.", true)
   );
   public final SliderSetting maxTries = this.addSetting(new SliderSetting("Max tries", 1.0F, 500.0F, 100.0F, 1.0F));
   public final BooleanSetting sound = this.addSetting(new BooleanSetting("Sound on find", true));
   public final ButtonSetting forget = this.addSetting(new ButtonSetting("Forget checked spots", "Lets spots checked this session be checked again.", () -> {
      this.checked.clear();
      chat("Forgot the checked spots.");
   }));
   private static final Pattern NUMBER = Pattern.compile("-?\\d+(?:\\.\\d+)?k?", 2);
   private static final Map<Block, Double> WEIGHTS = new HashMap<>();
   private static Block bell;
   private PerfectCoordsFinderModule.Step step = PerfectCoordsFinderModule.Step.RTP;
   private long nextRtpAt;
   private long stepAt;
   private double fromX;
   private double fromZ;
   private int tries;
   private final Set<Long> checked = new HashSet<>();
   private final List<Long> todo = new ArrayList<>();
   private int looked;
   private int holes;
   private int pits;
   private double blocks;
   private boolean village;
   private int ticks;

   public PerfectCoordsFinderModule() {
      super(
         "Perfect Coords Finder",
         "DONUT",
         "Keeps doing /rtp for your region until you land at or near 200k by 200k, then checks how destroyed the land is, and stops when a spot fits."
      );
      this.customCommand.visibleWhen(() -> this.region.is("Custom"));
      this.destroyedMin.visibleWhen(() -> this.lookFor.is("Destroyed land"));
      this.untouchedMax.visibleWhen(() -> this.lookFor.is("Untouched land"));
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   @Override
   protected void onEnable() {
      this.step = PerfectCoordsFinderModule.Step.RTP;
      this.tries = 0;
      this.nextRtpAt = 0L;
   }

   @Override
   protected void onDisable() {
      this.todo.clear();
   }

   private String command() {
      if (this.region.is("Custom")) {
         String c = this.customCommand.get().trim();
         return c.startsWith("/") ? c.substring(1) : c;
      } else {
         return "rtp " + this.region.get().toLowerCase(Locale.ROOT);
      }
   }

   private void tick(MinecraftClient mc) {
      this.excludeHere.poll();
      this.forget.poll();
      ClientPlayerEntity p = mc.player;
      if (this.isEnabled() && p != null && mc.world != null && mc.getNetworkHandler() != null) {
         long now = System.currentTimeMillis();
         this.ticks++;
         switch (this.step) {
            case RTP:
               if (now < this.nextRtpAt) {
                  if (this.ticks % 10 == 0) {
                     status(p, "next /rtp in " + (int)Math.ceil((this.nextRtpAt - now) / 1000.0) + " s");
                  }

                  return;
               }

               if (this.tries >= this.maxTries.getInt()) {
                  chat("No spot fit after §f" + this.tries + "§7 tries. Stopped.");
                  this.setEnabled(false);
                  return;
               }

               this.tries++;
               mc.getNetworkHandler().sendChatCommand(this.command());
               this.fromX = p.getX();
               this.fromZ = p.getZ();
               this.nextRtpAt = now + (long)(this.delay.getFloat() * 1000.0F);
               this.go(PerfectCoordsFinderModule.Step.TELEPORTING, now);
               status(p, "/" + this.command() + " (try " + this.tries + ")");
               break;
            case TELEPORTING:
               double dx = p.getX() - this.fromX;
               double dz = p.getZ() - this.fromZ;
               if (dx * dx + dz * dz > 65536.0) {
                  this.go(PerfectCoordsFinderModule.Step.SETTLING, now);
               } else if (now - this.stepAt > Math.max(20000L, (long)(this.delay.getFloat() * 1000.0F))) {
                  status(p, "the /rtp didn't move you, trying again");
                  this.go(PerfectCoordsFinderModule.Step.RTP, now);
               } else if (this.ticks % 10 == 0) {
                  status(p, "waiting for the teleport (stand still)");
               }
               break;
            case SETTLING:
               if (now - this.stepAt < 2500L) {
                  return;
               }

               this.landed(mc, p, now);
               break;
            case SCANNING:
               this.scan(mc, p, now);
         }
      }
   }

   private void go(PerfectCoordsFinderModule.Step s, long now) {
      this.step = s;
      this.stepAt = now;
   }

   private void landed(MinecraftClient mc, ClientPlayerEntity p, long now) {
      int x = (int)Math.floor(p.getX());
      int z = (int)Math.floor(p.getZ());
      String at = String.format(Locale.ROOT, "%,d, %,d", x, z);
      double need = this.target.getFloat() - this.margin.getFloat();
      if (!(Math.abs(x) < need) && !(Math.abs(z) < need)) {
         int cx = x >> 4;
         int cz = z >> 4;
         if (this.isExcluded(cx, cz)) {
            status(p, at + ": excluded");
            this.go(PerfectCoordsFinderModule.Step.RTP, now);
         } else {
            if (this.skipChecked.get()) {
               for (long k : this.checked) {
                  if (Math.max(Math.abs(ChunkPos.getPackedX(k) - cx), Math.abs(ChunkPos.getPackedZ(k) - cz)) <= this.radius.getInt()) {
                     status(p, at + ": already checked");
                     this.go(PerfectCoordsFinderModule.Step.RTP, now);
                     return;
                  }
               }
            }

            this.todo.clear();
            int r = this.radius.getInt();

            for (int dx = -r; dx <= r; dx++) {
               for (int dz = -r; dz <= r; dz++) {
                  this.todo.add(ChunkPos.toLong(cx + dx, cz + dz));
               }
            }

            this.looked = this.holes = this.pits = 0;
            this.blocks = 0.0;
            this.village = false;
            this.go(PerfectCoordsFinderModule.Step.SCANNING, now);
            status(p, at + ": checking the land...");
         }
      } else {
         status(p, at + ": not far enough out");
         this.go(PerfectCoordsFinderModule.Step.RTP, now);
      }
   }

   private void scan(MinecraftClient mc, ClientPlayerEntity p, long now) {
      ClientWorld world = mc.world;
      long deadline = System.nanoTime() + 3000000L;
      boolean waiting = false;
      int i = 0;

      while (i < this.todo.size() && System.nanoTime() < deadline) {
         long k = this.todo.get(i);
         WorldChunk chunk = world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(k), ChunkPos.getPackedZ(k), false);
         if (chunk == null) {
            waiting = true;
            i++;
         } else {
            this.todo.remove(i);
            this.check(world, chunk);
         }
      }

      if (this.todo.isEmpty() || (!waiting || now - this.stepAt >= 8000L) && waiting) {
         i = (int)Math.floor(p.getX());
         int z = (int)Math.floor(p.getZ());
         this.checked.add(ChunkPos.toLong(i >> 4, z >> 4));
         if (this.checked.size() > 5000) {
            this.checked.clear();
         }

         float destroyed = this.destroyed();
         String at = String.format(Locale.ROOT, "%,d, %,d", i, z);
         boolean wantDestroyed = this.lookFor.is("Destroyed land");
         boolean fits = wantDestroyed ? destroyed * 100.0F >= this.destroyedMin.getFloat() : destroyed * 100.0F <= this.untouchedMax.getFloat();
         String detail = Math.round(destroyed * 100.0F)
            + "% destroyed ("
            + plural(this.holes, "drill hole")
            + ", "
            + plural(this.pits, "dug column")
            + (this.village ? ", village nearby" : "")
            + ", "
            + this.looked
            + " chunks checked)";
         if (!fits) {
            status(p, at + ": " + detail);
            this.go(PerfectCoordsFinderModule.Step.RTP, now);
         } else {
            chat("§aPerfect coords found§7 at §f" + at + "§7: " + detail + ". An estimate from the loaded chunks.");
            Notifications.push("Perfect coords found", at + " · " + Math.round(destroyed * 100.0F) + "% destroyed", Icons.Type.MAP_PIN, -10628194, 9000L);
            if (this.sound.get()) {
               mc.getSoundManager().play(PositionedSoundInstance.ui(SoundEvent.of(Identifier.ofVanilla("entity.player.levelup")), 1.0F, 1.0F));
            }

            this.setEnabled(false);
         }
      }
   }

   private float destroyed() {
      if (this.looked == 0) {
         return 0.0F;
      } else {
         double total = 4.0 * this.holes + 0.04 * this.pits + (this.village ? 0.5 : 1.0) * this.blocks;
         return (float)(1.0 - Math.exp(-(total / this.looked) / 3.0));
      }
   }

   private void check(World world, WorldChunk chunk) {
      this.looked++;
      this.holes = this.holes + ActivitySensorShaftModule.countHoles(world, chunk, 12, 0.55F);
      int bx = chunk.getPos().getStartX();
      int bz = chunk.getPos().getStartZ();
      int[] h = new int[484];
      boolean[] ok = new boolean[484];

      for (int dz = -3; dz < 19; dz++) {
         for (int dx = -3; dx < 19; dx++) {
            int x = bx + dx;
            int z = bz + dz;
            boolean in = dx >= 0 && dx < 16 && dz >= 0 && dz < 16 || world.getChunkManager().getWorldChunk(x >> 4, z >> 4, false) != null;
            ok[(dz + 3) * 22 + dx + 3] = in;
            if (in) {
               h[(dz + 3) * 22 + dx + 3] = world.getTopY(Type.MOTION_BLOCKING_NO_LEAVES, x, z);
            }
         }
      }

      for (int dz = 0; dz < 16; dz++) {
         for (int dxx = 0; dxx < 16; dxx++) {
            int c = (dz + 3) * 22 + dxx + 3;
            int y = h[c];
            int w = c - 3;
            int e = c + 3;
            int n = c - 66;
            int s = c + 66;
            boolean alongX = ok[w] && ok[e] && h[w] - y >= 5 && h[e] - y >= 5;
            boolean alongZ = ok[n] && ok[s] && h[n] - y >= 5 && h[s] - y >= 5;
            if (alongX || alongZ) {
               this.pits++;
            }
         }
      }

      ChunkSection[] sections = chunk.getSectionArray();

      for (ChunkSection section : sections) {
         if (section != null && !section.isEmpty() && section.hasAny(s -> weight(s) != 0.0)) {
            for (int y = 0; y < 16; y++) {
               for (int z = 0; z < 16; z++) {
                  for (int x = 0; x < 16; x++) {
                     double wgt = weight(section.getBlockState(x, y, z));
                     if (wgt < 0.0) {
                        this.village = true;
                     } else {
                        this.blocks += wgt;
                     }
                  }
               }
            }
         }
      }
   }

   private static double weight(BlockState state) {
      Block b = state.getBlock();
      Double w = WEIGHTS.get(b);
      if (w != null) {
         return w;
      } else {
         String id = Pathfinder.id(b);
         double v;
         if (id.equals("bell")) {
            v = -1.0;
         } else if (id.endsWith("shulker_box")
            || id.endsWith("_bed")
            || id.equals("chest")
            || id.equals("trapped_chest")
            || id.equals("barrel")
            || id.equals("ender_chest")
            || id.equals("crafting_table")
            || id.equals("furnace")
            || id.equals("blast_furnace")
            || id.equals("smoker")
            || id.endsWith("anvil")
            || id.equals("enchanting_table")
            || id.equals("hopper")
            || id.equals("beacon")
            || id.equals("respawn_anchor")
            || id.equals("tnt")
            || id.endsWith("_sign")
            || id.equals("scaffolding")) {
            v = 2.0;
         } else if (id.endsWith("torch")
            || id.endsWith("lantern")
            || id.equals("ladder")
            || id.endsWith("_wool")
            || id.endsWith("_concrete")
            || id.equals("glass")
            || id.endsWith("stained_glass")
            || id.endsWith("glass_pane")
            || id.equals("cobbled_deepslate")) {
            v = 0.5;
         } else if (id.equals("obsidian") || id.equals("netherrack") || id.equals("rail") || id.endsWith("_planks")) {
            v = 0.2;
         } else if (id.equals("cobblestone")) {
            v = 0.1;
         } else {
            v = 0.0;
         }

         WEIGHTS.put(b, v);
         return v;
      }
   }

   private boolean isExcluded(int cx, int cz) {
      int r = this.excludeRadius.getInt();

      for (int[] c : this.excludedChunks()) {
         if (Math.max(Math.abs(c[0] - cx), Math.abs(c[1] - cz)) <= r) {
            return true;
         }
      }

      return false;
   }

   private List<int[]> excludedChunks() {
      List<Double> nums = new ArrayList<>();
      Matcher m = NUMBER.matcher(this.excluded.get());

      while (m.find()) {
         String s = m.group().toLowerCase(Locale.ROOT);
         boolean k = s.endsWith("k");

         try {
            nums.add(Double.parseDouble(k ? s.substring(0, s.length() - 1) : s) * (k ? 1000.0 : 1.0));
         } catch (NumberFormatException var6) {
         }
      }

      List<int[]> out = new ArrayList<>();

      for (int i = 0; i + 1 < nums.size(); i += 2) {
         out.add(new int[]{(int)Math.floor(nums.get(i) / 16.0), (int)Math.floor(nums.get(i + 1) / 16.0)});
      }

      return out;
   }

   private void excludeHere() {
      ClientPlayerEntity p = MinecraftClient.getInstance().player;
      if (p != null) {
         String here = (int)Math.floor(p.getX()) + " " + (int)Math.floor(p.getZ());
         String now = this.excluded.get().trim();
         this.excluded.setValue(now.isEmpty() ? here : now + "; " + here);
         NexonClient.moduleManager.save();
         chat("Excluded §f" + here + "§7 (and " + this.excludeRadius.getInt() + " chunks around it).");
      }
   }

   private static void status(ClientPlayerEntity p, String text) {
      p.sendMessage(Text.literal("§fPerfect Coords§7 · " + text), true);
   }

   private static void chat(String text) {
      ClientPlayerEntity p = MinecraftClient.getInstance().player;
      if (p != null) {
         p.sendMessage(Text.literal("§8[§fNexon§8] §7" + text), false);
      }
   }

   private static String plural(int n, String word) {
      return n + " " + word + (n == 1 ? "" : "s");
   }

   private static enum Step {
      RTP,
      TELEPORTING,
      SETTLING,
      SCANNING;
   }
}
