package dev.nova.client.screen;

import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.module.media.FakeMediaSettings;
import dev.nova.client.screen.widget.ModuleToggleButton;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class FakeMediaConfigScreen extends Screen {
   private final Screen M;
   private final FakeMediaConfigScreen.LarpingModule L;
   private float A = 1.0F;
   private TextFieldWidget G;
   private TextFieldWidget K;
   private TextFieldWidget F;
   private TextFieldWidget C;
   private TextFieldWidget J;
   private String I;
   private String H;
   private int E = -1;
   private int B = -2;
   private boolean N;
   private boolean D;

   public FakeMediaConfigScreen(Screen var1) {
      this(var1, FakeMediaConfigScreen.LarpingModule.ALL);
   }

   public FakeMediaConfigScreen(Screen var1, FakeMediaConfigScreen.LarpingModule var2) {
      super(Text.literal("Larping Config"));
      this.M = var1;
      this.L = var2;
   }

   protected void init() {
      System.out.println("[FakeMediaUI][TEMP] legacy screen initialization");
      this.A = this.A();
      this.clearChildren();
      this.N = false;
      this.D = false;
      this.B();
   }

   public boolean keyPressed(KeyInput var1) {
      if (this.N) {
         int var2 = var1.key();
         int var4;
         if (var2 != 256 && var2 != 259 && var2 != 261) {
            var4 = var2;
         } else {
            var4 = -1;
         }

         CasinoRiggerClient var3 = CasinoRiggerClient.getInstance();
         if (var3 != null) {
            var3.O(var4);
         }

         this.init();
         return true;
      } else {
         if (!this.D) {
            return super.keyPressed(var1);
         }

         int var6 = var1.key();
         int var5;
         if (var6 != 256 && var6 != 259 && var6 != 261) {
            var5 = var6;
         } else {
            var5 = -1;
         }

         CasinoRiggerClient var7 = CasinoRiggerClient.getInstance();
         if (var7 != null) {
            var7.recoveredHelper(var5);
         }

         this.init();
         return true;
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      if (this.N) {
         int var3 = var1.button();
         int var5;
         if (var3 >= 0) {
            var5 = CasinoRiggerClient.e(var3);
         } else {
            var5 = -1;
         }

         CasinoRiggerClient var4 = CasinoRiggerClient.getInstance();
         if (var4 != null) {
            var4.O(var5);
         }

         this.init();
         return true;
      } else if (this.D) {
         int var7 = var1.button();
         int var6;
         if (var7 >= 0) {
            var6 = CasinoRiggerClient.e(var7);
         } else {
            var6 = -1;
         }

         CasinoRiggerClient var8 = CasinoRiggerClient.getInstance();
         if (var8 != null) {
            var8.recoveredHelper(var6);
         }

         this.init();
         return true;
      } else {
         return super.mouseClicked(var1, var2);
      }
   }

   public void close() {
      if (this.client != null) {
         this.client.setScreen(this.M);
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      super.render(var1, var2, var3, var4);
   }

   private void A(DrawContext var1, TextFieldWidget var2, String var3) {
      if (var2 != null) {
         int var4 = var2.getX();
         var1.drawTextWithShadow(this.textRenderer, Text.literal(var3), var4 + this.A(2), var2.getY() - this.A(10), 11579568);
      }
   }

   private void B() {
      CasinoRiggerClient var1 = CasinoRiggerClient.getInstance();
      if (var1 != null) {
         int var2 = Math.min(this.width - 12, this.A(440));
         int var3 = (this.width - var2) / 2;
         int var4 = this.A(18);
         int var5;
         if (this.L == FakeMediaConfigScreen.LarpingModule.ALL) {
            var5 = var2 - this.A(8);
         } else {
            var5 = var2;
         }

         ModuleToggleButton var7 = new ModuleToggleButton(var3, var4, var5, this.A(20), Text.literal("Back"), var1x -> this.close());
         Element var6 = this.addDrawableChild(var7);
         int var8 = var4 + this.A(30);
         if (this.L == FakeMediaConfigScreen.LarpingModule.ALL || this.L == FakeMediaConfigScreen.LarpingModule.FAKE_PAY) {
            var8 = this.A(var1, var3, var2, var8);
         }

         if (this.L == FakeMediaConfigScreen.LarpingModule.ALL || this.L == FakeMediaConfigScreen.LarpingModule.FAKE_MEDIA) {
            var8 = this.C(var1, var3, var2, var8);
         }

         if (this.L == FakeMediaConfigScreen.LarpingModule.ALL || this.L == FakeMediaConfigScreen.LarpingModule.FAKE_LOOTDROP) {
            var8 = this.E(var1, var3, var2, var8);
         }

         if (this.L == FakeMediaConfigScreen.LarpingModule.ALL || this.L == FakeMediaConfigScreen.LarpingModule.FAKE_SKELETON_SPAWNER) {
            var8 = this.F(var1, var3, var2, var8);
         }

         if (this.L == FakeMediaConfigScreen.LarpingModule.ALL || this.L == FakeMediaConfigScreen.LarpingModule.FAKE_SCOREBOARD) {
            int var9 = this.B(var1, var3, var2, var8);
         }
      }
   }

   private int A(CasinoRiggerClient var1, int var2, int var3, int var4) {
      ModuleToggleButton var5 = new ModuleToggleButton(var2, var4, var3, this.A(20), Text.literal("Fake Pay: " + A(var1.¤())), var1x -> {
         boolean var2x;
         if (!var1.¤()) {
            var2x = true;
         } else {
            var2x = false;
         }

         var1.I(var2x);
         var1x.setMessage(Text.literal("Fake Pay: " + A(var1.¤())));
      });
      Element var6 = this.addDrawableChild(var5);
      int var9 = var4 + this.A(24);
      ModuleToggleButton var8 = new ModuleToggleButton(var2, var9, var3, this.A(20), Text.literal(B(var1)), var1x -> {
         this.D = true;
         var1x.setMessage(Text.literal("Fake Pay Keybind: press key..."));
      });
      Element var7 = this.addDrawableChild(var8);
      return var9 + this.A(30);
   }

   private int C(CasinoRiggerClient var1, int var2, int var3, int var4) {
      System.out.println("[FakeMediaUI][TEMP] registering TV icon, plus controls, and Fake Media widgets");
      ModuleToggleButton var14 = new ModuleToggleButton(var2, var4, var3, this.A(20), Text.literal("Media: \ud83d\udcf9 " + A(var1.å())), var1x -> {
         boolean var2x;
         if (!var1.å()) {
            var2x = true;
         } else {
            var2x = false;
         }

         var1.K(var2x);
         FakeMediaSettings.P();
         var1x.setMessage(Text.literal("Media: " + A(var1.å())));
      });
      Element var6 = this.addDrawableChild(var14);
      int var23 = var4 + this.A(24);
      TextFieldWidget var21 = new TextFieldWidget(this.textRenderer, var2, var23, var3, this.A(20), Text.literal("Fake Media Custom Name"));
      this.F = (TextFieldWidget)this.addDrawableChild(var21);
      this.F.setMaxLength(32);
      this.F.setText(var1.l());
      TextFieldWidget var7 = this.F;
      Object var22 = Objects.requireNonNull(var1);
      var7.setChangedListener(var1::B);
      int var24 = var23 + this.A(24);
      ModuleToggleButton var15 = new ModuleToggleButton(var2, var24, var3, this.A(20), Text.literal("Change Skin"), var2x -> {
         if (this.F != null) {
            var1.B(this.F.getText());
         }

         FakeMediaSettings.J();
         this.init();
      });
      Element var8 = this.addDrawableChild(var15);
      int var25 = var24 + this.A(24);
      int var5 = (var3 - this.A(8)) / 2;
      ModuleToggleButton var16 = new ModuleToggleButton(var2, var25, var5, this.A(20), Text.literal("Use Custom Name: " + A(var1.ý())), var1x -> {
         boolean var2x;
         if (!var1.ý()) {
            var2x = true;
         } else {
            var2x = false;
         }

         var1.D(var2x);
         FakeMediaSettings.P();
         var1x.setMessage(Text.literal("Use Custom Name: " + A(var1.ý())));
      });
      Element var9 = this.addDrawableChild(var16);
      ModuleToggleButton var17 = new ModuleToggleButton(
         var2 + var5 + this.A(8), var25, var5, this.A(20), Text.literal("Media Badge: " + A(var1.Å())), var1x -> {
            boolean var2x;
            if (!var1.Å()) {
               var2x = true;
            } else {
               var2x = false;
            }

            var1.G(var2x);
            FakeMediaSettings.P();
            var1x.setMessage(Text.literal("Media Badge: " + A(var1.Å())));
         }
      );
      Element var10 = this.addDrawableChild(var17);
      int var26 = var25 + this.A(24);
      ModuleToggleButton var18 = new ModuleToggleButton(var2, var26, var5, this.A(20), Text.literal("Game Profile: " + A(var1.Ø())), var1x -> {
         boolean var2x;
         if (!var1.Ø()) {
            var2x = true;
         } else {
            var2x = false;
         }

         var1.A(var2x);
         FakeMediaSettings.P();
         var1x.setMessage(Text.literal("Game Profile: " + A(var1.Ø())));
      });
      Element var11 = this.addDrawableChild(var18);
      ModuleToggleButton var19 = new ModuleToggleButton(
         var2 + var5 + this.A(8), var26, var5, this.A(20), Text.literal("Player List: " + A(var1.u())), var1x -> {
            boolean var2x;
            if (!var1.u()) {
               var2x = true;
            } else {
               var2x = false;
            }

            var1.Q(var2x);
            FakeMediaSettings.P();
            var1x.setMessage(Text.literal("Player List: " + A(var1.u())));
         }
      );
      Element var12 = this.addDrawableChild(var19);
      int var27 = var26 + this.A(24);
      ModuleToggleButton var20 = new ModuleToggleButton(var2, var27, var3, this.A(20), Text.literal("Chat Replacement: " + A(var1.M())), var1x -> {
         boolean var2x;
         if (!var1.M()) {
            var2x = true;
         } else {
            var2x = false;
         }

         var1.E(var2x);
         FakeMediaSettings.P();
         var1x.setMessage(Text.literal("Chat Replacement: " + A(var1.M())));
      });
      Element var13 = this.addDrawableChild(var20);
      return var27 + this.A(30);
   }

   private int E(CasinoRiggerClient var1, int var2, int var3, int var4) {
      ModuleToggleButton var5 = new ModuleToggleButton(var2, var4, var3, this.A(20), Text.literal("Fake Lootdrop: " + A(var1.k())), var1x -> {
         boolean var2x;
         if (!var1.k()) {
            var2x = true;
         } else {
            var2x = false;
         }

         var1.H(var2x);
         var1x.setMessage(Text.literal("Fake Lootdrop: " + A(var1.k())));
      });
      Element var17 = this.addDrawableChild(var5);
      int var75 = var4 + this.A(24);
      int var6 = var3 - this.A(48);
      int var7 = this.A(20);
      int var8 = this.A(4);
      if (this.E != this.B) {
         this.B = this.E;
         if (this.E >= 0 && this.E < var1.H().size()) {
            int var32 = this.E;
            Object var18 = var1.H().get(var32);
            if ((CasinoRiggerClient.State2)var18 != null) {
               this.I = ((CasinoRiggerClient.State2)var18).sourceId;
               this.H = ((CasinoRiggerClient.State2)var18).targetId;
            }
         }
      }

      TextFieldWidget var46 = new TextFieldWidget(this.textRenderer, var2, var75, var6, this.A(20), Text.literal("Lootdrop Block 1"));
      this.G = (TextFieldWidget)this.addDrawableChild(var46);
      this.G.setMaxLength(64);
      TextFieldWidget var19 = this.G;
      String var45;
      if (this.I == null) {
         var45 = "";
      } else {
         var45 = this.I;
      }

      var19.setText(var45);
      this.G.setChangedListener(var1x -> this.I = var1x);
      ModuleToggleButton var33 = new ModuleToggleButton(var2 + var6 + var8, var75, var7, this.A(20), Text.literal("..."), var1x -> this.A(var1xx -> {
         if (this.G != null) {
            this.G.setText(var1xx.toString());
         }

         this.I = var1xx.toString();
      }));
      Element var20 = this.addDrawableChild(var33);
      int var76 = var75 + this.A(24);
      TextFieldWidget var47 = new TextFieldWidget(this.textRenderer, var2, var76, var6, this.A(20), Text.literal("Lootdrop Block 2"));
      this.K = (TextFieldWidget)this.addDrawableChild(var47);
      this.K.setMaxLength(64);
      TextFieldWidget var21 = this.K;
      String var34;
      if (this.H == null) {
         var34 = "";
      } else {
         var34 = this.H;
      }

      var21.setText(var34);
      this.K.setChangedListener(var1x -> this.H = var1x);
      ModuleToggleButton var35 = new ModuleToggleButton(var2 + var6 + var8, var76, var7, this.A(20), Text.literal("..."), var1x -> this.A(var1xx -> {
         if (this.K != null) {
            this.K.setText(var1xx.toString());
         }

         this.H = var1xx.toString();
      }));
      Element var22 = this.addDrawableChild(var35);
      int var77 = var76 + this.A(24);
      String var31;
      if (this.E >= 0) {
         var31 = "Update Loot Entry";
      } else {
         var31 = "Add Loot Entry";
      }

      ModuleToggleButton var36 = new ModuleToggleButton(var2, var77, var3, this.A(20), Text.literal(var31), var2x -> {
         String var5x;
         if (this.G != null) {
            var5x = this.G.getText();
         } else {
            var5x = "";
         }

         String var3x = this.C(var5x);
         String var6x;
         if (this.K != null) {
            var6x = this.K.getText();
         } else {
            var6x = "";
         }

         String var4x = this.C(var6x);
         if (!var3x.isBlank() && !var4x.isBlank()) {
            if (this.E >= 0) {
               var1.A(this.E, var3x, var4x);
            } else {
               var1.B(var3x, var4x);
            }

            this.E = -1;
            this.B = -2;
            this.I = "";
            this.H = "";
            if (this.G != null) {
               this.G.setText("");
            }

            if (this.K != null) {
               this.K.setText("");
            }

            this.init();
         }
      });
      Element var23 = this.addDrawableChild(var36);
      int var78 = var77 + this.A(28);
      List var9 = var1.H();
      int var10 = this.A(20);
      int var11 = this.A(4);
      int var12 = this.A(34);
      int var13 = Math.max(this.A(80), var3 - (var12 * 3 + this.A(12)));
      int var14 = 0;

      while (true) {
         int var37 = var9.size();
         if (var14 >= var37) {
            return var78;
         }

         final int entryIndex = var14;
         Object var24 = var9.get(var14);
         if ((CasinoRiggerClient.State2)var24 != null) {
            int var48 = var10 + var11;
            int var38 = var14 * var48;
            int var15 = var78 + var38;
            String var25 = ((CasinoRiggerClient.State2)var24).sourceId;
            String var26 = A(var25, 24);
            String var39 = ((CasinoRiggerClient.State2)var24).targetId;
            String var40 = A(var39, 24);
            String var16 = var26 + " -> " + var40;
            MutableText var65 = Text.literal(var16);
            ModuleToggleButton.State var71 = var0 -> {};
            ModuleToggleButton var41 = new ModuleToggleButton(var2, var15, var13, var10, var65, var71);
            Element var27 = this.addDrawableChild(var41);
            ModuleToggleButton var42;
            int var49 = var2 + var13;
            int var59 = this.A(4);
            int var50 = var49 + var59;
            boolean var66 = ((CasinoRiggerClient.State2)var24).enabled;
            String var70;
            if (var66) {
               var70 = "ON";
            } else {
               var70 = "OFF";
            }

            MutableText var67 = Text.literal(var70);
            ModuleToggleButton.State var72 = var4x -> {
               boolean var5x;
               if (!((CasinoRiggerClient.State2)var24).enabled) {
                  var5x = true;
               } else {
                  var5x = false;
               }

               var1.A(entryIndex, var5x);
               this.init();
            };
            var42 = new ModuleToggleButton(var50, var15, var12, var10, var67, var72);
            Element var28 = this.addDrawableChild(var42);
            int var51 = var2 + var13;
            int var60 = this.A(4);
            int var52 = var51 + var60;
            int var53 = var52 + var12;
            int var61 = this.A(2);
            int var54 = var53 + var61;
            MutableText var68 = Text.literal("EDIT");
            ModuleToggleButton.State var73 = var2x -> {
               this.E = entryIndex;
               this.init();
            };
            ModuleToggleButton var43 = new ModuleToggleButton(var54, var15, var12, var10, var68, var73);
            Element var29 = this.addDrawableChild(var43);
            int var55 = var2 + var13;
            int var62 = this.A(4);
            int var56 = var55 + var62;
            int var63 = var12 * 2;
            int var57 = var56 + var63;
            int var64 = this.A(4);
            int var58 = var57 + var64;
            MutableText var69 = Text.literal("DEL");
            ModuleToggleButton.State var74 = var3x -> {
               var1.d(entryIndex);
               if (this.E == entryIndex) {
                  this.E = -1;
               }

               this.init();
            };
            ModuleToggleButton var44 = new ModuleToggleButton(var58, var15, var12, var10, var69, var74);
            Element var30 = this.addDrawableChild(var44);
         }

         var14++;
      }
   }

   private int F(CasinoRiggerClient var1, int var2, int var3, int var4) {
      ModuleToggleButton var5 = new ModuleToggleButton(var2, var4, var3, this.A(20), Text.literal("Fake Skelly: " + A(var1.ï())), var1x -> {
         boolean var2x;
         if (!var1.ï()) {
            var2x = true;
         } else {
            var2x = false;
         }

         var1.U(var2x);
         var1x.setMessage(Text.literal("Fake Skelly: " + A(var1.ï())));
      });
      Element var7 = this.addDrawableChild(var5);
      int var14 = var4 + this.A(24);
      this.D(var1, var2, var14, var3);
      int var15 = var14 + this.A(24);
      int var6 = (var3 - this.A(8)) / 2;
      TextFieldWidget var11 = new TextFieldWidget(this.textRenderer, var2, var15, var6, this.A(20), Text.literal("Spawner Name"));
      this.C = (TextFieldWidget)this.addDrawableChild(var11);
      this.C.setMaxLength(64);
      this.C.setText(var1.p());
      TextFieldWidget var8 = this.C;
      Object var12 = Objects.requireNonNull(var1);
      var8.setChangedListener(var1::V);
      TextFieldWidget var13 = new TextFieldWidget(this.textRenderer, var2 + var6 + this.A(8), var15, var6, this.A(20), Text.literal("Spawner Count"));
      this.J = (TextFieldWidget)this.addDrawableChild(var13);
      this.J.setMaxLength(5);
      this.J.setText(Integer.toString(var1.ó()));
      this.J.setChangedListener(var1x -> {
         try {
            var1.I(Integer.parseInt(var1x.trim()));
         } catch (NumberFormatException var3x) {
         }
      });
      int var16 = var15 + this.A(24);
      ModuleToggleButton var10 = new ModuleToggleButton(var2, var16, var3, this.A(20), Text.literal("Enchant Glint: " + A(var1.P())), var1x -> {
         boolean var2x;
         if (!var1.P()) {
            var2x = true;
         } else {
            var2x = false;
         }

         var1.V(var2x);
         var1x.setMessage(Text.literal("Enchant Glint: " + A(var1.P())));
      });
      Element var9 = this.addDrawableChild(var10);
      return var16 + this.A(30);
   }

   private int B(CasinoRiggerClient var1, int var2, int var3, int var4) {
      ModuleToggleButton var5 = new ModuleToggleButton(var2, var4, var3, this.A(20), Text.literal("Fake Scoreboard: " + A(var1.£())), var1x -> {
         boolean var2x;
         if (!var1.£()) {
            var2x = true;
         } else {
            var2x = false;
         }

         var1.P(var2x);
         var1x.setMessage(Text.literal("Fake Scoreboard: " + A(var1.£())));
      });
      Element var6 = this.addDrawableChild(var5);
      return var4 + this.A(30);
   }

   private void D(CasinoRiggerClient var1, int var2, int var3, int var4) {
      ModuleToggleButton var5 = new ModuleToggleButton(var2, var3, var4, this.A(20), Text.literal(A(var1)), var1x -> {
         this.N = true;
         var1x.setMessage(Text.literal("Fake Skelly Keybind: press key..."));
      });
      Element var6 = this.addDrawableChild(var5);
   }

   private void A(Consumer<Identifier> var1) {
      if (this.client != null) {
         MinecraftClient var3 = this.client;
         ItemPickerScreen var2 = new ItemPickerScreen(this, var1);
         var3.setScreen(var2);
      }
   }

   private static String A(String var0, int var1) {
      return var0 != null && var0.length() > var1 ? var0.substring(0, Math.max(0, var1 - 1)) + "~" : var0;
   }

   private static String A(boolean var0) {
      String var1;
      if (var0) {
         var1 = "ON";
      } else {
         var1 = "OFF";
      }

      return var1;
   }

   private static String A(CasinoRiggerClient var0) {
      return "Fake Skelly Keybind: " + var0.C(var0.x());
   }

   private static String B(CasinoRiggerClient var0) {
      return "Fake Pay Keybind: " + var0.C(var0.G());
   }

   private String C(String var1) {
      if (var1 == null) {
         return "";
      }

      String var2 = var1.trim();
      if (var2.isEmpty()) {
         return "";
      }

      if (!var2.contains(":")) {
         var2 = "minecraft:" + var2;
      }

      try {
         return Identifier.of(var2).toString();
      } catch (Exception var5) {
         return var2;
      }
   }

   private int A(int var1) {
      return Math.max(1, Math.round(var1 * this.A));
   }

   private float A() {
      return Math.max(0.45F, Math.min(1.0F, Math.min(Math.max(0.1F, (this.width - 12.0F) / 460.0F), Math.max(0.1F, (this.height - 12.0F) / 520.0F))));
   }

   public enum LarpingModule {
   ALL(),
   FAKE_PAY(),
   FAKE_MEDIA(),
   FAKE_LOOTDROP(),
   FAKE_SKELETON_SPAWNER(),
   FAKE_SCOREBOARD();

      private static FakeMediaConfigScreen.LarpingModule[] A() {
         return new FakeMediaConfigScreen.LarpingModule[]{ALL, FAKE_PAY, FAKE_MEDIA, FAKE_LOOTDROP, FAKE_SKELETON_SPAWNER, FAKE_SCOREBOARD};
      }

   }
}
