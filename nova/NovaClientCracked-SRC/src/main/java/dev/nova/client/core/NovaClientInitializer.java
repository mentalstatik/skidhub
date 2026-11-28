package dev.nova.client.core;

import dev.nova.client.auth.AuthenticationState;
import dev.nova.client.autobuild.preview.LitematicaRenderBridge;
import dev.nova.client.autobuild.render.BuildProgressHud;
import dev.nova.client.config.NovaSettings;
import dev.nova.client.module.auction.AuctionHistoryTracker;
import dev.nova.client.module.auction.AuctionPriceText;
import dev.nova.client.module.balance.BalanceUpdater;
import dev.nova.client.module.orders.OrdersUsernameOverride;
import dev.nova.client.module.pay.FakePaymentController;
import dev.nova.client.module.rigging.DispenserMacroController;
import dev.nova.client.module.stats.FakeScoreboard;
import dev.nova.client.module.stats.MoneyLeaderboard;
import dev.nova.client.module.worth.ItemWorthService;
import dev.nova.client.render.NovaHud;
import dev.nova.client.screen.NovaClickGui;
import dev.nova.client.screen.render.GuiAnimationMath;
import dev.nova.client.screen.render.GuiColorMath;
import dev.nova.client.session.DisabledPaymentConcealment;
import dev.nova.client.util.ReflectionMethods;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class NovaClientInitializer implements ClientModInitializer {
   private static final Category B = Category.create(Identifier.of("nova-tabs", "controls"));
   private static final KeyBinding F;
   private static final KeyBinding E;
   private static final KeyBinding D;
   private static final KeyBinding A;
   private static final KeyBinding C;
   private static final Pattern G = Pattern.compile("^~?\\s*\\$?\\s*[0-9][0-9,]*(?:\\.[0-9]+)?\\s*[KMBTQ]?\\s*$");
   private static long H = 0L;
   private static boolean I = false;

   static {
      KeyBinding var0 = new KeyBinding("key.nova-tabs.open_gui", Type.KEYSYM, 80, B);
      F = var0;
      KeyBinding var1 = new KeyBinding("key.nova-tabs.toggle_fake_pay", Type.KEYSYM, 79, B);
      E = var1;
      KeyBinding var2 = new KeyBinding("key.nova-tabs.toggle_fake_skellies", Type.KEYSYM, 91, B);
      D = var2;
      KeyBinding var3 = new KeyBinding("key.nova-tabs.run_rig_macro", Type.KEYSYM, 82, B);
      A = var3;
      KeyBinding var4 = new KeyBinding("key.nova-tabs.run_small_rig_macro", Type.KEYSYM, 85, B);
      C = var4;
   }

   @Override
   public void onInitializeClient() {
      AuthenticationState.refreshStatus();
      NovaSettings.ā();
      ItemWorthService.B();
      OrdersUsernameOverride.F();
      BuildProgressHud.A();
      HudElementRegistry.addLast(Identifier.of("nova-tabs", "fake_lootdrop_overlay"), (var0, var1) -> NovaHud.A(var0));
      ItemTooltipCallback.EVENT.register((var0, var1, var2, var3) -> {
         try {
            A(var0, var3);
         } catch (Throwable var5) {
            System.out.println("[NovaTabs][err] tooltip callback: " + var5);
         }
      });
      ClientSendMessageEvents.ALLOW_COMMAND.register(var0 -> {
         boolean var1;
         if (AuthenticationState.isAuthenticated()) {
            var1 = BalanceUpdater.B(var0);
         } else {
            var1 = true;
         }

         return var1;
      });
      ClientSendMessageEvents.ALLOW_COMMAND.register(var0 -> {
         boolean var1;
         if (AuthenticationState.isAuthenticated()) {
            var1 = FakePaymentController.F(var0);
         } else {
            var1 = true;
         }

         return var1;
      });
      ClientSendMessageEvents.MODIFY_COMMAND.register(OrdersUsernameOverride::B);
      ClientReceiveMessageEvents.MODIFY_GAME.register((var0, var1) -> {
         if (AuthenticationState.isAuthenticated()) {
            var0 = NovaSettings.A(var0, var1);
         }

         return var0;
      });
      ClientReceiveMessageEvents.MODIFY_GAME.register((var0, var1) -> {
         if (AuthenticationState.isAuthenticated()) {
            var0 = AuctionHistoryTracker.A(AuctionHistoryTracker.A(var0, var1));
         }

         return var0;
      });
      ClientReceiveMessageEvents.MODIFY_GAME.register((var0, var1) -> {
         if (AuthenticationState.isAuthenticated()) {
            var0 = DisabledPaymentConcealment.A(var0, var1);
         }

         return var0;
      });
      ClientReceiveMessageEvents.MODIFY_GAME.register((var0, var1) -> {
         if (AuthenticationState.isAuthenticated()) {
            var0 = BalanceUpdater.B(var0, var1);
         }

         return var0;
      });
      ClientReceiveMessageEvents.MODIFY_GAME.register((var0, var1) -> {
         if (AuthenticationState.isAuthenticated()) {
            var0 = GuiAnimationMath.A(var0, var1);
         }

         return var0;
      });
      ClientTickEvents.END_CLIENT_TICK.register(var1 -> {
         GuiColorMath.A(var1);
         AuthenticationState.checkSession(var1);
         if (AuthenticationState.isAuthenticated()) {
            BalanceUpdater.A();
            FakePaymentController.A();
            FakeScoreboard.D();
            NovaSettings.ē();
            MoneyLeaderboard.F();
            LitematicaRenderBridge.A();
            ReflectionMethods.A(var1);
            this.D(var1);
         }
      });
   }

   private void D(MinecraftClient var1) {
      while (true) {
         KeyBinding var2 = F;
         boolean var4 = var2.wasPressed();
         if (!var4) {
            while (true) {
               KeyBinding var5 = E;
               boolean var6 = var5.wasPressed();
               if (!var6) {
                  while (true) {
                     KeyBinding var7 = D;
                     boolean var8 = var7.wasPressed();
                     if (!var8) {
                        while (true) {
                           KeyBinding var11 = A;
                           boolean var12 = var11.wasPressed();
                           if (!var12) {
                              while (true) {
                                 KeyBinding var13 = C;
                                 boolean var14 = var13.wasPressed();
                                 if (!var14) {
                                    return;
                                 }

                                 boolean var15 = AuthenticationState.isAuthenticated();
                                 if (var15) {
                                    B(var1);
                                 }
                              }
                           }

                           boolean var16 = AuthenticationState.isAuthenticated();
                           if (var16) {
                              A(var1);
                           }
                        }
                     }

                     boolean var9 = AuthenticationState.isAuthenticated();
                     if (var9) {
                        String var10 = NovaSettings.þ();
                     }
                  }
               }

               boolean var17 = AuthenticationState.isAuthenticated();
               if (var17) {
                  String var18 = NovaSettings.ċ();
               }
            }
         }

         boolean var19 = AuthenticationState.isAuthenticated();
         if (var19) {
            NovaClickGui var3 = new NovaClickGui();
            var1.setScreen(var3);
         }
      }
   }

   public static boolean A(KeyInput var0) {
      if (!AuthenticationState.isAuthenticated()) {
         return false;
      } else if (A.matchesKey(var0)) {
         A(MinecraftClient.getInstance());
         return true;
      } else if (C.matchesKey(var0)) {
         B(MinecraftClient.getInstance());
         return true;
      } else if (D.matchesKey(var0)) {
         String var1 = NovaSettings.þ();
         return true;
      } else {
         return false;
      }
   }

   private static void A(MinecraftClient var0) {
      String var1 = DispenserMacroController.C();
   }

   private static void B(MinecraftClient var0) {
      String var1 = DispenserMacroController.D();
   }

   private static void A(ItemStack var0, List<Text> var1) {
      if (var0 != null && !var0.isEmpty()) {
         if (!AuctionPriceText.A()) {
            if (!I) {
               I = true;
               System.out.println("[LarpTabs][diag] first tooltip callback fired for " + var0.getItem());
            }

            if (!A(var0)) {
               if (NovaSettings.I(var0)) {
                  B(var1);
               }
            } else {
               Object var10 = var0.get(DataComponentTypes.CONTAINER);
               int var2 = 0;
               StringBuilder var3 = new StringBuilder();
               BigDecimal var4 = BigDecimal.ZERO;
               boolean var5 = false;
               if ((ContainerComponent)var10 != null) {
                  Iterator var6 = ((ContainerComponent)var10).iterateNonEmpty().iterator();

                  while (true) {
                     boolean var11 = var6.hasNext();
                     if (!var11) {
                        break;
                     }

                     Object var12 = var6.next();
                     var2++;
                     Item var13 = ((ItemStack)var12).getItem();
                     String var7 = var13.toString();
                     int var8 = ((ItemStack)var12).getCount();
                     BigDecimal var9 = NovaSettings.E((ItemStack)var12);
                     if (var9 == null) {
                        BigDecimal var14 = NovaSettings.B((ItemStack)var12);
                        var9 = var14;
                     }

                     if (var9 != null) {
                        BigDecimal var15 = var4.add(var9);
                        var4 = var15;
                        var5 = true;
                     }

                     int var16 = var3.length();
                     if (var16 < 200) {
                        StringBuilder var17 = var3.append(var7);
                        StringBuilder var18 = var17.append("x");
                        StringBuilder var19 = var18.append(var8);
                        StringBuilder var20 = var19.append("/w=");
                        StringBuilder var21 = var20.append(var9);
                        StringBuilder var22 = var21.append(" ");
                     }
                  }
               }

               StringBuilder var32 = new StringBuilder();
               Iterator var35 = var1.iterator();

               while (true) {
                  boolean var23 = var35.hasNext();
                  if (!var23) {
                     long var33 = System.currentTimeMillis();
                     if (var33 - H > 500L) {
                        H = var33;
                        String var31;
                        if ((ContainerComponent)var10 == null) {
                           var31 = "null";
                        } else {
                           var31 = "ok";
                        }

                        System.out
                           .println(
                              "[LarpTabs][diag] shulker tooltip: container="
                                 + var31
                                 + " items="
                                 + var2
                                 + " any="
                                 + var5
                                 + " total="
                                 + var4
                                 + " enabled="
                                 + NovaSettings.U()
                                 + " authed="
                                 + AuthenticationState.isAuthenticated()
                                 + " itemsDump="
                                 + var3.toString().trim()
                                 + " lines="
                                 + var32.toString().trim()
                           );
                     }

                     if (var5 && var4.signum() > 0) {
                        A(var1);
                        boolean var29 = var1.add(B(NovaSettings.A(var4)));
                     }

                     return;
                  }

                  Object var24 = var35.next();
                  int var25 = var32.length();
                  if (var25 < 300) {
                     StringBuilder var26 = var32.append("[");
                     String var30 = ((Text)var24).getString();
                     StringBuilder var27 = var26.append(var30);
                     StringBuilder var28 = var27.append("] ");
                  }
               }
            }
         }
      }
   }

   private static boolean A(ItemStack var0) {
      Item var1 = var0.getItem();
      return !(var1 instanceof BlockItem) ? false : ((BlockItem)var1).getBlock() instanceof ShulkerBoxBlock;
   }

   private static String B(ItemStack var0) {
      Object var5 = var0.get(DataComponentTypes.CONTAINER);
      if ((ContainerComponent)var5 == null) {
         return null;
      }

      BigDecimal var1 = BigDecimal.ZERO;
      boolean var2 = false;
      Iterator var3 = ((ContainerComponent)var5).iterateNonEmpty().iterator();

      while (true) {
         boolean var6 = var3.hasNext();
         if (!var6) {
            if (var2 && var1.signum() > 0) {
               return NovaSettings.A(var1);
            }

            return null;
         }

         Object var7 = var3.next();
         BigDecimal var4 = NovaSettings.E((ItemStack)var7);
         if (var4 == null) {
            BigDecimal var8 = NovaSettings.B((ItemStack)var7);
            var4 = var8;
         }

         if (var4 != null) {
            BigDecimal var9 = var1.add(var4);
            var1 = var9;
            var2 = true;
         }
      }
   }

   private static void A(List<Text> var0) {
      Iterator var2 = var0.iterator();

      while (true) {
         boolean var5 = var2.hasNext();
         if (!var5) {
            return;
         }

         Object var6 = var2.next();
         String var7 = ((Text)var6).getString();
         String var3 = var7.trim();
         Locale var1 = Locale.ROOT;
         String var4 = var3.toLowerCase(var1);
         boolean var8 = var4.contains("worth:");
         if (var8) {
            var2.remove();
         } else {
            boolean var9 = var4.startsWith("contains ");
            if (var9) {
               boolean var10 = var4.contains("stack");
               if (var10) {
                  var2.remove();
                  continue;
               }
            }

            boolean var11 = var4.startsWith("left shift");
            if (var11) {
               var2.remove();
            } else {
               boolean var12 = var3.startsWith("~");
               if (var12) {
                  Pattern var13 = G;
                  Matcher var14 = var13.matcher(var3);
                  boolean var15 = var14.matches();
                  if (var15) {
                     var2.remove();
                  }
               }
            }
         }
      }
   }

   private static Text B(String var0) {
      String var2;
      if (var0 == null) {
         var2 = "0";
      } else {
         var2 = var0.trim();
      }

      String var1 = var2;
      if (var2.startsWith("$")) {
         var1 = var2.substring(1).trim();
      }

      return Text.empty()
         .append(Text.literal("~").styled(var0x -> var0x.withColor(5592405).withItalic(Boolean.FALSE)))
         .append(Text.literal("$").styled(var0x -> var0x.withColor(65280).withItalic(Boolean.FALSE)))
         .append(Text.literal(" " + var1).styled(var0x -> var0x.withColor(Formatting.WHITE).withItalic(Boolean.FALSE)));
   }

   private static void B(List<Text> var0) {
      int var1 = -1;

      for (int var2 = var0.size() - 1; var2 >= 0; var2 += -1) {
         Object var4 = var0.get(var2);
         String var5 = ((Text)var4).getString();
         String var3 = var5.trim();
         boolean var6 = var3.startsWith("~");
         if (var6) {
            Pattern var7 = G;
            Matcher var8 = var7.matcher(var3);
            boolean var9 = var8.matches();
            if (var9) {
               var1 = var2;
               break;
            }
         }
      }

      if (var1 > 0) {
         Object var10 = var0.remove(var1);

         while (true) {
            boolean var11 = var0.isEmpty();
            if (var11) {
               break;
            }

            int var18 = var0.size();
            int var19 = var18 - 1;
            Object var12 = var0.get(var19);
            String var13 = ((Text)var12).getString();
            String var14 = var13.trim();
            boolean var15 = var14.isEmpty();
            if (!var15) {
               break;
            }

            int var20 = var0.size();
            int var21 = var20 - 1;
            Object var17 = var0.remove(var21);
         }

         boolean var16 = var0.add((Text)var10);
      }
   }
}
