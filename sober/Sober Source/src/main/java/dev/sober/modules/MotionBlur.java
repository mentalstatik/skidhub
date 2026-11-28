package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.util.Identifier;

public class MotionBlur extends Module {
   private static final Identifier EFFECT = Identifier.of("sober", "motion_blur");
   private static final Identifier STRENGTH = Identifier.of("sober", "textures/effect/motion_strength.png");
   private final Setting<Integer> strength = this.add(
      new IntSetting("Strength", "How long the motion trail lasts. Higher is blurrier. 30 to 50 is subtle, 100 is very strong.", 40, 1, 100)
   );
   private final Setting<Boolean> fpsCompensated = this.add(
      new BoolSetting("FPS Compensated", "The trail lasts the same time at any FPS. Off makes the blur stronger at low FPS and weaker at high FPS.", true)
   );
   private NativeImageBackedTexture texture;
   private int frames;
   private int lastWidth;
   private int lastHeight;
   private long lastFrame;

   public MotionBlur() {
      super("Motion Blur", "Smooth motion blur on the world when you move or turn. The HUD and menus stay sharp.", Category.VISUALS);
   }

   @Override
   public void onEnable() {
      this.frames = 0;
   }

   public static void apply(ObjectAllocator pool) {
      MotionBlur blur = SoberClient.MODULES.get(MotionBlur.class);
      if (blur != null && !FpsBooster.lowEnd()) {
         if (!blur.isActive()) {
            blur.frames = 0;
         } else {
            blur.render(pool);
         }
      }
   }

   private void render(ObjectAllocator pool) {
      Framebuffer framebuffer = mc.getFramebuffer();
      if (framebuffer.textureWidth != this.lastWidth || framebuffer.textureHeight != this.lastHeight) {
         this.lastWidth = framebuffer.textureWidth;
         this.lastHeight = framebuffer.textureHeight;
         this.frames = 0;
      }

      if (this.texture == null) {
         this.texture = new NativeImageBackedTexture(() -> "sober motion strength", new NativeImage(1, 1, false));
         mc.getTextureManager().registerTexture(STRENGTH, this.texture);
      }

      long now = System.nanoTime();
      float delta = this.lastFrame == 0L ? 0.016666668F : Math.max(0.001F, Math.min(0.25F, (float)(now - this.lastFrame) / 1.0E9F));
      this.lastFrame = now;
      float base = 0.75F * (float)Math.pow(this.strength.get().intValue() / 100.0, 1.3);
      float keep = this.fpsCompensated.get() ? (float)Math.pow(base, delta * 60.0F) : base;
      if (this.frames < 2) {
         keep = 0.0F;
      }

      this.frames++;
      int value = Math.round(Math.max(0.0F, Math.min(1.0F, keep)) * 255.0F);
      this.texture.getImage().setColorArgb(0, 0, 0xFF000000 | value << 16 | value << 8 | value);
      this.texture.upload();
      PostEffectProcessor processor = mc.getShaderLoader().loadPostEffect(EFFECT, DefaultFramebufferSet.MAIN_ONLY);
      if (processor != null) {
         processor.render(framebuffer, pool);
      }
   }

   @Override
   public String getInfoString() {
      return this.strength.get() + "%";
   }
}
