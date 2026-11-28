package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.CapeTexture;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.Setting;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Identifier;
import net.minecraft.util.AssetInfo.TextureAsset;
import net.minecraft.util.AssetInfo.TextureAssetInfo;

public class Capes extends Module {
   private static final TextureAsset ELYTRA = new TextureAssetInfo(Identifier.ofVanilla("entity/equipment/wings/elytra"));
   public final Setting<Capes.Style> style = this.add(
      new EnumSetting<>(
         "Style",
         "Sober is the glowing SC logo on dark charcoal. Sober Shine has a light that sweeps over it. Neon Logo draws the logo as flickering white neon. Drip shows the SOBER CLIENT lettering with silver drops running down. Badge shows the round Sober badge turning slowly. Wordmark shows the SOBER CLIENT lettering with the SC logo. Lightning flashes white bolts behind the logo. Night Sky has twinkling stars and a glowing logo. Smoke has slowly rising silver smoke. Chrome shimmers like polished metal.",
         Capes.Style.SoberShine
      )
   );
   public final Setting<Boolean> effects = this.add(new BoolSetting("Effects", "Plays the moving effect of the style. Off keeps the cape still.", true));
   public final Setting<Boolean> alwaysShow = this.add(
      new BoolSetting("Always Show", "Shows the cape even when capes are turned off in your skin settings.", true)
   );

   public Capes() {
      super("Capes", "A SoberClient cape with the logo in different styles and effects. Only you can see it.", Category.VISUALS);
   }

   public static void apply(PlayerLikeEntity entity, PlayerEntityRenderState state) {
      if (entity == mc.player) {
         Capes module = SoberClient.MODULES.get(Capes.class);
         if (module != null && module.isActive()) {
            TextureAsset cape = CapeTexture.asset(module.style.get(), module.effects.get());
            SkinTextures skin = state.skinTextures;
            state.skinTextures = new SkinTextures(skin.body(), cape, skin.elytra() != null ? skin.elytra() : ELYTRA, skin.model(), skin.secure());
            if (module.alwaysShow.get()) {
               state.capeVisible = true;
            }
         }
      }
   }

   public enum Style {
      Sober("Sober"),
      SoberShine("Sober Shine"),
      NeonBottle("Neon Logo"),
      Drip("Drip"),
      Badge("Badge"),
      Wordmark("Wordmark"),
      Lightning("Lightning"),
      NightSky("Night Sky"),
      Smoke("Smoke"),
      Chrome("Chrome");

      private final String label;

      Style(String label) {
         this.label = label;
      }

      @Override
      public String toString() {
         return this.label;
      }
   }
}
