package com.nexonclient.modules.misc;

import com.nexonclient.gui.Gfx;
import com.nexonclient.gui.Glass;
import com.nexonclient.gui.HudText;
import com.nexonclient.gui.Ui;
import com.nexonclient.gui.UiSounds;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.EspBoxRenderer;
import com.nexonclient.social.Friends;
import com.nexonclient.util.Colors;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.world.GameMode;
import org.joml.Matrix4f;

public class AntiVanishModule extends Module {
   private static final int RED = -45730;
   public final SliderSetting range = this.addSetting(new SliderSetting("Range", 16.0F, 256.0F, 96.0F, 8.0F, " blocks"));
   public final SliderSetting showFor = this.addSetting(new SliderSetting("Warning time", 1.0F, 5.0F, 2.0F, 0.5F, " s"));
   public final SliderSetting again = this.addSetting(
      new SliderSetting("Warn again after", "How long before the same person sets it off again.", 10.0F, 300.0F, 60.0F, 10.0F, " s")
   );
   public final BooleanSetting invisible = this.addSetting(new BooleanSetting("Invisible players too", "Also warns about players with invisibility.", true));
   public final BooleanSetting mark = this.addSetting(new BooleanSetting("Mark watcher", "A red box round them, through walls, while they're near.", true));
   public final BooleanSetting sound = this.addSetting(new BooleanSetting("Sound", true));
   public final BooleanSetting ignoreFriends = this.addSetting(new BooleanSetting("Ignore friends", true));
   private final Map<UUID, Double[]> watchers = new HashMap<>();
   private final Map<UUID, Long> warnedAt = new HashMap<>();
   private String warnName;
   private SkinTextures warnSkin;
   private boolean warnInvisible;
   private long warnStart;
   private static AntiVanishModule instance;
   private static boolean registered;

   public AntiVanishModule() {
      super("Anti Vanish", "DONUT", "Warns you when someone in spectator mode (or invisible) is watching you nearby.");
      instance = this;
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      WorldRenderEvents.AFTER_ENTITIES.register(this::render);
      if (!registered) {
         registered = true;
         HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, Identifier.of("nexonclient", "anti_vanish"), (ctx, t) -> {
            if (instance != null) {
               instance.renderWarning(ctx, t);
            }
         });
      }
   }

   @Override
   protected void onDisable() {
      this.watchers.clear();
      this.warnName = null;
   }

   private void tick(MinecraftClient mc) {
      this.watchers.clear();
      if (this.isEnabled() && mc.player != null && mc.world != null && mc.getNetworkHandler() != null) {
         long now = System.currentTimeMillis();
         double max = this.range.getFloat();

         for (AbstractClientPlayerEntity p : mc.world.getPlayers()) {
            if (p != mc.player) {
               PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(p.getUuid());
               boolean spectator = entry != null && entry.getGameMode() == GameMode.SPECTATOR;
               boolean hidden = this.invisible.get() && p.isInvisible() && entry != null;
               if ((spectator || hidden) && (!this.ignoreFriends.get() || !Friends.isFriend(p))) {
                  double d = p.distanceTo(mc.player);
                  if (!(d > max)) {
                     Box b = p.getBoundingBox();
                     this.watchers.put(p.getUuid(), new Double[]{b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ});
                     Long last = this.warnedAt.get(p.getUuid());
                     if (last == null || now - last >= (long)(this.again.getFloat() * 1000.0F)) {
                        this.warnedAt.put(p.getUuid(), now);
                        this.warnName = Friends.nameOf(p);
                        this.warnSkin = entry.getSkinTextures();
                        this.warnInvisible = !spectator;
                        this.warnStart = now;
                        if (this.sound.get()) {
                           UiSounds.notification();
                        }

                        mc.player
                           .sendMessage(
                              Text.literal(
                                 "§8[§fNexon§8] §c"
                                    + this.warnName
                                    + "§7 is watching you"
                                    + (spectator ? " (spectator)" : " (invisible)")
                                    + ", "
                                    + Math.round(d)
                                    + " blocks away."
                              ),
                              false
                           );
                     }
                  }
               }
            }
         }
      }
   }

   private void render(WorldRenderContext context) {
      if (this.isEnabled() && this.mark.get() && !this.watchers.isEmpty()) {
         Matrix4f m = Esp3D.matrix(context);
         int c = Colors.withAlpha(-45730, 0.9F);

         for (Double[] b : this.watchers.values()) {
            EspBoxRenderer.outline(Esp3D.lines(context), m, b[0], b[1], b[2], b[3], b[4], b[5], c, 2.0F);
         }
      }
   }

   private void renderWarning(DrawContext ctx, RenderTickCounter tick) {
      String name = this.warnName;
      if (this.isEnabled() && name != null) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null && !mc.options.hudHidden) {
            float shown = this.showFor.getFloat() * 1000.0F;
            float age = (float)(System.currentTimeMillis() - this.warnStart);
            if (age > shown + 300.0F) {
               this.warnName = null;
            } else {
               float in = Ui.easeOut(Math.min(1.0F, age / 180.0F));
               float out = age > shown ? 1.0F - (age - shown) / 300.0F : 1.0F;
               float a = Math.max(0.0F, in * out);
               float sw = ctx.getScaledWindowWidth();
               float sh = ctx.getScaledWindowHeight();
               float big = HudText.s(1.0F);
               float small = HudText.s(0.67F);
               Text line1 = HudText.bold(name).append(HudText.t(" is watching you"));
               Text line2 = HudText.t(this.warnInvisible ? "Invisible player nearby. Be careful!" : "Spectator nearby. Be careful!");
               float head = 20.0F;
               float pad = 8.0F;
               float tw = Math.max(Ui.width(line1, big), Ui.width(line2, small));
               float w = pad + head + 8.0F + tw + pad + 2.0F;
               float h = head + pad * 2.0F;
               float x = (sw - w) / 2.0F;
               float y = sh * 0.3F - h / 2.0F + (1.0F - in) * 6.0F;
               float pulse = 0.6F + 0.4F * (float)Math.sin(age / 120.0);
               float prev = Gfx.alpha;
               Gfx.alpha = prev * a;

               try {
                  Glass.glow(ctx, x + w / 2.0F, y + h / 2.0F, w * 0.6F, h * 0.9F, Colors.withAlpha(-45730, 0.25F * pulse));
                  Glass.panel(ctx, x, y, w, h, 7.0F, 0.85F, true);
                  Ui.outline(ctx, x, y, w, h, 7.0F, Colors.withAlpha(-45730, 0.55F + 0.3F * pulse));
                  float hx = x + pad;
                  float hy = y + pad;
                  if (this.warnSkin != null) {
                     PlayerSkinDrawer.draw(ctx, this.warnSkin, Math.round(hx), Math.round(hy), Math.round(head), Colors.withAlpha(-1, a));
                  }

                  float tx = hx + head + 8.0F;
                  Ui.text(ctx, line1, tx, y + pad + 1.5F, big, Colors.withAlpha(-38024, a));
                  Ui.text(ctx, line2, tx, y + pad + 1.5F + 7.0F * big + 3.0F, small, Colors.withAlpha(-1841686, a));
               } finally {
                  Gfx.alpha = prev;
               }
            }
         }
      }
   }
}
