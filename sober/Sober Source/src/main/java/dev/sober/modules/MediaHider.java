package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;

public class MediaHider extends Module {
   private static volatile MediaHider instance;
   private final Setting<Boolean> autoFit = this.add(
      new BoolSetting(
         "Auto Fit",
         "Fits the pictures automatically and exactly over the item slots and the hotbar, also over the offhand slot when you hold something there. Turn off to set size and position by hand.",
         true
      )
   );
   private final Setting<Boolean> inventory;
   private final Setting<MediaHider.Area> inventoryArea;
   private final Setting<MediaHider.Picture> inventoryPicture;
   private final Setting<MediaHider.Fit> inventoryFit;
   private final Setting<Integer> inventorySize;
   private final Setting<Integer> inventoryX;
   private final Setting<Integer> inventoryY;
   private final Setting<Boolean> tooltips;
   private final Setting<Boolean> hotbar;
   private final Setting<MediaHider.Picture> hotbarPicture;
   private final Setting<MediaHider.Fit> hotbarFit;
   private final Setting<Integer> hotbarWidth;
   private final Setting<Integer> hotbarHeight;
   private final Setting<Integer> hotbarY;
   private final Setting<Boolean> heldName;
   private final Setting<Integer> opacity;

   public MediaHider() {
      super("Media Hider", "Covers your inventory and hotbar with the SoberClient banner, for videos and streams.", Category.CLIENT);
      this.group("Inventory");
      this.inventory = this.add(
         new BoolSetting(
            "Hide Inventory",
            "Covers your own inventory with the picture while you have it open with E. Chests, shulkers and other containers stay visible.",
            true
         )
      );
      this.inventoryArea = this.add(
            new EnumSetting<>(
               "Inventory Area",
               "Items covers exactly the item slots of your inventory and hotbar row. Window covers the whole inventory window.",
               MediaHider.Area.Items
            )
         )
         .visible(() -> this.inventory.get() && !this.autoFit.get());
      this.inventoryPicture = this.add(new EnumSetting<>("Inventory Picture", "Picture that covers the inventory.", MediaHider.Picture.Banner))
         .visible(this.inventory::get);
      this.inventoryFit = this.add(
            new EnumSetting<>(
               "Inventory Fit",
               "Cover fills the whole area, Contain shows the whole picture on a dark background, Stretch squeezes it to fit.",
               MediaHider.Fit.Cover
            )
         )
         .visible(this.inventory::get);
      this.inventorySize = this.add(new IntSetting("Inventory Size", "Size of the cover compared to the covered area, in percent.", 104, 50, 250))
         .visible(() -> this.inventory.get() && !this.autoFit.get());
      this.inventoryX = this.add(new IntSetting("Inventory Offset X", "Moves the inventory cover left or right.", 0, -300, 300))
         .visible(() -> this.inventory.get() && !this.autoFit.get());
      this.inventoryY = this.add(new IntSetting("Inventory Offset Y", "Moves the inventory cover up or down.", 0, -300, 300))
         .visible(() -> this.inventory.get() && !this.autoFit.get());
      this.tooltips = this.add(new BoolSetting("Hide Tooltips", "Hides item names and tooltips while the inventory is covered.", true))
         .visible(this.inventory::get);
      this.group("Hotbar");
      this.hotbar = this.add(new BoolSetting("Hide Hotbar", "Covers the hotbar at the bottom of the screen.", true));
      this.hotbarPicture = this.add(new EnumSetting<>("Hotbar Picture", "Picture that covers the hotbar.", MediaHider.Picture.Strip)).visible(this.hotbar::get);
      this.hotbarFit = this.add(
            new EnumSetting<>(
               "Hotbar Fit",
               "Cover fills the whole area, Contain shows the whole picture on a dark background, Stretch squeezes it to fit.",
               MediaHider.Fit.Cover
            )
         )
         .visible(this.hotbar::get);
      this.hotbarWidth = this.add(new IntSetting("Hotbar Width", "Width of the cover compared to the hotbar, in percent.", 110, 50, 400))
         .visible(() -> this.hotbar.get() && !this.autoFit.get());
      this.hotbarHeight = this.add(new IntSetting("Hotbar Height", "Height of the cover compared to the hotbar, in percent.", 110, 50, 600))
         .visible(() -> this.hotbar.get() && !this.autoFit.get());
      this.hotbarY = this.add(new IntSetting("Hotbar Offset Y", "Moves the hotbar cover up or down.", 0, -200, 200))
         .visible(() -> this.hotbar.get() && !this.autoFit.get());
      this.heldName = this.add(new BoolSetting("Hide Item Name", "Hides the name of the held item that pops up above the hotbar.", true))
         .visible(this.hotbar::get);
      this.group("Look");
      this.opacity = this.add(new IntSetting("Opacity", "How solid the pictures are in percent.", 100, 10, 100));
      instance = this;
   }

   private static MediaHider active() {
      MediaHider module = instance;
      return module != null && module.isActive() ? module : null;
   }

   private boolean covers(Screen screen) {
      return this.inventory.get() && (screen instanceof InventoryScreen || screen instanceof CreativeInventoryScreen);
   }

   public static boolean hidesTooltips(Screen screen) {
      MediaHider module = active();
      return module != null && module.tooltips.get() && module.covers(screen);
   }

   public static boolean hidesHeldName() {
      MediaHider module = active();
      return module != null && module.hotbar.get() && module.heldName.get();
   }

