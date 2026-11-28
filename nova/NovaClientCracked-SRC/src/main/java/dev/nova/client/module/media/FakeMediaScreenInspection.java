package dev.nova.client.module.media;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.module.stats.VisualStatsScreenDecorator;
import java.util.Iterator;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class FakeMediaScreenInspection {
   private static long A = Long.MIN_VALUE;
   private static String C = "";
   private static int B = Integer.MIN_VALUE;

   private FakeMediaScreenInspection() {
   }

   public static boolean A(DrawContext var0, ItemStack var1, int var2, int var3) {
      if (B() && A() && var1 != null && !var1.isEmpty()) {
         Identifier var4 = Registries.ITEM.getId(var1.getItem());
         String var6;
         if (var4 == null) {
            var6 = "<unregistered>";
         } else {
            var6 = var4.toString();
         }

         if (!"minecraft:player_head".equals(var6)) {
            if (!var6.equals(C)) {
               C = var6;
               System.out.println("FAKE_STATS_HEAD_WIDGET matched=false item=" + var6);
            }

            return false;
         } else {
            ProfileTextureState var5 = MinecraftProfileTextures.getState();
            if (var5.status() == ProfileTextureState.LoadStatus.READY && var5.textures() != null) {
               PlayerSkinDrawer.draw(var0, var5.textures(), var2, var3, 16);
               if (A != var5.generation()) {
                  A = var5.generation();
                  System.out
                     .println(
                        "FAKE_STATS_HEAD_RENDER ready=true requested="
                           + var5.requestedName()
                           + " resolved="
                           + var5.resolvedName()
                           + " uuid="
                           + var5.profileId()
                           + " texture="
                           + var5.skinTexture()
                           + " generation="
                           + var5.generation()
                           + " renderer=vanilla_player_face base=true hat=true"
                     );
               }

               return true;
            } else {
               if (A != var5.generation()) {
                  A = var5.generation();
                  System.out
                     .println(
                        "FAKE_STATS_HEAD_RENDER ready=false requested="
                           + var5.requestedName()
                           + " state="
                           + var5.status()
                           + " generation="
                           + var5.generation()
                     );
               }

               return false;
            }
         }
      } else {
         return false;
      }
   }

   public static void A(Screen var0, DrawContext var1) {
      if (B() && var0 != null && var1 != null && A()) {
         if (MinecraftClient.getInstance() != null) {
            ProfileTextureState var2 = MinecraftProfileTextures.getState();
            if (var2.status() == ProfileTextureState.LoadStatus.READY && var2.textures() != null) {
               int var3 = -1;
               int var4 = -1;
               int var5 = -1;
               StringBuilder var6 = new StringBuilder();
               Iterator var7 = var0.children().iterator();

               while (true) {
                  boolean var12 = var7.hasNext();
                  if (!var12) {
                     if (var4 < 0 && var5 >= 0) {
                        var4 = var5 - 29;
                     }

                     if (var3 < 0 || var4 < 0) {
                        var3 = 476;
                        var4 = 77;
                     }

                     int var43 = System.identityHashCode(var0);
                     if (var43 != B) {
                        B = var43;
                        System.out.println("FAKE_STATS_WIDGET_LAYOUT " + var6);
                     }

                     PlayerSkinDrawer.draw(var1, var2.textures(), var3, var4, 8);
                     if (A != var2.generation()) {
                        A = var2.generation();
                        System.out
                           .println(
                              "FAKE_STATS_HEAD_SCREEN ready=true requested="
                                 + var2.requestedName()
                                 + " resolved="
                                 + var2.resolvedName()
                                 + " uuid="
                                 + var2.profileId()
                                 + " texture="
                                 + var2.skinTexture()
                                 + " generation="
                                 + var2.generation()
                                 + " x="
                                 + var3
                                 + " y="
                                 + var4
                                 + " size="
                                 + 8
                                 + " renderer=vanilla_player_face base=true hat=true"
                           );
                     }

                     return;
                  }

                  Object var13 = var7.next();
                  if ((Element)var13 instanceof ClickableWidget) {
                     Text var14 = ((ClickableWidget)((Element)var13)).getMessage();
                     String var37;
                     if (var14 == null) {
                        var37 = "";
                     } else {
                        Text var15 = ((ClickableWidget)((Element)var13)).getMessage();
                        var37 = var15.getString();
                     }

                     int var8 = ((ClickableWidget)((Element)var13)).getX();
                     int var9 = ((ClickableWidget)((Element)var13)).getY();
                     int var10 = ((ClickableWidget)((Element)var13)).getWidth();
                     int var11 = ((ClickableWidget)((Element)var13)).getHeight();
                     int var16 = var6.length();
                     if (var16 > 0) {
                        StringBuilder var17 = var6.append(" | ");
                     }

                     Class var38 = ((ClickableWidget)((Element)var13)).getClass();
                     String var39 = var38.getSimpleName();
                     StringBuilder var18 = var6.append(var39);
                     StringBuilder var19 = var18.append(" text='");
                     StringBuilder var20 = var19.append(var37);
                     StringBuilder var21 = var20.append("'");
                     StringBuilder var22 = var21.append(" bounds=");
                     StringBuilder var23 = var22.append(var8);
                     StringBuilder var24 = var23.append((char)44);
                     StringBuilder var25 = var24.append(var9);
                     StringBuilder var26 = var25.append((char)44);
                     StringBuilder var27 = var26.append(var10);
                     StringBuilder var28 = var27.append((char)44);
                     StringBuilder var29 = var28.append(var11);
                     String var30 = var37.trim();
                     Locale var40 = Locale.ROOT;
                     String var31 = var30.toLowerCase(var40);
                     boolean var32 = var31.startsWith("money:");
                     if (var32) {
                        var5 = var9;
                     }

                     boolean var33 = var37.isBlank();
                     if (var33 && var10 >= 100 && var11 >= 100) {
                        int var41 = var10 / 2;
                        int var34 = var8 + var41;
                        int var42 = 8 / 2;
                        int var35 = var34 - var42;
                        var3 = var35;
                        int var36 = var9 + 2;
                        var4 = var36;
                     }
                  }
               }
            } else {
               if (A != var2.generation()) {
                  A = var2.generation();
                  System.out
                     .println(
                        "FAKE_STATS_HEAD_SCREEN ready=false requested="
                           + var2.requestedName()
                           + " state="
                           + var2.status()
                           + " generation="
                           + var2.generation()
                     );
               }
            }
         }
      }
   }

   private static boolean B() {
      boolean var0;
      if (NovaSettings.ê()
         && NovaSettings.ø()
         && NovaSettings.isFakeMediaMasterEnabled()
         && NovaSettings.isFakeMediaUseCustomName()
         && NovaSettings.isFakeMediaGameProfileEnabled()) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static boolean A() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.currentScreen != null ? VisualStatsScreenDecorator.E(var0.currentScreen) : false;
   }
}
