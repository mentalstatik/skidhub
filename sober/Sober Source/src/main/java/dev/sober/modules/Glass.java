package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.mixin.GameRendererAccessor;
import dev.sober.mixin.GuiRendererAccessor;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.GlassGear;
import dev.sober.render.GlassLayers;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.Setting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.item.ItemDisplayContext;

public class Glass extends Module {
   public final Setting<Boolean> self = this.add(new BoolSetting("Self", "Turns you into glass.", true));
   public final Setting<Boolean> others = this.add(new BoolSetting("Other Players", "Turns other players into glass.", true));
   public final Setting<Boolean> gear = this.add(new BoolSetting("Armor & Elytra", "Armor, elytras and capes of glass players are glass too.", true));
   public final Setting<Boolean> items = this.add(
         new BoolSetting("Items", "Items in the world are glass too: held items, dropped items and item frames.", true)
      )
      .onChanged(v -> refreshItems());
   public final Setting<Boolean> inventory = this.add(new BoolSetting("Inventory", "Items in your inventory, hotbar and menus are glass too.", true))
      .onChanged(v -> refreshItems());
   public final Setting<Color> tint = this.add(new ColorSetting("Tint", "Color of the glass.", new Color(226, 238, 255, 255))).onChanged(v -> refreshItems());

   public Glass() {
      super("Glass", "Players, their armor and all items made of clear glass with glowing edges. Only you can see it.", Category.VISUALS);
   }

   @Override
   public void onEnable() {
      refreshItems();
   }

   @Override
   public void onDisable() {
      refreshItems();
   }

   private static void refreshItems() {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null) {
         client.execute(() -> {
            if (client.gameRenderer != null) {
               GuiRenderer gui = ((GameRendererAccessor)client.gameRenderer).sober$getGuiRenderer();
               if (gui != null) {
                  ((GuiRendererAccessor)gui).sober$resetItemAtlas();
                  ((GuiRendererAccessor)gui).sober$clearOversizedItems();
               }
            }
         });
      }
   }

   private static Glass active() {
      Glass module = SoberClient.MODULES.get(Glass.class);
      return module != null && module.isActive() ? module : null;
   }

   public static boolean applies(Object state) {
      if (state instanceof PlayerEntityRenderState player) {
         Glass module = active();
         if (module == null) {
            return false;
         }

         boolean own = mc.player != null && player.id == mc.player.getId();
         return own ? module.self.get() : module.others.get();
      } else {
         return false;
      }
   }

   public static RenderLayer layer(PlayerEntityRenderState state) {
      return GlassLayers.player(state.skinTextures.model() == PlayerSkinType.SLIM);
   }

   public static int tint() {
      Glass module = active();
      return 0xFF000000 | (module == null ? 14872319 : module.tint.get().packed() & 16777215);
   }

   public static boolean glassGear(Object state) {
      Glass module = active();
      return module != null && module.gear.get() && applies(state);
   }

   public static void gear(boolean on) {
      GlassGear.set(on);
   }

   public static RenderLayer item(RenderLayer layer, ItemDisplayContext context) {
      Glass module = active();
      if (module == null) {
         return layer;
      }

      boolean gui = context == ItemDisplayContext.GUI;
      if (gui ? module.inventory.get() : module.items.get()) {
         if (layer == TexturedRenderLayers.getItemTranslucentCull()) {
            return GlassLayers.item(false, gui);
         } else {
            return layer != TexturedRenderLayers.getBlockTranslucentCull()
                  && layer != TexturedRenderLayers.getEntityCutout()
                  && layer != TexturedRenderLayers.getEntitySolid()
               ? layer
               : GlassLayers.item(true, gui);
         }
      } else {
         return layer;
      }
   }
}
