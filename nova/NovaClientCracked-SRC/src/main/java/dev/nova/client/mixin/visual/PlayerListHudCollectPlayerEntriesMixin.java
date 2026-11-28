package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListHud.class)
public abstract class PlayerListHudCollectPlayerEntriesMixin {
   private static final int G = 80;
   private static final String B = "\ud83d\udcf9";
   private static final int E = 16711808;
   private static final int A = 3974394;
   private static PlayerListEntry C;
   private static UUID D;
   private static String F = "";
   @Shadow
   @Final
   private MinecraftClient client;

   @Inject(method = "collectPlayerEntries", at = @At("RETURN"), cancellable = true)
   private void onCollectPlayerEntries(CallbackInfoReturnable<List<PlayerListEntry>> var1) {
      if (C() && this.client != null && this.client.player != null) {
         ClientPlayNetworkHandler var2 = this.client.getNetworkHandler();
         if (var2 != null) {
            UUID var3 = this.client.player.getUuid();
            PlayerListEntry var4 = var2.getPlayerListEntry(var3);
            if (var4 == null) {
               if (C == null || !var3.equals(D)) {
                  C = new PlayerListEntry(this.client.player.getGameProfile(), false);
                  D = var3;
               }

               var4 = C;
            }

            List var5 = (List)var1.getReturnValue();
            ArrayList var6 = new ArrayList(81);
            if (var5 != null) {
               for (PlayerListEntry var8 : (Iterable<PlayerListEntry>)(Iterable<?>)(var5)) {
                  if (var8 != null && var8.getProfile() != null && !var3.equals(var8.getProfile().id())) {
                     var6.add(var8);
                  }
               }
            }

            int var10 = A(var6);
            if (var10 < 0) {
               int var11 = B(var6);
               String var9 = B();
               var10 = var11;

               while (var10 < var6.size() && A((PlayerListEntry)var6.get(var10)).compareTo(var9) <= 0) {
                  var10++;
               }
            }

            if (var10 < 80) {
               var6.add(var10, var4);

               while (var6.size() > 80) {
                  var6.remove(var6.size() - 1);
               }

               var1.setReturnValue(List.copyOf(var6));
            }
         }
      }
   }

   private static int A(List<PlayerListEntry> var0) {
      String var1 = A();
      if (var1.isEmpty()) {
         return -1;
      }

      for (int var2 = 0; var2 < var0.size(); var2++) {
         PlayerListEntry var3 = (PlayerListEntry)var0.get(var2);
         Text var4 = var3 == null ? null : var3.getDisplayName();
         if (var4 != null && var4.getString().contains(var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static String A() {
      return "\ud83d\udcf9";
   }

   @Inject(method = "getPlayerName", at = @At("HEAD"), cancellable = true)
   private void onGetPlayerName(PlayerListEntry var1, CallbackInfoReturnable<Text> var2) {
      if (C() && this.client != null && this.client.player != null && var1 != null && var1.getProfile() != null) {
         if (this.client.player.getUuid().equals(var1.getProfile().id())) {
            MutableText var3 = Text.empty();
            var3.append(Text.literal("\ud83d\udcf9").withColor(16711808));
            if (NovaSettings.isFakeMediaShowPluses()) {
               var3.append(Text.literal(NovaSettings.Æ()).withColor(3974394));
            }

            var3.append(Text.literal(B()).withColor(16777215));
            String var4 = B() + ":" + NovaSettings.getFakeMediaPlusCount() + ":" + NovaSettings.isFakeMediaShowPluses();
            if (!var4.equals(F)) {
               F = var4;
               int var5 = this.client.textRenderer.getWidth("\ud83d\udcf9");
               int var6 = this.client.textRenderer.getWidth("+");
               System.out
                  .println(
                     "FAKE_MEDIA_IDENTITY_RENDER name="
                        + B()
                        + " tvVisible="
                        + (var5 > 0)
                        + " tvColor=#FF0080 plusVisible="
                        + (NovaSettings.isFakeMediaShowPluses() && var6 > 0)
                        + " plusCount="
                        + NovaSettings.getFakeMediaPlusCount()
                        + " plusColor=#3CA4FA"
                  );
            }

            var2.setReturnValue(var3);
         }
      }
   }

   private static int B(List<PlayerListEntry> var0) {
      int var1 = 0;

      for (int var2 = 1; var2 < var0.size(); var2++) {
         String var3 = A((PlayerListEntry)var0.get(var2 - 1));
         String var4 = A((PlayerListEntry)var0.get(var2));
         if (var3.compareTo(var4) > 0) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static String A(PlayerListEntry var0) {
      return var0 != null && var0.getProfile() != null && var0.getProfile().name() != null ? var0.getProfile().name().trim() : "";
   }

   private static String B() {
      String var0 = NovaSettings.getFakeMediaCustomName();
      return var0 != null && !var0.isBlank() ? var0.trim() : "";
   }

   private static boolean C() {
      return NovaSettings.ø() && NovaSettings.isFakeMediaMasterEnabled() && NovaSettings.isFakeMediaPlayerListEnabled();
   }
}