   public static void coverScreen(DrawContext context, Screen screen, int x, int y, int width, int height, ScreenHandler handler) {
      MediaHider module = active();
      if (module != null && module.covers(screen)) {
         boolean auto = module.autoFit.get();
         if ((auto || module.inventoryArea.get() == MediaHider.Area.Items) && handler != null) {
            int minX = Integer.MAX_VALUE;
            int minY = Integer.MAX_VALUE;
            int maxX = Integer.MIN_VALUE;
            int maxY = Integer.MIN_VALUE;

            for (Slot slot : handler.slots) {
               if (itemSlot(slot)) {
                  minX = Math.min(minX, slot.x);
                  minY = Math.min(minY, slot.y);
                  maxX = Math.max(maxX, slot.x + 16);
                  maxY = Math.max(maxY, slot.y + 16);
               }
            }

            if (minX <= maxX) {
               x += minX - 1;
               y += minY - 1;
               width = maxX - minX + 2;
               height = maxY - minY + 2;
            }
         }

         float scale = auto ? 1.0F : module.inventorySize.get().intValue() / 100.0F;
         int w = Math.round(width * scale);
         int h = Math.round(height * scale);
         int cx = x + width / 2 + (auto ? 0 : module.inventoryX.get());
         int cy = y + height / 2 + (auto ? 0 : module.inventoryY.get());
         context.createNewRootLayer();
         module.picture(context, module.inventoryPicture.get(), module.inventoryFit.get(), cx - w / 2, cy - h / 2, w, h);
      }
   }

   private static boolean itemSlot(Slot slot) {
      return slot.inventory instanceof PlayerInventory
         ? slot.getIndex() < 36
         : !(slot.inventory instanceof RecipeInputInventory) && !(slot.inventory instanceof CraftingResultInventory);
   }

   public static void coverHotbar(DrawContext context) {
      MediaHider module = active();
      MinecraftClient mc = MinecraftClient.getInstance();
      if (module != null && module.hotbar.get() && !mc.options.hudHidden && mc.player != null && !mc.player.isSpectator()) {
         int sw = context.getScaledWindowWidth();
         int sh = context.getScaledWindowHeight();
         if (module.autoFit.get()) {
            int left = sw / 2 - 92;
            int right = sw / 2 + 92;
            if (!mc.player.getOffHandStack().isEmpty()) {
               if (mc.player.getMainArm() == Arm.RIGHT) {
                  left -= 29;
               } else {
                  right += 29;
               }
            }

            module.picture(context, module.hotbarPicture.get(), module.hotbarFit.get(), left, sh - 24, right - left, 24);
         } else {
            int w = Math.round(182 * module.hotbarWidth.get() / 100.0F);
            int h = Math.round(22 * module.hotbarHeight.get() / 100.0F);
            int x = sw / 2 - w / 2;
            int y = sh - h - module.hotbarY.get();
            module.picture(context, module.hotbarPicture.get(), module.hotbarFit.get(), x, y, w, h);
         }
      }
   }

   private void picture(DrawContext context, MediaHider.Picture picture, MediaHider.Fit fit, int x, int y, int w, int h) {
      if (w > 0 && h > 0) {
         int alpha = Math.round(255 * this.opacity.get() / 100.0F);
         int color = alpha << 24 | 16777215;
         int tw = picture.width;
         int th = picture.height;
         switch (fit) {
            case Cover: {
               float scale = Math.max((float)w / tw, (float)h / th);
               int rw = Math.max(1, Math.round(w / scale));
               int rh = Math.max(1, Math.round(h / scale));
               float u = (tw - rw) / 2.0F;
               float v = (th - rh) / 2.0F;
               context.drawTexture(RenderPipelines.GUI_TEXTURED, picture.texture, x, y, u, v, w, h, rw, rh, tw, th, color);
               break;
            }
            case Contain: {
               context.fill(x, y, x + w, y + h, alpha << 24 | 921104);
               float scale = Math.min((float)w / tw, (float)h / th);
               int dw = Math.max(1, Math.round(tw * scale));
               int dh = Math.max(1, Math.round(th * scale));
               context.drawTexture(RenderPipelines.GUI_TEXTURED, picture.texture, x + (w - dw) / 2, y + (h - dh) / 2, 0.0F, 0.0F, dw, dh, tw, th, tw, th, color);
               break;
            }
            case Stretch:
               context.drawTexture(RenderPipelines.GUI_TEXTURED, picture.texture, x, y, 0.0F, 0.0F, w, h, tw, th, tw, th, color);
         }
      }
   }

   @Override
   public boolean showInHud() {
      return false;
   }

   public enum Area {
      Items,
      Window;
   }

   public enum Fit {
      Cover,
      Contain,
      Stretch;
   }

   public enum Picture {
      Banner("Sober Banner", "sober_banner", 1774, 887),
      Discord("Discord Banner", "sober_discord", 1774, 887),
      Strip("Sober Strip", "sober_strip", 1774, 95),
      Bottle("SC Logo", "sober_bottle", 512, 512);

      private final String title;
      private final Identifier texture;
      private final int width;
      private final int height;

      Picture(String title, String file, int width, int height) {
         this.title = title;
         this.texture = Identifier.of("sober", "textures/mediahider/" + file + ".png");
         this.width = width;
         this.height = height;
      }

      @Override
      public String toString() {
         return this.title;
      }
   }
}
