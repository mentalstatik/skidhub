package dev.sober.gui;

import dev.sober.SoberClient;
import dev.sober.modules.MainMenu;
import dev.sober.modules.SkinChange;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.SharedConstants;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerWarningScreen;
import net.minecraft.client.gui.screen.option.AccessibilityOptionsScreen;
import net.minecraft.client.gui.screen.option.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screen.option.LanguageOptionsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public final class VanillaPlusScreen extends Screen {
   private static final String TAG_FONT = "geist-medium.ttf";
   private static final String COPYRIGHT = "Copyright Mojang AB. Do not distribute!";
   private static final float TAG_EM = 6.2F;
   private static final float TAG_TRACK = 0.22F;
   private static final String[] KINDS = new String[]{"orbit"};
   private static boolean shownOnce;
   private static List<VanillaPlusScreen.Prop> props;
   private final List<VanillaPlusScreen.Button> buttons = new ArrayList<>();
   private final Map<VanillaPlusScreen.Button, Float> hover = new HashMap<>();
   private final long openedAt = System.nanoTime();
   private long lastFrame = System.nanoTime();
   private float delta;
   private float fade = 1.0F;
   private boolean firstShow;
   private int buttonTop;
   private Supplier<SkinTextures> skin;

   public VanillaPlusScreen() {
      super(Text.literal("SoberClient"));
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   protected void init() {
      this.buttons.clear();
      this.hover.clear();
      boolean mods = FabricLoader.getInstance().isModLoaded("modmenu");
      int bw = 200;
      int bh = 20;
      int step = 24;
      int rows = mods ? 4 : 3;
      int top = Math.max(this.height / 4 + 48, Math.min(this.height / 2 - 8, this.height - (rows * step + 12 + bh) - 18));
      this.buttonTop = top;
      int x = this.width / 2 - bw / 2;
      int y = top;
      this.buttons
         .add(new VanillaPlusScreen.Button("Singleplayer", VanillaPlusScreen.Icon.NONE, x, y, bw, bh, () -> this.client.setScreen(new SelectWorldScreen(this))));
      y += step;
      this.buttons
         .add(
            new VanillaPlusScreen.Button(
               "Multiplayer",
               VanillaPlusScreen.Icon.NONE,
               x,
               y,
               bw,
               bh,
               () -> this.client
                  .setScreen((Screen)(this.client.options.skipMultiplayerWarning ? new MultiplayerScreen(this) : new MultiplayerWarningScreen(this)))
            )
         );
      y += step;
      this.buttons
         .add(
            new VanillaPlusScreen.Button("Minecraft Realms", VanillaPlusScreen.Icon.NONE, x, y, bw, bh, () -> this.client.setScreen(new RealmsMainScreen(this)))
         );
      y += step;
      if (mods) {
         this.buttons.add(new VanillaPlusScreen.Button("Mods", VanillaPlusScreen.Icon.NONE, x, y, bw, bh, this::openMods));
         y += step;
      }

      y += 12;
      this.buttons
         .add(
            new VanillaPlusScreen.Button(
               "Options...", VanillaPlusScreen.Icon.NONE, x, y, 98, bh, () -> this.client.setScreen(new OptionsScreen(this, this.client.options))
            )
         );
      this.buttons.add(new VanillaPlusScreen.Button("Quit Game", VanillaPlusScreen.Icon.NONE, x + 102, y, 98, bh, () -> this.client.scheduleStop()));
      this.buttons
         .add(
            new VanillaPlusScreen.Button(
               "",
               VanillaPlusScreen.Icon.GLOBE,
               x - 24,
               y,
               20,
               bh,
               () -> this.client.setScreen(new LanguageOptionsScreen(this, this.client.options, this.client.getLanguageManager()))
            )
         );
      this.buttons
         .add(
            new VanillaPlusScreen.Button(
               "", VanillaPlusScreen.Icon.PERSON, x + bw + 4, y, 20, bh, () -> this.client.setScreen(new AccessibilityOptionsScreen(this, this.client.options))
            )
         );

      try {
         this.skin = this.client.getSkinProvider().supplySkinTextures(this.client.getGameProfile(), false);
      } catch (RuntimeException e) {
         this.skin = null;
      }

      if (props == null) {
         props = scatter();
      }

      if (!shownOnce) {
         shownOnce = true;
         MainMenu menu = SoberClient.MODULES.get(MainMenu.class);
         this.firstShow = menu == null || menu.intro.get();
         MenuAudio.menuShown();
      }
   }

   private static List<VanillaPlusScreen.Prop> scatter() {
      List<VanillaPlusScreen.Prop> list = new ArrayList<>();
      Random random = new Random(21L);
      int tries = 0;

      while (list.size() < 32 && tries++ < 4000) {
         int depth = list.size() < 13 ? 0 : (list.size() < 24 ? 1 : 2);
         float x = random.nextFloat();
         float y = random.nextFloat();
         if ((depth <= 0 || !(Math.abs(x - 0.5F) < (depth == 2 ? 0.25F : 0.19F)) || !(y > 0.04F) || !(y < 0.93F))
            && (depth <= 0 || !(x < 0.3F) || !(y > 0.44F))) {
            String kind = KINDS[random.nextInt(KINDS.length)];
            float size = (depth == 0 ? 0.045F : (depth == 1 ? 0.07F : 0.1F)) * (0.8F + random.nextFloat() * 0.5F);
            list.add(
               new VanillaPlusScreen.Prop(
                  kind, x, y, size, random.nextFloat() * 360.0F - 180.0F, (random.nextFloat() - 0.5F) * 14.0F, random.nextFloat() * 6.283F, depth
               )
            );
         }
      }

      return list;
   }

   private void openMods() {
      try {
         Class<?> type = Class.forName("com.terraformersmc.modmenu.gui.ModsScreen");
         this.client.setScreen((Screen)type.getConstructor(Screen.class).newInstance(this));
      } catch (ReflectiveOperationException | RuntimeException e) {
         SoberClient.LOG.error("Could not open the mod list", e);
      }
   }

   private int c(int color) {
      return MenuKit.alpha(color, this.fade);
   }

   private static String version(String id) {
      return FabricLoader.getInstance().getModContainer(id).map(m -> m.getMetadata().getVersion().getFriendlyString()).orElse("");
   }

   private static void image(DrawContext context, BrandTextures.Sprite sprite, float x, float y, float w, float h, int color) {
      if (sprite != null) {
         Matrix3x2fStack matrices = context.getMatrices();
         matrices.pushMatrix();
         matrices.translate(x, y);
         matrices.scale(w / sprite.width(), h / sprite.height());
         context.drawTexture(
            RenderPipelines.GUI_TEXTURED,
            sprite.id(),
            0,
            0,
            0.0F,
            0.0F,
            sprite.width(),
            sprite.height(),
            sprite.width(),
            sprite.height(),
            sprite.width(),
            sprite.height(),
            color
         );
         matrices.popMatrix();
      }
   }

   private static float pixels(DrawContext context) {
      return Smooth.pixelsPerUnit(context);
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      SoberScreen.paintSpace(context, this.width, this.height, 1.0F);
      this.drawProps(context, mouseX, mouseY);
      context.fillGradient(0, Math.round(this.height * 0.62F), this.width, this.height, 722710, 2013988630);
   }

   private void drawProps(DrawContext context, int mouseX, int mouseY) {
      if (props != null) {
         float time = (float)(System.nanoTime() - this.openedAt) / 1.0E9F + 40.0F;
         float ppu = pixels(context);
         float scale = Math.min(this.width, this.height * 1.78F);
         float mx = (mouseX - this.width / 2.0F) / Math.max(1.0F, this.width);
         float my = (mouseY - this.height / 2.0F) / Math.max(1.0F, this.height);
         int[] alpha = new int[]{44, 70, 102};
         float[] blur = new float[]{3.2F, 1.6F, 1.0F};
         float[] parallax = new float[]{4.0F, 9.0F, 16.0F};

         for (VanillaPlusScreen.Prop prop : props) {
            float size = prop.size() * scale;
            float x = prop.x() * this.width + (float)Math.cos(time * 0.21F + prop.phase()) * size * 0.18F - mx * parallax[prop.depth()];
            float y = prop.y() * this.height + (float)Math.sin(time * 0.33F + prop.phase()) * size * 0.22F - my * parallax[prop.depth()];
            float angle = prop.angle() + prop.spin() * time * 0.6F + (float)Math.sin(time * 0.4F + prop.phase()) * 9.0F;
            BrandTextures.Sprite sprite = BrandTextures.fit(prop.kind(), size * ppu / blur[prop.depth()]);
            if (sprite != null) {
               float w = size;
               float h = size * sprite.height() / sprite.width();
               Matrix3x2fStack matrices = context.getMatrices();
               if (prop.depth() == 2) {
                  matrices.pushMatrix();
                  matrices.translate(x + size * 0.04F, y + size * 0.07F);
                  matrices.rotate((float)Math.toRadians(angle));
                  image(context, BrandTextures.fit(prop.kind(), size * ppu / 3.0F), -w / 2.0F, -h / 2.0F, w, h, this.c(939524096));
                  matrices.popMatrix();
               }

               matrices.pushMatrix();
               matrices.translate(x, y);
               matrices.rotate((float)Math.toRadians(angle));
               image(context, sprite, -w / 2.0F, -h / 2.0F, w, h, this.c(alpha[prop.depth()] << 24 | 12890367));
               matrices.popMatrix();
            }
         }
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      long now = System.nanoTime();
      this.delta = Math.min(0.06F, (float)(now - this.lastFrame) / 1.0E9F);
      this.lastFrame = now;
      float since = (float)(now - this.openedAt) / 1.0E9F;
      this.fade = this.firstShow ? MenuKit.quint(Math.min(1.0F, since / 1.1F)) : MenuKit.quint(Math.min(1.0F, since / 0.25F));
      super.render(context, mouseX, mouseY, deltaTicks);
      this.drawTitle(context);

      for (VanillaPlusScreen.Button button : this.buttons) {
         this.drawButton(context, button, mouseX, mouseY);
      }

      this.drawAccount(context);
      this.drawFooter(context, mouseX, mouseY);
   }

   private void drawTitle(DrawContext context) {
      float space = this.buttonTop - 10.0F;
      float logoH = space * 0.3F;
      float wordH = space * 0.36F;
      float ppu = pixels(context);
      BrandTextures.Sprite logoFull = BrandTextures.get("orbit_glow");
      if (logoFull != null) {
         float logoW = logoH * logoFull.width() / logoFull.height();
         image(context, BrandTextures.fit("orbit_glow", logoW * ppu), this.width / 2.0F - logoW / 2.0F, 8.0F, logoW, logoH, this.c(-1));
      }

      BrandTextures.Sprite wordFull = BrandTextures.get("wordmark");
      float wordW = 0.0F;
      float wordTop = 8.0F + logoH + 2.0F;
      if (wordFull != null) {
         wordW = wordH * wordFull.width() / wordFull.height();
         if (wordW > this.width - 20.0F) {
            wordW = this.width - 20.0F;
            wordH = wordW * wordFull.height() / wordFull.width();
         }

         image(context, BrandTextures.fit("wordmark", wordW * ppu), this.width / 2.0F - wordW / 2.0F, wordTop, wordW, wordH, this.c(-1));
      }

      String tag = "DISCORD.GG/SOBERCLIENT  ·  " + SharedConstants.getGameVersion().name();
      float sw = CrispText.width(tag, "geist-medium.ttf", 6.2F, 0.22F);
      float ty = Math.min(wordTop + wordH + 6.0F, this.buttonTop - 4.0F);
      CrispText.draw(context, tag, "geist-medium.ttf", this.width / 2.0F - sw / 2.0F, ty, 6.2F, 0.22F, this.c(-926370561));
   }

   private void drawButton(DrawContext context, VanillaPlusScreen.Button button, int mouseX, int mouseY) {
      boolean over = button.contains(mouseX, mouseY);
      float hv = MenuKit.approach(this.hover.getOrDefault(button, 0.0F), over ? 1.0F : 0.0F, 18.0F, this.delta);
      this.hover.put(button, hv);
      int x = button.x();
      int y = button.y();
      int w = button.w();
      int h = button.h();
      Smooth.rect(context, x, y, w, h, 5, this.c(MenuKit.lerp(-433448366, -7643914, hv)));
      Smooth.rect(context, x, y + h / 2, w, h - h / 2, 5, this.c(MenuKit.lerp(1007355670, 1079714230, hv)));
      Smooth.rect(context, x + 2, y + 1, w - 4, 2, 1, this.c(MenuKit.lerp(822083583, 1895825407, hv)));
      Smooth.outline(context, x, y, w, h, 5, this.c(MenuKit.lerp(-2136503302, -3885571, hv)));
      int tint = this.c(-1);
      if (button.icon() == VanillaPlusScreen.Icon.NONE) {
         MenuKit.centered(context, button.label(), x + w / 2.0F, y + h / 2.0F - 3.4F, 0.8F, tint, false);
      } else if (button.icon() == VanillaPlusScreen.Icon.GLOBE) {
         globe(context, x + 10.0F, y + 10.0F, tint);
      } else {
         Icons.draw(context, Icons.Icon.PERSON, x + 4, y + 4, 12, tint);
      }
   }

   private static void globe(DrawContext context, float cx, float cy, int color) {
      int n = 25;
      float[] xs = new float[n];
      float[] ys = new float[n];
      float[] ws = new float[n];
      int[] cs = new int[n];

      for (int ring = 0; ring < 2; ring++) {
         float rx = ring == 0 ? 5.0F : 2.2F;

         for (int i = 0; i < n; i++) {
            double a = (Math.PI * 2) * i / (n - 1);
            xs[i] = cx + (float)Math.cos(a) * rx;
            ys[i] = cy + (float)Math.sin(a) * 5.0F;
            ws[i] = 0.9F;
            cs[i] = color;
         }

         Smooth.polyline(context, (float[])xs.clone(), (float[])ys.clone(), (float[])ws.clone(), (int[])cs.clone(), n);
      }

      Smooth.polyline(context, new float[]{cx - 5.0F, cx + 5.0F}, new float[]{cy, cy}, new float[]{0.9F, 0.9F}, new int[]{color, color}, 2);
   }

   private void drawAccount(DrawContext context) {
      if (this.client.getSession() != null) {
         String name = this.client.getSession().getUsername();
         float nw = MenuKit.width(name, 0.7F, false);
         int chipW = Math.round(21.0F + nw + 8.0F);
         int chipH = 16;
         int chipX = this.width - 6 - chipW;
         int chipY = 6;
         Smooth.rect(context, chipX, chipY, chipW, chipH, 8, this.c(-1273491664));
         Smooth.outline(context, chipX, chipY, chipW, chipH, 8, this.c(1023410175));

         try {
            SkinTextures textures = this.skin == null ? null : this.skin.get();
            SkinChange skins = SoberClient.MODULES.get(SkinChange.class);
            if (textures != null && skins != null && skins.isActive()) {
               textures = skins.selfSkin(textures);
            }

            if (textures != null && this.fade > 0.6F) {
               Avatars.draw(context, textures, chipX + 4, chipY + 3, 10);
            }
         } catch (RuntimeException var10) {
         }

         Smooth.circle(context, chipX + 13, chipY + 12, 1, this.c(-8396640));
         MenuKit.text(context, name, chipX + 18, chipY + 4.6F, 0.7F, this.c(-1), false);
      }
   }

   private boolean overCopyright(double mx, double my) {
      float w = MenuKit.width("Copyright Mojang AB. Do not distribute!", 0.6F, false);
      return mx >= this.width - 5 - w && mx < this.width - 3 && my >= this.height - 11 && my < this.height;
   }

   private void drawFooter(DrawContext context, int mouseX, int mouseY) {
      String left = "Minecraft " + SharedConstants.getGameVersion().name() + "  ·  Fabric  ·  SoberClient " + version("soberclient");
      MenuKit.text(context, left, 5.0F, this.height - 9.0F, 0.6F, this.c(-922746881), false);
      boolean over = this.overCopyright(mouseX, mouseY);
      float w = MenuKit.width("Copyright Mojang AB. Do not distribute!", 0.6F, false);
      MenuKit.text(context, "Copyright Mojang AB. Do not distribute!", this.width - 5 - w, this.height - 9.0F, 0.6F, this.c(over ? -1 : -922746881), false);
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      if (super.mouseClicked(click, doubled)) {
         return true;
      }

      if (this.fade < 0.5F) {
         return true;
      }

      for (VanillaPlusScreen.Button button : this.buttons) {
         if (button.contains(click.x(), click.y())) {
            UiSounds.click();
            button.action().run();
            return true;
         }
      }

      if (this.overCopyright(click.x(), click.y())) {
         UiSounds.click();
         this.client.setScreen(new CreditsAndAttributionScreen(this));
         return true;
      } else {
         return false;
      }
   }

   private record Button(String label, VanillaPlusScreen.Icon icon, int x, int y, int w, int h, Runnable action) {
      boolean contains(double mx, double my) {
         return mx >= this.x && my >= this.y && mx < this.x + this.w && my < this.y + this.h;
      }
   }

   private enum Icon {
      NONE,
      GLOBE,
      PERSON;
   }

   private record Prop(String kind, float x, float y, float size, float angle, float spin, float phase, int depth) {
   }
}
