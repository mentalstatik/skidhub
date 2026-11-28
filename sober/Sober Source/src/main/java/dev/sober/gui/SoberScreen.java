package dev.sober.gui;

import dev.sober.SoberClient;
import dev.sober.modules.MainMenu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerWarningScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public final class SoberScreen extends Screen {
   static final String BOLD = "montserrat-bold.ttf";
   private static final float REFERENCE_H = 323.0F;
   private static final float BUTTON_W = 100.0F;
   private static final float BUTTON_H = 14.0F;
   private static final float STEP = 17.0F;
   private static final float LOGO_W = 96.0F;
   private static final float LOGO_GAP = 58.0F;
   private static final float BLOCK_H = 140.5F;
   private static final ExactImage LOGO = new ExactImage("textures/brand/lockup.png");
   private static boolean shownOnce;
   private final List<SoberScreen.Button> buttons = new ArrayList<>();
   private final Map<SoberScreen.Button, Float> hover = new HashMap<>();
   private final long openedAt = System.nanoTime();
   private long lastFrame = System.nanoTime();
   private float delta;
   private float fade = 1.0F;
   private boolean firstShow;
   private float s;
   private float logoCenterY;

   public SoberScreen() {
      super(Text.literal("SoberClient"));
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   protected void init() {
      this.buttons.clear();
      this.hover.clear();
      this.s = Math.clamp(this.height / 323.0F, 0.8F, 2.4F);
      boolean mods = FabricLoader.getInstance().isModLoaded("modmenu");
      int w = Math.round(100.0F * this.s);
      int h = Math.round(14.0F * this.s);
      int step = Math.round(17.0F * this.s);
      float blockTop = this.height / 2.0F - 74.75F * this.s;
      this.logoCenterY = blockTop + 16.9F * this.s;
      int x = Math.round((this.width - w) / 2.0F);
      int y = Math.round(blockTop + 58.0F * this.s);
      this.buttons.add(new SoberScreen.Button("Singleplayer", SoberScreen.Icon.PERSON, x, y, w, h, () -> this.client.setScreen(new SelectWorldScreen(this))));
      y += step;
      this.buttons
         .add(
            new SoberScreen.Button(
               "Multiplayer",
               SoberScreen.Icon.GLOBE,
               x,
               y,
               w,
               h,
               () -> this.client
                  .setScreen((Screen)(this.client.options.skipMultiplayerWarning ? new MultiplayerScreen(this) : new MultiplayerWarningScreen(this)))
            )
         );
      y += step;
      if (mods) {
         this.buttons.add(new SoberScreen.Button("Mods", SoberScreen.Icon.CUBE, x, y, w, h, this::openMods));
         y += step;
      }

      this.buttons
         .add(new SoberScreen.Button("Options", SoberScreen.Icon.GEAR, x, y, w, h, () -> this.client.setScreen(new OptionsScreen(this, this.client.options))));
      y += step;
      this.buttons.add(new SoberScreen.Button("Quit", SoberScreen.Icon.CLOSE, x, y, w, h, () -> this.client.scheduleStop()));
      if (!shownOnce) {
         shownOnce = true;
         MainMenu menu = SoberClient.MODULES.get(MainMenu.class);
         this.firstShow = menu == null || menu.intro.get();
      }
   }

   private void openMods() {
      try {
         Class<?> type = Class.forName("com.terraformersmc.modmenu.gui.ModsScreen");
         this.client.setScreen((Screen)type.getConstructor(Screen.class).newInstance(this));
      } catch (ReflectiveOperationException | RuntimeException e) {
         SoberClient.LOG.error("Could not open the mod list", e);
      }
   }

   static void image(DrawContext context, BrandTextures.Sprite sprite, float x, float y, float w, float h, int color) {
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

   public static void paintSpace(DrawContext context, int width, int height, float opacity) {
      context.fill(0, 0, width, height, MenuKit.alpha(-15856112, opacity));
      CleanBackdrop.draw(context, opacity);
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      paintSpace(context, this.width, this.height, 1.0F);
   }

   static void glassBackdrop(DrawContext context, MinecraftClient client) {
      if (Backdrop.requestMenu(client)) {
         try {
            context.createNewRootLayer();
            context.applyBlur();
         } catch (IllegalStateException var3) {
         }
      }
   }

   static void glassPill(DrawContext context, int x, int y, int w, int h, int r, float hover, float opacity) {
      if (Theme.liquidGlass()) {
         Smooth.liquid(context, x, y, w, h, r, opacity, true);
         Smooth.rect(context, x, y, w, h, r, MenuKit.alpha(MenuKit.lerp(806620200, 351135743, hover), opacity));
      } else {
         Smooth.rect(context, x, y, w, h, r, MenuKit.alpha(MenuKit.lerp(384690175, 653125631, hover), opacity));
         Smooth.outline(context, x, y, w, h, r, MenuKit.alpha(MenuKit.lerp(486539263, 889192447, hover), opacity));
      }
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      long now = System.nanoTime();
      this.delta = Math.min(0.06F, (float)(now - this.lastFrame) / 1.0E9F);
      this.lastFrame = now;
      float since = (float)(now - this.openedAt) / 1.0E9F;
      this.fade = this.firstShow ? MenuKit.quint(Math.min(1.0F, since / 1.1F)) : MenuKit.quint(Math.min(1.0F, since / 0.25F));
      super.render(context, mouseX, mouseY, deltaTicks);
      float head = this.appear(since, 0.0F);
      float logoW = 96.0F * this.s;
      float logoH = logoW * LOGO.aspect();
      LOGO.draw(context, (this.width - logoW) / 2.0F, this.logoCenterY - logoH / 2.0F + (1.0F - head) * 5.0F * this.s, logoW, MenuKit.alpha(-1, head));

      for (int i = 0; i < this.buttons.size(); i++) {
         this.drawButton(context, this.buttons.get(i), this.appear(since, 0.1F + i * 0.05F), mouseX, mouseY);
      }
   }

   private float appear(float since, float delay) {
      float start = this.firstShow ? 0.35F : 0.05F;
      return this.fade * MenuKit.quint(Math.max(0.0F, Math.min(1.0F, (since - start - delay) / 0.45F)));
   }

   private void drawButton(DrawContext context, SoberScreen.Button button, float opacity, int mouseX, int mouseY) {
      if (!(opacity <= 0.002F)) {
         boolean over = button.contains(mouseX, mouseY);
         float hv = MenuKit.approach(this.hover.getOrDefault(button, 0.0F), over ? 1.0F : 0.0F, 14.0F, this.delta);
         this.hover.put(button, hv);
         int x = button.x();
         int y = button.y() + Math.round((1.0F - opacity) * 6.0F * this.s);
         int w = button.w();
         int h = button.h();
         Smooth.rect(context, x, y, w, h, 3, MenuKit.alpha(MenuKit.lerp(-267119594, -199484385, hv), opacity));
         Smooth.outline(context, x, y, w, h, 3, MenuKit.alpha(MenuKit.lerp(-14408664, -12829629, hv), opacity));
         int tint = MenuKit.alpha(MenuKit.lerp(-2302752, -1, hv), opacity);
         float em = 4.7F * this.s;
         float iconSize = 4.4F * this.s;
         float gap = 3.2F * this.s;
         float textW = CrispText.width(button.label(), "montserrat-bold.ttf", em, 0.0F);
         float left = x + (w - iconSize - gap - textW) / 2.0F;
         icon(context, button.icon(), left + iconSize / 2.0F, y + h / 2.0F, Math.round(iconSize), tint);
         CrispText.draw(context, button.label(), "montserrat-bold.ttf", left + iconSize + gap, y + h / 2.0F + em * 0.36F, em, 0.0F, tint);
      }
   }

   private static void icon(DrawContext context, SoberScreen.Icon icon, float cx, float cy, int size, int color) {
      switch (icon) {
         case PERSON:
            Icons.draw(context, Icons.Icon.PERSON, Math.round(cx - size / 2.0F), Math.round(cy - size / 2.0F), size, color);
            break;
         case GLOBE:
            globe(context, cx, cy, size * 0.5F, color);
            break;
         case CUBE:
            Icons.draw(context, Icons.Icon.CUBE, Math.round(cx - size / 2.0F), Math.round(cy - size / 2.0F), size, color);
            break;
         case GEAR:
            Icons.draw(context, Icons.Icon.GEAR, Math.round(cx - size / 2.0F), Math.round(cy - size / 2.0F), size, color);
            break;
         case CLOSE:
            Icons.draw(context, Icons.Icon.CLOSE, Math.round(cx - size / 2.0F), Math.round(cy - size / 2.0F), size, color);
      }
   }

   private static void globe(DrawContext context, float cx, float cy, float radius, int color) {
      int n = 33;
      float line = Math.max(0.4F, radius * 0.2F);

      for (int ring = 0; ring < 2; ring++) {
         float rx = ring == 0 ? radius : radius * 0.44F;
         float[] xs = new float[n];
         float[] ys = new float[n];
         float[] ws = new float[n];
         int[] cs = new int[n];

         for (int i = 0; i < n; i++) {
            double a = (Math.PI * 2) * i / (n - 1);
            xs[i] = cx + (float)Math.cos(a) * rx;
            ys[i] = cy + (float)Math.sin(a) * radius;
            ws[i] = line;
            cs[i] = color;
         }

         Smooth.polyline(context, xs, ys, ws, cs, n);
      }

      Smooth.polyline(context, new float[]{cx - radius, cx + radius}, new float[]{cy, cy}, new float[]{line, line}, new int[]{color, color}, 2);
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      if (super.mouseClicked(click, doubled)) {
         return true;
      }

      if (this.fade < 0.5F) {
         return true;
      }

      for (SoberScreen.Button button : this.buttons) {
         if (button.contains(click.x(), click.y())) {
            UiSounds.click();
            button.action().run();
            return true;
         }
      }

      return false;
   }

   private record Button(String label, SoberScreen.Icon icon, int x, int y, int w, int h, Runnable action) {
      boolean contains(double mx, double my) {
         return mx >= this.x && my >= this.y && mx < this.x + this.w && my < this.y + this.h;
      }
   }

   private enum Icon {
      PERSON,
      GLOBE,
      CUBE,
      GEAR,
      CLOSE;
   }
}
