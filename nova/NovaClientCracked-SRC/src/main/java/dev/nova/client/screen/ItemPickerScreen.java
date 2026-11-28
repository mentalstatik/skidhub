package dev.nova.client.screen;

import dev.nova.client.screen.widget.ModuleToggleButton;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class ItemPickerScreen extends Screen {
   private final Screen D;
   private final Consumer<Identifier> A;
   private TextFieldWidget G;
   private final List<ItemPickerScreen.State> C;
   private final List<ItemPickerScreen.State> F;
   private final List<ItemPickerScreen.ItemButton> E;
   private int B;

   public ItemPickerScreen(Screen var1, Consumer<Identifier> var2) {
      super(Text.literal("Pick Item"));
      ArrayList var3 = new ArrayList();
      this.C = var3;
      ArrayList var4 = new ArrayList();
      this.F = var4;
      ArrayList var5 = new ArrayList();
      this.E = var5;
      this.D = var1;
      this.A = var2;
   }

   protected void init() {
      this.clearChildren();
      this.E.clear();
      this.B = 0;
      this.C.clear();
      Iterator var2 = Registries.BLOCK.getIds().iterator();

      while (true) {
         boolean var4 = var2.hasNext();
         if (!var4) {
            this.C.sort(Comparator.comparing(var0 -> var0.B.toString()));
            int var15 = Math.min(320, this.width - 40);
            TextFieldWidget var14 = new TextFieldWidget(this.textRenderer, (this.width - var15) / 2, 18, var15, 20, Text.literal("Search"));
            this.G = (TextFieldWidget)this.addDrawableChild(var14);
            this.G.setChangedListener(this::A);
            this.G.setMaxLength(64);
            this.G.setFocused(true);
            this.A("");
            ModuleToggleButton var13 = new ModuleToggleButton((this.width - 90) / 2, this.height - 28, 90, 20, Text.literal("Cancel"), var1x -> this.close());
            Element var10 = this.addDrawableChild(var13);
            return;
         }

         Object var5 = var2.next();
         DefaultedRegistry var6 = Registries.BLOCK;
         Object var7 = var6.get((Identifier)var5);
         Item var3 = ((Block)var7).asItem();
         Item var11 = Items.AIR;
         if (var3 != var11) {
            List var8 = this.C;
            ItemStack var1 = new ItemStack(var3);
            ItemPickerScreen.State var12 = new ItemPickerScreen.State((Identifier)var5, var1);
            boolean var9 = var8.add(var12);
         }
      }
   }

   public void close() {
      if (this.client != null) {
         this.client.setScreen(this.D);
      }
   }

   private void A(String var1) {
      String var5;
      if (var1 == null) {
         var5 = "";
      } else {
         Locale var2 = Locale.ROOT;
         var5 = var1.trim().toLowerCase(var2);
      }

      this.F.clear();
      if (var5.isEmpty()) {
         boolean var6 = this.F.addAll(this.C);
      } else {
         Iterator var3 = this.C.iterator();

         while (true) {
            boolean var7 = var3.hasNext();
            if (!var7) {
               break;
            }

            Object var8 = var3.next();
            Identifier var9 = ((ItemPickerScreen.State)var8).B;
            String var10 = var9.toString();
            Locale var14 = Locale.ROOT;
            String var4 = var10.toLowerCase(var14);
            boolean var11 = var4.contains(var5);
            if (var11) {
               List var12 = this.F;
               boolean var13 = var12.add((ItemPickerScreen.State)var8);
            }
         }
      }

      this.B = 0;
      this.A();
   }

   private void A() {
      Iterator var1 = this.E.iterator();

      while (true) {
         boolean var14 = var1.hasNext();
         if (!var14) {
            this.E.clear();
            int var28 = this.height - 40;
            int var2 = Math.max(1, Math.min(10, (this.width - 40) / 22));
            int var3 = Math.max(1, (var28 - 52) / 22);
            int var4 = Math.max(0, (this.F.size() + var2 - 1) / var2 - var3);
            if (this.B > var4) {
               this.B = var4;
            }

            int var5 = (this.width - var2 * 22) / 2;
            int var6 = this.B;

            for (int var7 = 0; var7 < var3; var7++) {
               int var16 = var6 + var7;
               int var8 = var16 * var2;
               List var22 = this.F;
               int var23 = var22.size();
               if (var8 >= var23) {
                  break;
               }

               int var24 = var7 * 22;
               int var9 = 52 + var24;

               for (int var10 = 0; var10 < var2; var10++) {
                  int var11 = var8 + var10;
                  List var25 = this.F;
                  int var26 = var25.size();
                  if (var11 < var26) {
                     List var17 = this.F;
                     Object var18 = var17.get(var11);
                     int var27 = var10 * 22;
                     int var12 = var5 + var27;
                     ItemPickerScreen.ItemButton var13 = new ItemPickerScreen.ItemButton(var12, var9, 20, 20, (ItemPickerScreen.State)var18);
                     List var19 = this.E;
                     boolean var20 = var19.add(var13);
                     Element var21 = this.addDrawableChild(var13);
                     continue;
                  }
               }
            }

            return;
         }

         Object var15 = var1.next();
         this.remove((ItemPickerScreen.ItemButton)var15);
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      int var9 = this.height - 40;
      if (!(var3 < 52) && !(var3 > var9)) {
         if (var7 > 0.0) {
            this.B = Math.max(0, this.B - 1);
         } else if (var7 < 0.0) {
            this.B = Math.min(Integer.MAX_VALUE, this.B + 1);
         }

         this.A();
         return true;
      } else {
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      super.render(var1, var2, var3, var4);
      int var9 = this.width / 2;
      var1.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Select Block"), var9, 8, 16777215);
      Iterator var5 = this.E.iterator();

      while (true) {
         boolean var6 = var5.hasNext();
         if (!var6) {
            break;
         }

         Object var7 = var5.next();
         boolean var8 = ((ItemPickerScreen.ItemButton)var7).isHovered();
         if (var8) {
            var1.drawTooltip(this.textRenderer, Text.literal(((ItemPickerScreen.ItemButton)var7).N.B.toString()), var2, var3);
            break;
         }
      }
   }

   private final class ItemButton extends ModuleToggleButton {
      private final ItemPickerScreen.State N;

      private ItemButton(int var2, int var3, int var4, int var5, ItemPickerScreen.State var6) {
         super(var2, var3, var4, var5, Text.empty(), var2x -> {
            if (ItemPickerScreen.this.A != null) {
               ItemPickerScreen.this.A.accept(var6.B);
            }

            ItemPickerScreen.this.close();
         });
         this.N = var6;
      }

      @Override
      protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
         int var5 = this.getX();
         int var6 = this.getY();
         int var9;
         if (this.isHovered()) {
            var9 = -1605678261;
         } else {
            var9 = -2144325584;
         }

         var1.fill(var5, var6, var5 + this.getWidth(), var6 + this.getHeight(), var9);
         int var7 = var5 + (this.getWidth() - 16) / 2;
         int var8 = var6 + (this.getHeight() - 16) / 2;
         var1.drawItem(this.N.A, var7, var8);
         var1.drawStackOverlay(MinecraftClient.getInstance().textRenderer, this.N.A, var7, var8);
      }
   }

   private static final class State {
      private final Identifier B;
      private final ItemStack A;

      private State(Identifier var1, ItemStack var2) {
         this.B = var1;
         this.A = var2;
      }
   }
}
