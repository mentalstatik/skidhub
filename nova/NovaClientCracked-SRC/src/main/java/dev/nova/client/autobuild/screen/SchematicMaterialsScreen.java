package dev.nova.client.autobuild.screen;

import dev.nova.client.autobuild.BlockSelection;
import dev.nova.client.autobuild.preview.LitematicaPreview;
import dev.nova.client.autobuild.schematic.MaterialPalette;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.function.Function;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ButtonWidget.PressAction;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public final class SchematicMaterialsScreen extends Screen {
   private final Screen I;
   private final MaterialPalette J;
   private TextFieldWidget L;
   private ButtonWidget D;
   private ButtonWidget A;
   private boolean K;
   private boolean C = true;
   private int E;
   private int G;
   private int F;
   private int H;
   private int B;

   public SchematicMaterialsScreen(Screen var1, MaterialPalette var2) {
      super(Text.literal("Schematic Materials"));
      this.I = var1;
      this.J = var2;
   }

   protected void init() {
      this.A();
      int var1 = this.F + 42;
      TextFieldWidget var6 = new TextFieldWidget(this.textRenderer, this.G + 10, var1, Math.max(104, this.H - 190), 16, Text.literal("Search materials"));
      this.L = (TextFieldWidget)this.addDrawableChild(var6);
      this.L.setMaxLength(80);
      this.D = this.A(this.G + this.H - 172, var1, 78, 16, "All", var1x -> {
         boolean var2x;
         if (this.K) {
            var2x = false;
         } else {
            var2x = true;
         }

         this.K = var2x;
         this.E = 0;
      });
      this.A = this.A(this.G + this.H - 88, var1, 78, 16, "Need", var1x -> {
         boolean var2x;
         if (this.C) {
            var2x = false;
         } else {
            var2x = true;
         }

         this.C = var2x;
         this.E = 0;
      });
      ButtonWidget var2 = this.A(this.G + this.H - 30, this.F + 7, 20, 16, "x", var1x -> this.C());
      ButtonWidget var3 = this.A(this.G + 10, this.F + this.B - 23, 92, 16, "List in Chat", var1x -> this.B());
      ButtonWidget var4 = this.A(this.G + this.H - 102, this.F + this.B - 23, 44, 16, "Prev", var1x -> {
         if (this.E > 0) {
            this.E--;
         }
      });
      ButtonWidget var5 = this.A(this.G + this.H - 54, this.F + this.B - 23, 44, 16, "Next", var1x -> this.E++);
   }

   private ButtonWidget A(int var1, int var2, int var3, int var4, String var5, PressAction var6) {
      return (ButtonWidget)this.addDrawableChild(ButtonWidget.builder(Text.literal(var5), var6).dimensions(var1, var2, var3, var4).build());
   }

   private void A() {
      this.H = Math.min(430, this.width - 16);
      this.B = Math.min(258, this.height - 16);
      this.G = (this.width - this.H) / 2;
      this.F = (this.height - this.B) / 2;
   }

   public void tick() {
      super.tick();
      if (this.D != null) {
         String var2;
         if (this.K) {
            var2 = "Missing";
         } else {
            var2 = "All";
         }

         this.D.setMessage(Text.literal(var2));
      }

      if (this.A != null) {
         String var1;
         if (this.C) {
            var1 = "Need";
         } else {
            var1 = "A-Z";
         }

         this.A.setMessage(Text.literal(var1));
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.A();
      SchematicMaterialsScreen.Snapshot var5 = this.D();
      List var6 = this.A(var5.component1);
      int var7 = this.F + 68;
      int var8 = this.F + this.B - 28;
      int var9 = Math.max(1, (var8 - var7 - 12) / 18);
      int var10 = Math.max(1, (var6.size() + var9 - 1) / var9);
      this.E = Math.max(0, Math.min(this.E, var10 - 1));
      var1.fill(0, 0, this.width, this.height, -1476065520);
      var1.fill(this.G, this.F, this.G + this.H, this.F + this.B, -234222057);
      var1.fill(this.G, this.F, this.G + this.H, this.F + 1, -9023288);
      var1.fill(this.G, this.F + this.B - 1, this.G + this.H, this.F + this.B, -14209475);
      var1.fill(this.G, this.F, this.G + 1, this.F + this.B, -14209475);
      var1.fill(this.G + this.H - 1, this.F, this.G + this.H, this.F + this.B, -14209475);
      var1.drawText(this.textRenderer, "Materials", this.G + 10, this.F + 10, -986633, true);
      int var47 = this.G + 82;
      int var52 = this.F + 10;
      var1.drawText(this.textRenderer, this.A(this.J.B, 180), var47, var52, -8024928, false);
      int var11 = Math.max(0, var5.component2 - var5.component3);
      int var33;
      if (var5.component2 == 0) {
         var33 = 100;
      } else {
         var33 = (int)Math.round(var5.component3 * 100.0 / var5.component2);
      }

      String var12 = var33 + "%  |  " + var11 + " left  |  " + var5.component4 + " missing";
      int var53 = this.F + 10;
      var1.drawText(this.textRenderer, var12, this.G + this.H - 40 - this.textRenderer.getWidth(var12), var53, -6380107, false);
      int var13 = this.G + 10;
      int var14 = this.F + 29;
      int var15 = this.H - 20;
      var1.fill(var13, var14, var13 + var15, var14 + 1, -14407113);
      double var26 = var15 * Math.min(1.0, var33 / 100.0);
      if ((int)var26 > 0) {
         var1.fill(var13, var14, var13 + (int)var26, var14 + 1, -11937398);
      }

      int var16 = this.G + 32;
      int var17 = this.G + this.H - 164;
      int var18 = this.G + this.H - 108;
      int var19 = this.G + this.H - 52;
      this.A(var1, "MATERIAL", var16, var7);
      this.A(var1, "NEED", var17, var7);
      this.A(var1, "OWNED", var18, var7);
      this.A(var1, "MISSING", var19, var7);
      int var20 = this.E * var9;
      int var21 = Math.min(var6.size(), var20 + var9);

      for (int var64 = var20; var64 < var21; var64++) {
         Object var28 = var6.get(var64);
         int var29 = var7 + 12;
         int var35 = var64 - var20;
         int var36 = var35 * 18;
         int var65 = var29 + var36;
         int var30 = var64 - var20;
         int var31 = var30 & 1;
         int var32;
         if (var31 == 0) {
            var32 = -15723231;
         } else {
            var32 = -15986405;
         }

         int var37 = this.G;
         int var38 = var37 + 8;
         int var48 = this.G;
         int var54 = this.H;
         int var49 = var48 + var54;
         int var50 = var49 - 8;
         int var55 = var65 + 17;
         var1.fill(var38, var65, var50, var55, var32);
         Item var40 = ((SchematicMaterialsScreen.State)var28).C;
         ItemStack var66 = new ItemStack(var40);
         int var41 = this.G;
         int var42 = var41 + 10;
         var1.drawItem(var66, var42, var65);
         TextRenderer var39 = this.textRenderer;
         String var51 = ((SchematicMaterialsScreen.State)var28).A();
         int var56 = var17 - var16;
         int var57 = var56 - 6;
         String var43 = this.A(var51, var57);
         int var58 = var65 + 4;
         var1.drawText(var39, var43, var16, var58, -1644305, false);
         int var44 = ((SchematicMaterialsScreen.State)var28).B();
         int var59 = var65 + 4;
         this.A(var1, var44, var17, var59, -1644305);
         int var45 = ((SchematicMaterialsScreen.State)var28).D();
         int var60 = var65 + 4;
         this.A(var1, var45, var18, var60, -6445900);
         int var46 = ((SchematicMaterialsScreen.State)var28).C();
         int var61 = var65 + 4;
         int var62 = ((SchematicMaterialsScreen.State)var28).C();
         int var63;
         if (var62 > 0) {
            var63 = -34174;
         } else {
            var63 = -10298982;
         }

         this.A(var1, var46, var19, var61, var63);
      }

      String var34;
      if (var6.isEmpty()) {
         var34 = "No matches";
      } else {
         var34 = this.E + 1 + "/" + var10;
      }

      var1.drawText(this.textRenderer, var34, this.G + (this.H - this.textRenderer.getWidth(var34)) / 2, var8 + 7, -9143154, false);
      if (var10 > 1) {
         int var22 = var7 + 17;
         int var23 = Math.max(20, var8 - var22 - 4);
         int var24 = Math.max(18, var23 / var10);
         int var25 = var22 + (var23 - var24) * this.E / (var10 - 1);
         var1.fill(this.G + this.H - 5, var22, this.G + this.H - 3, var22 + var23, -14078147);
         var1.fill(this.G + this.H - 6, var25, this.G + this.H - 2, var25 + var24, -9143154);
      }

      super.render(var1, var2, var3, var4);
   }

   private void A(DrawContext var1, String var2, int var3, int var4) {
      var1.drawText(this.textRenderer, var2, var3, var4, -10190454, false);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5) {
      String var6 = Integer.toString(var2);
      var1.drawText(this.textRenderer, var6, var3 + 31 - this.textRenderer.getWidth(var6), var4, var5, false);
   }

   private String A(String var1, int var2) {
      if (var1 == null) {
         return "";
      } else {
         return this.textRenderer.getWidth(var1) <= var2
            ? var1
            : this.textRenderer.trimToWidth(var1, Math.max(0, var2 - this.textRenderer.getWidth("..."))) + "...";
      }
   }

   private List<SchematicMaterialsScreen.State> A(List<SchematicMaterialsScreen.State> var1) {
      String var4;
      if (this.L == null) {
         var4 = "";
      } else {
         Locale var15 = Locale.ROOT;
         var4 = this.L.getText().trim().toLowerCase(var15);
      }

      ArrayList var2 = new ArrayList();
      Iterator var3 = var1.iterator();

      while (true) {
         boolean var5 = var3.hasNext();
         if (!var5) {
            if (this.C) {
               var2.sort(Comparator.comparingInt(SchematicMaterialsScreen.State::B).reversed().thenComparing(SchematicMaterialsScreen.State::A));
            } else {
               var2.sort(Comparator.comparing(SchematicMaterialsScreen.State::A));
            }

            return var2;
         }

         Object var6 = var3.next();
         boolean var7 = this.K;
         if (var7) {
            int var8 = ((SchematicMaterialsScreen.State)var6).C();
            if (var8 == 0) {
               continue;
            }
         }

         boolean var9 = var4.isEmpty();
         if (!var9) {
            String var10 = ((SchematicMaterialsScreen.State)var6).A();
            Locale var14 = Locale.ROOT;
            String var11 = var10.toLowerCase(var14);
            boolean var12 = var11.contains(var4);
            if (!var12) {
               continue;
            }
         }

         boolean var13 = var2.add((SchematicMaterialsScreen.State)var6);
      }
   }

   private SchematicMaterialsScreen.Snapshot D() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      BlockPos var2 = LitematicaPreview.B(this.J);
      if (var2 == null) {
         var2 = BlockSelection.E();
      }

      LinkedHashMap var3 = new LinkedHashMap();
      Iterator var5 = this.J.K().entrySet().iterator();

      while (true) {
         boolean var11 = var5.hasNext();
         if (!var11) {
            int var4 = 0;
            int var52 = 0;
            Iterator var6 = this.J.D().iterator();

            while (true) {
               boolean var12 = var6.hasNext();
               if (!var12) {
                  if (var52 == var4) {
                     Iterator var55 = var3.values().iterator();

                     while (true) {
                        boolean var13 = var55.hasNext();
                        if (!var13) {
                           break;
                        }

                        Object var14 = var55.next();
                        int var29 = ((SchematicMaterialsScreen.State)var14).B;
                        ((SchematicMaterialsScreen.State)var14).D = var29;
                     }
                  }

                  if (var1.player != null) {
                     PlayerInventory var53 = var1.player.getInventory();

                     for (int var56 = 0; var56 < 36; var56++) {
                        ItemStack var7 = var53.getStack(var56);
                        if (var7 != null) {
                           boolean var15 = var7.isEmpty();
                           if (!var15) {
                              Item var30 = var7.getItem();
                              Object var16 = var3.get(var30);
                              if ((SchematicMaterialsScreen.State)var16 != null) {
                                 if (var56 < 9) {
                                    int var31 = ((SchematicMaterialsScreen.State)var16).A;
                                    int var43 = var7.getCount();
                                    int var32 = var31 + var43;
                                    ((SchematicMaterialsScreen.State)var16).A = var32;
                                 } else {
                                    int var33 = ((SchematicMaterialsScreen.State)var16).E;
                                    int var44 = var7.getCount();
                                    int var34 = var33 + var44;
                                    ((SchematicMaterialsScreen.State)var16).E = var34;
                                 }
                              }
                           }
                        }
                     }
                  }

                  int var54 = 0;
                  Iterator var57 = var3.values().iterator();

                  while (true) {
                     boolean var17 = var57.hasNext();
                     if (!var17) {
                        ArrayList var45 = new ArrayList(var3.values());
                        return new SchematicMaterialsScreen.Snapshot(var45, var4, var52, var54);
                     }

                     Object var18 = var57.next();
                     int var19 = ((SchematicMaterialsScreen.State)var18).C();
                     if (var19 > 0) {
                        var54++;
                     }
                  }
               }

               BlockState var9;
               boolean var24;
               label104: {
                  Object var21 = var6.next();
                  int var58 = ((MaterialPalette.State)var21).A;
                  int var59 = ((MaterialPalette.State)var21).D;
                  int var8 = ((MaterialPalette.State)var21).C;
                  var9 = ((MaterialPalette.State)var21).B;
                  var4++;
                  ClientWorld var22 = var1.world;
                  if (var22 != null) {
                     ClientWorld var35 = var1.world;
                     BlockPos var46 = var2.add(var58, var59, var8);
                     BlockState var36 = var35.getBlockState(var46);
                     boolean var23 = var9.equals(var36);
                     if (var23) {
                        var24 = true;
                        break label104;
                     }
                  }

                  var24 = false;
               }

               if (var24) {
                  var52++;
               }

               Block var25 = var9.getBlock();
               Item var10 = var25.asItem();
               if (var10 != null) {
                  Item var37 = Items.AIR;
                  if (var10 != var37) {
                     Function<Item,SchematicMaterialsScreen.State> var47 = SchematicMaterialsScreen.State::new;
                     Object var26 = var3.computeIfAbsent(var10, var47);
                     if (var24) {
                        int var38 = ((SchematicMaterialsScreen.State)var26).D;
                        int var39 = var38 + 1;
                        ((SchematicMaterialsScreen.State)var26).D = var39;
                     }
                  }
               }
            }
         }

         Object var27 = var5.next();
         Object var40 = ((Entry)var27).getKey();
         Function<Item,SchematicMaterialsScreen.State> var48 = SchematicMaterialsScreen.State::new;
         Object var28 = var3.computeIfAbsent((Item)var40, var48);
         Object var49 = ((Entry)var27).getValue();
         long var50 = (Long)var49;
         long var41 = Math.min(2147483647L, var50);
         ((SchematicMaterialsScreen.State)var28).B = (int)var41;
      }
   }

   private void B() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null) {
         SchematicMaterialsScreen.Snapshot var2 = this.D();
         ArrayList var3 = new ArrayList();
         Iterator var4 = var2.component1.iterator();

         while (true) {
            boolean var6 = var4.hasNext();
            if (!var6) {
               var1.player.sendMessage(Text.literal("[Nova] Materials needed - " + this.J.B), false);
               if (var3.isEmpty()) {
                  var1.player.sendMessage(Text.literal("Build complete - no materials remaining."), false);
                  return;
               }

               StringBuilder var26 = new StringBuilder();
               Iterator var5 = var3.iterator();

               while (true) {
                  boolean var10 = var5.hasNext();
                  if (!var10) {
                     if (var26.length() > 0) {
                        var1.player.sendMessage(Text.literal(var26.toString()), false);
                     }

                     return;
                  }

                  Object var11 = var5.next();
                  int var12 = var26.length();
                  if (var12 > 0) {
                     int var13 = var26.length();
                     int var22 = ((String)var11).length();
                     int var14 = var13 + var22;
                     int var15 = var14 + 3;
                     if (var15 > 88) {
                        ClientPlayerEntity var16 = var1.player;
                        String var23 = var26.toString();
                        MutableText var24 = Text.literal(var23);
                        var16.sendMessage(var24, false);
                        var26.setLength(0);
                     }
                  }

                  int var17 = var26.length();
                  if (var17 > 0) {
                     StringBuilder var18 = var26.append("  |  ");
                  }

                  StringBuilder var19 = var26.append((String)var11);
               }
            }

            Object var7 = var4.next();
            int var8 = ((SchematicMaterialsScreen.State)var7).B();
            if (var8 > 0) {
               String var20 = ((SchematicMaterialsScreen.State)var7).A();
               int var25 = ((SchematicMaterialsScreen.State)var7).B();
               String var21 = var20 + " x" + var25;
               boolean var9 = var3.add(var21);
            }
         }
      }
   }

   private void C() {
      Screen var1 = this.I;
      MinecraftClient.getInstance().setScreen(var1);
   }

   public void close() {
      this.C();
   }

   public boolean shouldPause() {
      return false;
   }

   private static final class Snapshot {
      private final List<SchematicMaterialsScreen.State> component1;
      private final int component2;
      private final int component3;
      private final int component4;

      private Snapshot(List<SchematicMaterialsScreen.State> component1, int component2, int component3, int component4) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
         this.component4 = component4;
      }

      public List<SchematicMaterialsScreen.State> component1() { return this.component1; }

      public int component2() { return this.component2; }

      public int component3() { return this.component3; }

      public int component4() { return this.component4; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot.class) return false;
         Snapshot other = (Snapshot) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && this.component2 == other.component2
            && this.component3 == other.component3
            && this.component4 == other.component4;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + Integer.hashCode(this.component2);
         hash = 31 * hash + Integer.hashCode(this.component3);
         hash = 31 * hash + Integer.hashCode(this.component4);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         text.append(", component4=").append((Object) this.component4);
         return text.append(']').toString();
      }

   }

   private static final class State {
      public final Item C;
      public int B;
      public int D;
      public int A;
      public int E;

      public State(Item var1) {
         this.C = var1;
      }

      public String A() {
         return this.C.getDefaultStack().getName().getString();
      }

      public int B() {
         return Math.max(0, this.B - this.D);
      }

      public int C() {
         return Math.max(0, this.B() - this.A - this.E);
      }

      public int D() {
         return this.A + this.E;
      }
   }
}
