package com.nexonclient.modules.visuals;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.awt.Color;
import java.io.InputStream;
import java.util.Optional;
import java.util.Random;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.joml.Matrix4f;

public class CustomGlintModule extends Module {
   private static final Identifier ITEM_TEXTURE = Identifier.ofVanilla("textures/misc/enchanted_glint_item.png");
   private static final Identifier ARMOR_TEXTURE = Identifier.ofVanilla("textures/misc/enchanted_glint_armor.png");
   private static final String[] STYLES = new String[]{"Solid", "Gradient", "Rainbow", "Chroma", "Vanilla"};
   private static final String[] PATTERNS = new String[]{"Classic", "Smooth", "Stripes", "Waves", "Sparkle"};
   public final ModeSetting editing = this.addSetting(new ModeSetting("Editing", new String[]{"Items", "Armor"}, "Items"));
   private final CustomGlintModule.Target item = new CustomGlintModule.Target("Items", ITEM_TEXTURE, -7709441, -12594177);
   private final CustomGlintModule.Target armor = new CustomGlintModule.Target("Armor", ARMOR_TEXTURE, -41816, -19620);
   public final BooleanSetting glintEverything = this.addSetting(new BooleanSetting("Glint on every item", false));
   private static CustomGlintModule instance;

   public CustomGlintModule() {
      super("Custom Glint", "VISUALS", "Change the enchantment glint on items and armor: colours, pattern, speed and size.");
      instance = this;
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   private void tick(MinecraftClient mc) {
      if (mc.getTextureManager() != null && mc.getResourceManager() != null) {
         try {
            for (CustomGlintModule.Target t : new CustomGlintModule.Target[]{this.item, this.armor}) {
               if (this.isEnabled() && !t.style.is("Vanilla")) {
                  t.update(mc);
               } else {
                  t.restore(mc);
               }
            }
         } catch (RuntimeException var6) {
            System.out.println("[Nexon Client] Custom glint: " + var6);
         }
      }
   }

   @Override
   protected void onDisable() {
      MinecraftClient mc = MinecraftClient.getInstance();
      this.item.restore(mc);
      this.armor.restore(mc);
   }

   private static NativeImage load(MinecraftClient mc, Identifier id) {
      try {
         Optional<Resource> res = mc.getResourceManager().getResource(id);
         if (res.isEmpty()) {
            return null;
         } else {
            NativeImage var4;
            try (InputStream in = res.get().getInputStream()) {
               var4 = NativeImage.read(in);
            }

            return var4;
         }
      } catch (Exception var8) {
         return null;
      }
   }

   private static void paint(NativeImage out, NativeImage original, CustomGlintModule.Target t) {
      int w = out.getWidth();
      int h = out.getHeight();
      String pattern = t.pattern.get();
      String style = t.style.get();
      float bright = t.brightness.getFloat();
      float[] sparkle = pattern.equals("Sparkle") ? sparkleMap(w, h) : null;
      float chroma = (float)(Util.getMeasuringTimeMs() % 4000L) / 4000.0F;
      int c1 = t.color.get();
      int c2 = t.color2.get();

      for (int y = 0; y < h; y++) {
         for (int x = 0; x < w; x++) {
            float u = (float)x / w;
            float v = (float)y / h;

            float amount = switch (pattern) {
               case "Smooth" -> 0.55F + 0.45F * (float)Math.sin((u + v) * Math.PI * 2.0);
               case "Stripes" -> stripe((u + v) * 3.0F);
               case "Waves" -> 0.5F + 0.5F * (float)Math.sin((u * 2.0F + 0.15F * (float)Math.sin(v * Math.PI * 4.0)) * Math.PI * 2.0);
               case "Sparkle" -> 0.25F * luminance(original.getColorArgb(x % original.getWidth(), y % original.getHeight())) + sparkle[y * w + x];
               default -> luminance(original.getColorArgb(x % original.getWidth(), y % original.getHeight()));
            };

            int rgb = switch (style) {
               case "Gradient" -> lerp(c1, c2, 0.5F - 0.5F * (float)Math.cos((u + v) * Math.PI));
               case "Rainbow" -> Color.HSBtoRGB(u, 0.85F, 1.0F) & 16777215;
               case "Chroma" -> Color.HSBtoRGB((u * 0.5F + v * 0.5F + chroma) % 1.0F, 0.8F, 1.0F) & 16777215;
               default -> c1 & 16777215;
            };
            float k = Math.max(0.0F, Math.min(1.0F, amount * bright));
            int r = Math.min(255, Math.round((rgb >> 16 & 0xFF) * k));
            int g = Math.min(255, Math.round((rgb >> 8 & 0xFF) * k));
            int b = Math.min(255, Math.round((rgb & 0xFF) * k));
            out.setColorArgb(x, y, 0xFF000000 | r << 16 | g << 8 | b);
         }
      }
   }

   private static float luminance(int argb) {
      int r = argb >> 16 & 0xFF;
      int g = argb >> 8 & 0xFF;
      int b = argb & 0xFF;
      return Math.max(r, Math.max(g, b)) / 255.0F;
   }

   private static float stripe(float t) {
      float f = t - (float)Math.floor(t);
      float d = Math.abs(f - 0.5F) * 2.0F;
      return (float)Math.pow(1.0F - d, 3.0);
   }

   private static int lerp(int a, int b, float t) {
      int r = Math.round((a >> 16 & 0xFF) + ((b >> 16 & 0xFF) - (a >> 16 & 0xFF)) * t);
      int g = Math.round((a >> 8 & 0xFF) + ((b >> 8 & 0xFF) - (a >> 8 & 0xFF)) * t);
      int bl = Math.round((a & 0xFF) + ((b & 0xFF) - (a & 0xFF)) * t);
      return r << 16 | g << 8 | bl;
   }

   private static float[] sparkleMap(int w, int h) {
      float[] map = new float[w * h];
      Random random = new Random(1234L);
      int count = Math.max(8, w * h / 180);

      for (int i = 0; i < count; i++) {
         float cx = random.nextFloat() * w;
         float cy = random.nextFloat() * h;
         float r = 1.5F + random.nextFloat() * 3.5F;
         float strength = 0.5F + random.nextFloat() * 0.5F;

         for (int y = (int)(cy - r * 2.0F); y <= cy + r * 2.0F; y++) {
            for (int x = (int)(cx - r * 2.0F); x <= cx + r * 2.0F; x++) {
               float dx = x - cx;
               float dy = y - cy;
               float d = (float)Math.sqrt(dx * dx + dy * dy) / r;
               if (!(d > 2.0F)) {
                  float cross = Math.max(0.0F, 1.0F - Math.min(Math.abs(dx), Math.abs(dy)) / r * 0.35F) * Math.max(0.0F, 1.0F - d / 2.0F);
                  float val = Math.max((float)Math.exp(-d * d * 2.0F), cross * 0.8F) * strength;
                  int ix = Math.floorMod(x, w);
                  int iy = Math.floorMod(y, h);
                  map[iy * w + ix] = Math.min(1.0F, map[iy * w + ix] + val);
               }
            }
         }
      }

      return map;
   }

   public static Matrix4f transform(float scale) {
      CustomGlintModule m = instance;
      if (m != null && m.isEnabled()) {
         CustomGlintModule.Target t = Math.abs(scale - 0.16F) < 0.01F ? m.armor : m.item;
         double optionSpeed = MinecraftClient.getInstance().options.getGlintSpeed().getValue();
         double time = Util.getMeasuringTimeMs() * optionSpeed * 8.0 * t.speed.getFloat();
         float fu = (float)(time % 110000.0 / 110000.0);
         float fv = (float)(time % 30000.0 / 30000.0);
         return new Matrix4f().translation(-fu, fv, 0.0F).rotateZ((float)Math.toRadians(t.angle.getFloat())).scale(scale / t.scale.getFloat());
      } else {
         return null;
      }
   }

   public static boolean forceGlint() {
      return instance != null && instance.isEnabled() && instance.glintEverything.get();
   }

   private static final class GlintTexture extends NativeImageBackedTexture {
      GlintTexture(String name, int w, int h) {
         super(() -> name, w, h, false);
         this.sampler = RenderSystem.getSamplerCache().get(AddressMode.REPEAT, AddressMode.REPEAT, FilterMode.LINEAR, FilterMode.LINEAR, false);
      }
   }

   private final class Target {
      final String prefix;
      final Identifier textureId;
      final ModeSetting style;
      final ModeSetting pattern;
      final ColorSetting color;
      final ColorSetting color2;
      final SliderSetting brightness;
      final SliderSetting speed;
      final SliderSetting scale;
      final SliderSetting angle;
      NativeImage original;
      CustomGlintModule.GlintTexture texture;
      String signature = "";

      Target(String prefix, Identifier textureId, int c1, int c2) {
         this.prefix = prefix;
         this.textureId = textureId;
         this.style = CustomGlintModule.this.addSetting(new ModeSetting(prefix + " style", CustomGlintModule.STYLES, "Gradient"));
         this.pattern = CustomGlintModule.this.addSetting(new ModeSetting(prefix + " pattern", CustomGlintModule.PATTERNS, "Classic"));
         this.color = CustomGlintModule.this.addSetting(new ColorSetting(prefix + " color", c1));
         this.color2 = CustomGlintModule.this.addSetting(new ColorSetting(prefix + " color 2", c2));
         this.brightness = CustomGlintModule.this.addSetting(new SliderSetting(prefix + " brightness", 0.2F, 2.5F, 1.2F, 0.05F, "x"));
         this.speed = CustomGlintModule.this.addSetting(new SliderSetting(prefix + " speed", 0.0F, 5.0F, 1.0F, 0.05F, "x"));
         this.scale = CustomGlintModule.this.addSetting(new SliderSetting(prefix + " size", 0.25F, 4.0F, 1.0F, 0.05F, "x"));
         this.angle = CustomGlintModule.this.addSetting(new SliderSetting(prefix + " angle", -90.0F, 90.0F, 10.0F, 1.0F, " deg"));
         this.style.visibleWhen(() -> CustomGlintModule.this.editing.is(prefix));
         this.pattern.visibleWhen(() -> CustomGlintModule.this.editing.is(prefix) && !this.style.is("Vanilla"));
         this.color.visibleWhen(() -> CustomGlintModule.this.editing.is(prefix) && (this.style.is("Solid") || this.style.is("Gradient")));
         this.color2.visibleWhen(() -> CustomGlintModule.this.editing.is(prefix) && this.style.is("Gradient"));
         this.brightness.visibleWhen(() -> CustomGlintModule.this.editing.is(prefix) && !this.style.is("Vanilla"));
         this.speed.visibleWhen(() -> CustomGlintModule.this.editing.is(prefix));
         this.scale.visibleWhen(() -> CustomGlintModule.this.editing.is(prefix));
         this.angle.visibleWhen(() -> CustomGlintModule.this.editing.is(prefix));
      }

      String signature() {
         String s = this.style.get() + "|" + this.pattern.get() + "|" + this.color.get() + "|" + this.color2.get() + "|" + this.brightness.getFloat();
         if (this.style.is("Chroma")) {
            s = s + "|" + Util.getMeasuringTimeMs() / 120L;
         }

         return s;
      }

      void update(MinecraftClient mc) {
         String sig = this.signature();
         if (!sig.equals(this.signature) || this.texture == null) {
            if (this.original == null) {
               this.original = CustomGlintModule.load(mc, this.textureId);
            }

            if (this.original != null) {
               this.signature = sig;
               int w = this.original.getWidth();
               int h = this.original.getHeight();
               if (this.texture == null) {
                  this.texture = new CustomGlintModule.GlintTexture("nexonclient_" + this.prefix.toLowerCase() + "_glint", w, h);
                  mc.getTextureManager().registerTexture(this.textureId, this.texture);
               }

               CustomGlintModule.paint(this.texture.getImage(), this.original, this);
               this.texture.upload();
            }
         }
      }

      void restore(MinecraftClient mc) {
         if (this.texture != null) {
            mc.getTextureManager().destroyTexture(this.textureId);
            this.texture = null;
         }

         this.signature = "";
      }
   }
}
