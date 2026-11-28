package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.hud.KryptonBridge;
import dev.larp.addon.util.GifFrames;
import dev.larp.addon.util.ImageMode;
import dev.larp.addon.util.LarpRichPresence;
import dev.larp.addon.util.LastValue;
import dev.larp.addon.util.WindowTheme;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.RenderingHints.Key;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.imageio.ImageIO;
import meteordevelopment.discordipc.DiscordIPC;
import meteordevelopment.discordipc.RichPresence;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.orbit.EventHandler;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.util.Icons;
import net.minecraft.client.util.Window;
import net.minecraft.resource.DefaultResourcePack;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.system.MemoryUtil;

public class Client extends Module {
   private static final int[] ICON_SIZES;
   private static final int[] ANIM_SIZES;
   private static final RichPresence rpc = new LarpRichPresence();
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> richPresence;
   private final Setting<Boolean> exposeServer;
   private final Setting<ImageMode> instance;
   private final Setting<Boolean> watermark;
   private final Setting<Integer> watermarkX;
   private final Setting<Integer> watermarkY;
   private String line1;
   private String line2;
   private int retry;
   private boolean dragging;
   private int grabX;
   private int grabY;
   private boolean wasDown;
   private boolean titleBarWarned;
   private String titleBefore;
   private ImageMode appliedInstance;
   private long appliedWindow;
   private long windowRetryAt;
   private boolean windowDirty;
   private volatile boolean effectsActive;
   private Buffer[] gifIcons;
   private ByteBuffer[][] gifPixels;
   private int[] gifDelays;
   private int gifTotalMs;
   private long gifStart;
   private int gifFrame;
   private static final double WATERMARK_DEFAULT = 8.0;
   private static final double WATERMARK_SCALE = 2.0;

   private static ByteBuffer rgba(BufferedImage var0) {
      int var17 = var0.getWidth();
      int var19 = var0.getHeight();
      ByteBuffer var23 = MemoryUtil.memAlloc(var17 * var19 * 4);

      for (int var34 : var0.getRGB(0, 0, var17, var19, null, 0, var17)) {
         var23.put((byte)(var34 >> 16));
         var23.put((byte)(var34 >> 8));
         var23.put((byte)var34);
         var23.put((byte)(var34 >>> 24));
      }

      return var23.flip();
   }

   public Client() {
      super(LarpAddon.MISC, "client", "the discord presence, the hud watermark and the window name");
      SettingGroup var22 = this.settings.getDefaultGroup();
      this.sgGeneral = var22;
      Setting var25 = this.sgGeneral
         .add(new Builder().name("rich-presence").description("shows the addon on your discord profile").defaultValue(false).build());
      this.richPresence = var25;
      SettingGroup var10000 = this.sgGeneral;
      Builder var10001 = new Builder().name("expose-server").description("shows the server you are playing on instead of the module count").defaultValue(false);
      Setting<Boolean> var116 = this.richPresence;
      Setting var28 = var10000.add(var10001.visible(var116::get).build());
      this.exposeServer = var28;
      Setting var31 = this.sgGeneral
         .add(
            ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                           .name("instance"))
                        .description("puts the addon in the window title, and the logo or the spinning gif on the window"))
                     .defaultValue(ImageMode.Gif))
                  .onChanged(v -> this.instanceToggle((ImageMode)v)))
               .build()
         );
      this.instance = var31;
      Setting var34 = this.sgGeneral
         .add(new Builder().name("watermark").description("shows the watermark on the hud; open chat and drag it to move it").defaultValue(true).build());
      this.watermark = var34;
      Setting var37 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.IntSetting.Builder().name("watermark-x").defaultValue(-1).visible(() -> false).build());
      this.watermarkX = var37;
      Setting var40 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.IntSetting.Builder().name("watermark-y").defaultValue(-1).visible(() -> false).build());
      this.watermarkY = var40;
      this.line1 = "";
      this.line2 = "";
      this.appliedInstance = ImageMode.Off;
      this.windowDirty = true;
      this.gifFrame = -1;
      this.runInMainMenu = true;
   }

   private void connect() {
      DiscordIPC.start(1537447411515920394L, () -> {
         if (this.effectsActive && this.isActive() && this.richPresence.get()) {
            long var21 = System.currentTimeMillis() / 1000L;
            rpc.setStart(var21);
            rpc.setLargeImage("img1", "larp addon");
            this.line1 = "";
            this.line2 = "";
            this.push();
         }
      });
   }

   private static BufferedImage resize(BufferedImage var0, int var1, int var2, int var3) {
      BufferedImage var4 = new BufferedImage(var1, var2, var3);
      Graphics2D var13 = var4.createGraphics();
      Key var21 = RenderingHints.KEY_INTERPOLATION;
      Object var25 = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
      var13.setRenderingHint(var21, var25);
      Key var22 = RenderingHints.KEY_RENDERING;
      Object var26 = RenderingHints.VALUE_RENDER_QUALITY;
      var13.setRenderingHint(var22, var26);
      Key var23 = RenderingHints.KEY_ALPHA_INTERPOLATION;
      Object var27 = RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY;
      var13.setRenderingHint(var23, var27);
      var13.drawImage(var0, 0, 0, var1, var2, null);
      var13.dispose();
      return var4;
   }

   private void push() {
      Modules var1 = Modules.get();
      if (var1 != null) {
         int var5 = 0;
         int var6 = 0;

         for (Module var21 : var1.getAll()) {
            if (ours(var21)) {
               var5++;
               if (var21.isActive()) {
                  var6++;
               }
            }
         }

         String var26 = versionText();
         String var27 = "running larp addon " + var26;
         ServerInfo var30 = this.mc.getCurrentServerEntry();
         String var54;
         if (this.exposeServer.get() && var30 != null && var30.address != null && !var30.address.isBlank()) {
            var54 = "playing on " + var30.address;
         } else {
            var54 = "using " + var6 + "/" + var5 + " modules";
         }

         if (!var27.equals(this.line1) || !var54.equals(this.line2)) {
            this.line1 = var27;
            this.line2 = var54;
            rpc.setDetails(var27);
            rpc.setState(var54);
            DiscordIPC.setActivity(rpc);
         }
      }
   }

   private BufferedImage firstFrame() {
      File var1 = new File("E:\\spin crop.gif");
      if (!var1.isFile()) {
         return null;
      } else {
         try {
            return GifFrames.read(var1).frames[0];
         } catch (Throwable var4) {
            Object[] var28 = new Object[]{"E:\\spin crop.gif", var4};
            this.warning("could not read %s: %s \u2014 using the jar's logo", var28);
            return null;
         }
      }
   }

   private void endDrag() {
      this.dragging = false;
      Modules var4 = Modules.get();
      if (var4 != null) {
         var4.save();
      }
   }

   private void syncWindow() {
      if (this.instance != null && this.mc.getWindow() != null) {
         ImageMode var26;
         if (this.effectsActive && this.isActive()) {
            var26 = this.instance.get();
         } else {
            var26 = ImageMode.Off;
         }

         ImageMode var9 = var26;
         if (var26 != ImageMode.Off) {
            long var10 = this.mc.getWindow().getHandle();
            if (var10 == 0L) {
               return;
            }

            if (!this.windowDirty && this.appliedInstance == var26 && this.appliedWindow == var10) {
               return;
            }

            long var12 = System.currentTimeMillis();
            if (var12 < this.windowRetryAt) {
               return;
            }

            try {
               this.stopAnimation();
               boolean var68;
               if (var9 == ImageMode.Gif) {
                  var68 = true;
               } else {
                  var68 = false;
               }

               this.brandWindow(var68);
               this.applyTitleBar();
               this.appliedInstance = var9;
               this.appliedWindow = var10;
               this.windowDirty = false;
               return;
            } catch (Throwable var11) {
               this.restoreWindow();
               long var75 = var12 + 2000L;
               this.windowRetryAt = var75;
               Object[] var88 = new Object[]{var11};
               this.warning("could not change the window: %s", var88);
               return;
            }
         }

         if (this.appliedInstance != ImageMode.Off || this.titleBefore != null || this.gifIcons != null) {
            this.restoreWindow();
            return;
         }
      }
   }

   private void animate() {
      if (this.gifIcons != null && this.gifIcons.length != 0 && this.gifTotalMs > 0) {
         long var5 = Math.floorMod(System.currentTimeMillis() - this.gifStart, this.gifTotalMs);
         int var7 = this.gifIcons.length - 1;
         long var8 = 0L;

         for (int var10 = 0; var10 < this.gifDelays.length; var10++) {
            var8 += this.gifDelays[var10];
            if (var5 < var8) {
               var7 = var10;
               break;
            }
         }

         if (var7 != this.gifFrame) {
            this.gifFrame = var7;
            GLFW.glfwSetWindowIcon(this.mc.getWindow().getHandle(), this.gifIcons[var7]);
         }
      }
   }

   private static boolean ours(Module var0) {
      return var0.category == LarpAddon.BASEFINDING || var0.category == LarpAddon.MISC;
   }

   private void applyIcons(BufferedImage... var1) {
      ByteBuffer[] var17 = new ByteBuffer[var1.length];

      try (Buffer var20 = GLFWImage.malloc(var1.length)) {
         for (int var8 = 0; var8 < var1.length; var8++) {
            var17[var8] = rgba(var1[var8]);
            var20.position(var8);
            var20.width(var1[var8].getWidth()).height(var1[var8].getHeight()).pixels(var17[var8]);
         }

         var20.position(0);
         GLFW.glfwSetWindowIcon(this.mc.getWindow().getHandle(), var20);
      } catch (Throwable var10) {
         for (ByteBuffer var48 : var17) {
            if (var48 != null) {
               MemoryUtil.memFree(var48);
            }
         }

         throw var10;
      }

      for (ByteBuffer var38 : var17) {
         if (var38 != null) {
            MemoryUtil.memFree(var38);
         }
      }
   }

   private void stillIcon() throws IOException {
      BufferedImage var5 = this.firstFrame();
      if (var5 == null) {
         try (InputStream var11 = logo()) {
            BufferedImage var13 = ImageIO.read(var11);
            if (var13 == null) {
               throw new IOException("logo did not decode");
            }

            var5 = cutOutBackground(var13);
         }
      }

      BufferedImage[] var28 = new BufferedImage[ICON_SIZES.length];

      for (int var45 = 0; var45 < ICON_SIZES.length; var45++) {
         var28[var45] = scaled(var5, ICON_SIZES[var45]);
      }

      this.applyIcons(var28);
   }

   private void dragEditor(DrawContext var1, int var2, int var3, int var4, int var5) {
      if (!(this.mc.currentScreen instanceof ChatScreen)) {
         if (this.dragging) {
            this.endDrag();
         }

         this.wasDown = false;
      } else {
         double var13 = this.mc.getWindow().getScaleFactor();
         double var15 = this.mc.mouse.getX() / var13;
         double var17 = this.mc.mouse.getY() / var13;
         boolean var57;
         if (GLFW.glfwGetMouseButton(this.mc.getWindow().getHandle(), 0) == 1) {
            var57 = true;
         } else {
            var57 = false;
         }

         if (var57 && !this.wasDown && !this.dragging && var15 >= var2 && var15 < var2 + var4 && var17 >= var3 && var17 < var3 + var5) {
            this.dragging = true;
            int var117 = (int)var15 - var2;
            this.grabX = var117;
            int var121 = (int)var17 - var3;
            this.grabY = var121;
         }

         if (!var57 && this.dragging) {
            this.endDrag();
         }

         if (this.dragging && var57) {
            int var92 = this.mc.getWindow().getScaledHeight();
            int var124 = Math.min(this.mc.getWindow().getScaledWidth() - var4, (int)var15 - this.grabX);
            int var94 = Math.max(0, var124);
            int var127 = Math.min(var92 - var5, (int)var17 - this.grabY);
            int var96 = Math.max(0, var127);
            this.watermarkX.set(var94);
            this.watermarkY.set(var96);
            var2 = var94;
            var3 = var96;
         }

         this.wasDown = var57;
         if (this.dragging) {
            int var182 = var2 + var4;
            int var192 = var3 + 1;
            var1.fill(var2, var3, var182, var192, -2130706433);
            int var171 = var3 + var5 - 1;
            int var186 = var2 + var4;
            int var195 = var3 + var5;
            var1.fill(var2, var171, var186, var195, -2130706433);
            int var188 = var2 + 1;
            int var198 = var3 + var5;
            var1.fill(var2, var3, var188, var198, -2130706433);
            int var138 = var2 + var4 - 1;
            int var190 = var2 + var4;
            int var201 = var3 + var5;
            var1.fill(var138, var3, var190, var201, -2130706433);
            return;
         }
      }
   }

   public boolean watermark() {
      return this.isActive() && this.watermark.get();
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.effectsActive && this.isActive()) {
         this.syncWindow();
         this.keepBranded();
         if (this.appliedInstance == ImageMode.Gif) {
            this.animate();
         }

         if (!this.richPresence.get()) {
            if (DiscordIPC.isConnected()) {
               DiscordIPC.stop();
            }

            this.retry = 0;
            return;
         }

         if (DiscordIPC.isConnected()) {
            this.retry = 0;
            this.push();
            return;
         }

         int var28 = this.retry + 1;
         this.retry = var28;
         if (var28 >= 100) {
            this.retry = 0;
            this.connect();
            return;
         }
      }
   }

   @Override
   public void onActivate() {
      this.effectsActive = true;
      this.retry = 0;
      this.dragging = false;
      this.wasDown = false;
      if (this.richPresence.get()) {
         this.connect();
      }

      ImageMode var19 = this.instance.get();
      this.instanceToggle(var19);
   }

   @EventHandler
   private void onRender2D(Render2DEvent var1) {
      if (this.isActive() && this.watermark.get() && var1.drawContext != null && KryptonBridge.usable()) {
         double var16 = this.mc.getWindow().getScaleFactor();
         boolean var106;
         if (this.watermarkX.get() >= 0 && this.watermarkY.get() >= 0) {
            var106 = true;
         } else {
            var106 = false;
         }

         double var63;
         if (var106) {
            var63 = this.watermarkX.get().intValue() * var16;
         } else {
            var63 = 8.0;
         }

         double var104;
         if (var106) {
            var104 = this.watermarkY.get().intValue() * var16;
         } else {
            var104 = 8.0;
         }

         String var66 = watermarkLabel();
         double var24 = KryptonBridge.draw(var1.drawContext, var66, var63, var104, 120, 175, 255, 255, 2.0);
         if (!(var24 <= 0.0)) {
            int var78 = (int)(var63 / var16);
            int var83 = (int)(var104 / var16);
            int var88 = (int)(var24 / var16);
            int var95 = (int)(KryptonBridge.height(2.0) / var16);
            this.dragEditor(var1.drawContext, var78, var83, var88, var95);
         }
      }
   }

   private static BufferedImage scaled(BufferedImage var0, int var1) {
      int var86 = var0.getWidth();
      int var104 = var0.getHeight();
      BufferedImage var8 = new BufferedImage(var86, var104, 3);
      Graphics2D var19 = var8.createGraphics();
      var19.drawImage(var0, 0, 0, null);
      var19.dispose();
      int var10 = var8.getWidth();
      int var11 = var8.getHeight();
      double var12 = Math.min((double)var1 / var10, (double)var1 / var11);
      int var66 = (int)Math.round(var10 * var12);
      int var35 = Math.max(1, var66);
      int var74 = (int)Math.round(var11 * var12);

      int var37;
      for (var37 = Math.max(1, var74); var10 / 2 > var35 && var11 / 2 > var37; var8 = resize(var8, var10, var11, 3)) {
         var10 /= 2;
         var11 /= 2;
      }

      BufferedImage var48 = new BufferedImage(var1, var1, 2);
      Graphics2D var50 = var48.createGraphics();
      Key var82 = RenderingHints.KEY_INTERPOLATION;
      Object var98 = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
      var50.setRenderingHint(var82, var98);
      Key var83 = RenderingHints.KEY_RENDERING;
      Object var99 = RenderingHints.VALUE_RENDER_QUALITY;
      var50.setRenderingHint(var83, var99);
      Key var84 = RenderingHints.KEY_ALPHA_INTERPOLATION;
      Object var100 = RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY;
      var50.setRenderingHint(var84, var100);
      int var103 = (var1 - var35) / 2;
      int var116 = (var1 - var37) / 2;
      var50.drawImage(var8, var103, var116, var35, var37, null);
      var50.dispose();
      return var48;
   }

   @Override
   public void onDeactivate() {
      this.effectsActive = false;
      DiscordIPC.stop();
      this.dragging = false;
      this.wasDown = false;
      this.mc.execute(this::syncWindow);
   }

   private static InputStream logo() throws IOException {
      InputStream var6 = Client.class.getResourceAsStream("/assets/larp_addon/logo.png");
      if (var6 == null) {
         throw new IOException("logo missing from the jar");
      } else {
         return var6;
      }
   }

   private void applyTitleBar() {
      if (this.mc.getWindow() != null) {
         boolean var18;
         if (this.effectsActive && this.isActive() && this.instance.get() != ImageMode.Off) {
            var18 = true;
         } else {
            var18 = false;
         }

         if (WindowTheme.available()) {
            long var7 = this.mc.getWindow().getHandle();
            if (var18) {
               WindowTheme.dark(var7, 0, 0, 0);
               return;
            }

            WindowTheme.reset(var7);
            return;
         }

         if (var18 && !this.titleBarWarned) {
            this.titleBarWarned = true;
            Object[] var40 = new Object[0];
            this.warning("this build of windows will not recolour the title bar", var40);
            return;
         }
      }
   }

   private void instanceToggle(ImageMode var1) {
      this.windowDirty = true;
      this.windowRetryAt = 0L;
      this.mc.execute(this::syncWindow);
   }

   private void keepBranded() {
      if (this.effectsActive && this.isActive() && this.appliedInstance != ImageMode.Off && this.titleBefore != null) {
         String var15 = LastValue.last();
         if (var15 != null) {
            if (var15.contains(" - larp addon ")) {
               return;
            }

            this.titleBefore = var15;
            Window var10000 = this.mc.getWindow();
            String var29 = versionText();
            var10000.setTitle(var15 + " - larp addon " + var29);
            return;
         }
      }
   }

   private boolean loadAnimation() {
      File var1 = new File("E:\\spin crop.gif");
      if (!var1.isFile()) {
         Object[] var111 = new Object[]{"E:\\spin crop.gif"};
         this.warning("no gif at %s \u2014 using the still logo", var111);
         return false;
      } else {
         try {
            GifFrames var22 = GifFrames.read(var1);
            Buffer[] var26 = new Buffer[var22.frames.length];
            ByteBuffer[][] var30 = new ByteBuffer[var22.frames.length][ANIM_SIZES.length];
            this.gifIcons = var26;
            this.gifPixels = var30;

            for (int var11 = 0; var11 < var22.frames.length; var11++) {
               Buffer var37 = GLFWImage.malloc(ANIM_SIZES.length);
               var26[var11] = var37;

               for (int var13 = 0; var13 < ANIM_SIZES.length; var13++) {
                  BufferedImage var44 = scaled(var22.frames[var11], ANIM_SIZES[var13]);
                  ByteBuffer var46 = rgba(var44);
                  var30[var11][var13] = var46;
                  var37.position(var13);
                  var37.width(var44.getWidth()).height(var44.getHeight()).pixels(var46);
               }

               var37.position(0);
               var26[var11] = var37;
            }

            this.gifIcons = var26;
            this.gifPixels = var30;
            this.gifDelays = var22.delays;
            int var103 = var22.totalMs;
            this.gifTotalMs = var103;
            long var104 = System.currentTimeMillis();
            this.gifStart = var104;
            this.gifFrame = -1;
            this.animate();
            return true;
         } catch (Throwable var10) {
            Object[] var117 = new Object[]{"E:\\spin crop.gif", var10};
            this.warning("could not read %s: %s \u2014 using the still logo", var117);
            this.stopAnimation();
            return false;
         }
      }
   }

   public void applyDefaults() {
      this.instance.set(ImageMode.Gif);
      this.watermark.set(true);
   }

   private void stopAnimation() {
      if (this.gifIcons != null) {
         for (Buffer var19 : this.gifIcons) {
            if (var19 != null) {
               var19.free();
            }
         }
      }

      if (this.gifPixels != null) {
         for (ByteBuffer[] var31 : this.gifPixels) {
            if (var31 != null) {
               for (ByteBuffer var39 : var31) {
                  if (var39 != null) {
                     MemoryUtil.memFree(var39);
                  }
               }
            }
         }
      }

      this.gifIcons = null;
      this.gifPixels = null;
      this.gifDelays = null;
      this.gifTotalMs = 0;
      this.gifFrame = -1;
   }

   private void brandWindow(boolean var1) throws IOException {
      if (this.titleBefore == null) {
         String var20 = this.windowTitle();
         this.titleBefore = var20;
         if (!this.titleBefore.contains(" - larp addon ")) {
            Window var10000 = this.mc.getWindow();
            String var10001 = this.titleBefore;
            String var27 = versionText();
            var10000.setTitle(var10001 + " - larp addon " + var27);
         }
      }

      if (!var1 || !this.loadAnimation()) {
         this.stillIcon();
      }
   }

   private void restoreWindow() {
      this.stopAnimation();
      if (this.mc.getWindow() != null) {
         this.unbrandWindow();
         WindowTheme.reset(this.mc.getWindow().getHandle());
      }

      this.appliedInstance = ImageMode.Off;
      this.appliedWindow = 0L;
      this.windowDirty = true;
   }

   private static BufferedImage cutOutBackground(BufferedImage var0) {
      int var18 = var0.getWidth();
      int var20 = var0.getHeight();
      int[] var22 = var0.getRGB(0, 0, var18, var20, null, 0, var18);
      int var25 = var22.length;

      for (int var14 = 0; var14 < var25; var14++) {
         if (var22[var14] >>> 24 != 255) {
            return var0;
         }
      }

      for (int var112 = 0; var112 < var22.length; var112++) {
         int var31 = var22[var112];
         int var34 = var31 >> 16 & 0xFF;
         int var37 = var31 >> 8 & 0xFF;
         int var39 = var31 & 0xFF;
         int var63 = Math.max(var37, var39);
         int var41 = Math.max(var34, var63);
         if (var41 == 0) {
            var22[var112] = 0;
         } else {
            int var10002 = var41 << 24;
            int var92 = var34 * 255 / var41;
            var10002 |= Math.min(255, var92) << 16;
            int var96 = var37 * 255 / var41;
            var10002 |= Math.min(255, var96) << 8;
            int var100 = var39 * 255 / var41;
            var22[var112] = var10002 | Math.min(255, var100);
         }
      }

      BufferedImage var45 = new BufferedImage(var18, var20, 2);
      var45.setRGB(0, 0, var18, var20, var22, 0, var18);
      return var45;
   }

   private String windowTitle() {
      String var1 = LastValue.last();
      return var1 == null ? "Minecraft" : var1;
   }

   private static String watermarkLabel() {
      String var0 = versionText();
      return "larp " + var0;
   }

   public static String versionText() {
      ModContainer var10 = FabricLoader.getInstance().getModContainer("larp_addon").orElse(null);
      if (var10 == null) {
         return "v?";
      } else {
         String var14 = var10.getMetadata().getName();
         int var16 = var14.lastIndexOf(" v");
         if (var16 >= 0) {
            String var19 = var14.substring(var16 + 1);
            if (var19.length() > 1 && Character.isDigit(var19.charAt(1))) {
               return var19;
            }
         }

         return "v" + var10.getMetadata().getVersion().getFriendlyString();
      }
   }

   private void unbrandWindow() {
      if (this.titleBefore != null) {
         String var11 = LastValue.last();
         Window var14 = this.mc.getWindow();
         String var30;
         if (var11 != null && !var11.contains(" - larp addon ")) {
            var30 = var11;
         } else {
            var30 = this.titleBefore;
         }

         var14.setTitle(var30);

         try {
            Window var17 = this.mc.getWindow();
            DefaultResourcePack var25 = this.mc.getDefaultResourcePack();
            Icons var38;
            if (SharedConstants.getGameVersion().stable()) {
               var38 = Icons.RELEASE;
            } else {
               var38 = Icons.SNAPSHOT;
            }

            var17.setIcon(var25, var38);
         } catch (Throwable var7) {
            Object[] var37 = new Object[]{var7};
            this.warning("could not put the vanilla icon back: %s", var37);
         }

         this.titleBefore = null;
      }
   }

   static {
      int[] var29 = new int[]{16, 24, 32, 48, 64, 128};
      ICON_SIZES = var29;
      int[] var31 = new int[]{16, 24, 32, 48, 64};
      ANIM_SIZES = var31;
   }
}
