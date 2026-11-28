package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.module.auction.AuctionPriceText;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(ItemStack.class)
public abstract class ItemStackGetNameMixin {
   private static final int A = 5046092;
   private static final Pattern C = Pattern.compile("(?i)^\\s*(?:~\\s*)?\\$\\s*[0-9][0-9,.]*(?:\\.[0-9]+)?\\s*[KMBTQ]?\\s*$");
   private static final Pattern B = Pattern.compile("(?i)^\\s*you(?:'|’|\\s+are)re?\\s+delivering\\s+(\\d+)\\s+(.+?)s?\\s*$");

   @Inject(method = "getName", at = @At("HEAD"), cancellable = true)
   private void onGetName(CallbackInfoReturnable<Text> var1) {
      if (!AuctionPriceText.A()) {
         ItemStack var2 = (ItemStack)(Object)this;
         if (NovaSettings.G(var2)) {
            var1.setReturnValue(NovaSettings.y());
         } else {
            ItemStack var3 = NovaSettings.M(var2);
            if (var3 != var2) {
               var1.setReturnValue(var3.getName());
            }
         }
      }
   }

   @Inject(method = "toHoverableText", at = @At("HEAD"), cancellable = true)
   private void onToHoverableText(CallbackInfoReturnable<Text> var1) {
      if (!AuctionPriceText.A()) {
         ItemStack var2 = (ItemStack)(Object)this;
         if (NovaSettings.G(var2)) {
            var1.setReturnValue(NovaSettings.y());
         } else {
            ItemStack var3 = NovaSettings.M(var2);
            if (var3 != var2) {
               var1.setReturnValue(var3.toHoverableText());
            }
         }
      }
   }

   @Inject(method = "getFormattedName", at = @At("HEAD"), cancellable = true)
   private void onGetFormattedName(CallbackInfoReturnable<Text> var1) {
      if (!AuctionPriceText.A()) {
         ItemStack var2 = (ItemStack)(Object)this;
         if (NovaSettings.G(var2)) {
            var1.setReturnValue(NovaSettings.y());
         } else {
            ItemStack var3 = NovaSettings.M(var2);
            if (var3 != var2) {
               var1.setReturnValue(var3.getFormattedName());
            }
         }
      }
   }

   @Inject(method = "getRarity", at = @At("HEAD"), cancellable = true)
   private void onGetRarity(CallbackInfoReturnable<Rarity> var1) {
      if (!AuctionPriceText.A()) {
         ItemStack var2 = (ItemStack)(Object)this;
         if (NovaSettings.G(var2)) {
            var1.setReturnValue(Rarity.EPIC);
         } else {
            ItemStack var3 = NovaSettings.M(var2);
            if (var3 != var2) {
               var1.setReturnValue(var3.getRarity());
            }
         }
      }
   }

   @Inject(method = "hasGlint", at = @At("HEAD"), cancellable = true)
   private void onHasGlint(CallbackInfoReturnable<Boolean> var1) {
      ItemStack var2 = (ItemStack)(Object)this;
      if (NovaSettings.G(var2) && NovaSettings.recoveredHelper()) {
         var1.setReturnValue(Boolean.TRUE);
      }
   }

   @Inject(method = "getTooltip", at = @At("RETURN"), cancellable = true)
   private void onGetTooltip(TooltipContext var1, PlayerEntity var2, TooltipType var3, CallbackInfoReturnable<List<Text>> var4) {
      if (!AuctionPriceText.A()) {
         ItemStack var7 = (ItemStack)(Object)this;
         if (NovaSettings.G(var7)) {
            ArrayList var26 = new ArrayList();
            var26.add(NovaSettings.y());
            var26.addAll(NovaSettings.A(var7.getCount()));
            var4.setReturnValue(var26);
         } else if (A(var7)) {
            ArrayList var25 = new ArrayList((Collection)var4.getReturnValue());
            String var28 = C(var7);
            A(var25, var28);
            var4.setReturnValue(var25);
         } else {
            String var8 = E(var7);
            if (var8 != null) {
               ArrayList var27 = new ArrayList((Collection)var4.getReturnValue());
               A(var27, var8);
               var4.setReturnValue(var27);
            } else {
               String var9 = NovaSettings.A((List<Text>)var4.getReturnValue());
               if (var9 != null) {
                  ArrayList var29 = new ArrayList((Collection)var4.getReturnValue());

                  for (int var30 = 0; var30 < var29.size(); var30++) {
                     String var31 = ((Text)var29.get(var30)).getString().trim();
                     if (var31.startsWith("~") && C.matcher(var31).matches()) {
                        var29.set(var30, A(var9));
                        break;
                     }
                  }

                  var4.setReturnValue(var29);
               } else {
                  ItemStack var10 = NovaSettings.M(var7);
                  ArrayList<Text> var11 = new ArrayList<Text>((Collection)var4.getReturnValue());
                  boolean var12 = false;
                  String var13 = NovaSettings.F(var7);
                  if (var13 == null) {
                     var13 = NovaSettings.O(var7);
                  }

                  boolean var14 = var11.stream().map(var0 -> var0.getString().toLowerCase(Locale.ROOT)).anyMatch(var0 -> var0.contains("delivered"));
                  boolean var15 = var11.stream().map(var0 -> var0.getString().toLowerCase(Locale.ROOT)).anyMatch(var0 -> var0.contains("deliver items"));
                  boolean var16 = var11.stream().anyMatch(var0 -> B.matcher(var0.getString()).matches());
                  boolean var6 = var14 && var15 || var16;
                  if (var6) {
                     for (int var17 = 0; var17 < var11.size(); var17++) {
                        String var18 = ((Text)var11.get(var17)).getString();
                        Matcher var19 = B.matcher(var18);
                        if (var19.matches()) {
                           String var20 = var19.group(2).trim();
                           String var5 = NovaSettings.E(var20);
                           if (var5 == null && var20.endsWith("s")) {
                              var5 = NovaSettings.E(var20.substring(0, var20.length() - 1));
                           }

                           if (var5 != null) {
                              var11.set(
                                 var17,
                                 Text.empty()
                                    .append(Text.literal("You're delivering ").withColor(11184810))
                                    .append(Text.literal(var19.group(1) + " ").withColor(65408))
                                    .append(Text.literal(var5).withColor(16777215))
                              );
                           }
                        }
                     }

                     var11.removeIf(var0 -> {
                        String var1x = var0.getString().trim();
                        return var1x.startsWith("~") && C.matcher(var1x).matches();
                     });
                     var13 = null;
                     var12 = true;
                  }

                  if (var13 != null) {
                     ArrayList<Text> var32 = new ArrayList<Text>(var11.size() + 1);
                     boolean var34 = false;

                     for (Text var36 : (Iterable<Text>)(Iterable<?>)(var11)) {
                        String var23 = var36.getString().trim();
                        boolean var22 = var23.toLowerCase(Locale.ROOT).contains("worth:");
                        boolean var21 = C.matcher(var23).matches()
                           || var23.contains("$") && var23.matches(".*\\$\\s*[0-9][0-9,]*(?:\\.[0-9]+)?(?:\\s*[KMBTQ])?.*");
                        if (!var22 && !var21) {
                           var32.add(var36);
                        } else {
                           if (!var34) {
                              var32.add(A(var13));
                              var34 = true;
                           }

                           var12 = true;
                        }
                     }

                     if (!var34) {
                        while (!var32.isEmpty() && ((Text)var32.get(var32.size() - 1)).getString().trim().isEmpty()) {
                           var32.remove(var32.size() - 1);
                        }

                        var32.add(A(var13));
                        var12 = true;
                     }

                     var11 = var32;
                  }

                  if (var10 != var7 && var10.isOf(Items.ELYTRA)) {
                     ArrayList var33 = new ArrayList();
                     boolean var35 = false;
                     boolean var37 = false;
                     boolean var39 = var11.stream()
                        .map(var0 -> var0.getString().toLowerCase(Locale.ROOT))
                        .anyMatch(var0 -> var0.contains("unbreaking") || var0.contains("mending"));

                     for (Text var40 : (Iterable<Text>)(Iterable<?>)(var11)) {
                        String var24 = var40.getString().toLowerCase(Locale.ROOT).trim();
                        if (!var24.startsWith("when in main hand:") && !var24.startsWith("when on chest:")) {
                           if (!var24.startsWith("+")
                              || !var24.contains(" armor")
                                 && !var24.contains(" armour")
                                 && !var24.contains("armor toughness")
                                 && !var24.contains("armour toughness")) {
                              if (var35 && var24.startsWith("+")) {
                                 var12 = true;
                                 var35 = false;
                              } else {
                                 if (!var24.isEmpty()) {
                                    var35 = false;
                                 }

                                 var33.add(var40);
                                 if (!var37 && !var39 && !var24.isEmpty()) {
                                    var37 = true;
                                    var33.add(A("enchantment.minecraft.unbreaking", "enchantment.level.3"));
                                    var33.add(A("enchantment.minecraft.mending", null));
                                 }
                              }
                           } else {
                              var12 = true;
                              var35 = false;
                           }
                        } else {
                           var12 = true;
                           var35 = true;
                        }
                     }

                     var11 = var33;
                  }

                  if (var12) {
                     var4.setReturnValue(A(var11));
                  }
               }
            }
         }
      }
   }

   private static Text A(String var0, String var1) {
      MutableText var2 = Text.translatable(var0);
      if (var1 != null) {
         var2 = var2.append(Text.literal(" ")).append(Text.translatable(var1));
      }

      return var2.styled(var0x -> var0x.withColor(Formatting.GRAY).withItalic(Boolean.FALSE));
   }

   private static boolean A(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Item var1 = var0.getItem();
         if (var1 instanceof BlockItem && ((BlockItem)var1).getBlock() instanceof ShulkerBoxBlock) {
            ContainerComponent var2 = (ContainerComponent)var0.get(DataComponentTypes.CONTAINER);
            return var2 != null && var2.streamNonEmpty().anyMatch(ItemStackGetNameMixin::B);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean B(ItemStack var0) {
      return var0 != null && !var0.isEmpty() ? NovaSettings.G(var0) : false;
   }

   private static String C(ItemStack var0) {
      ContainerComponent var1 = (ContainerComponent)var0.get(DataComponentTypes.CONTAINER);
      if (var1 == null) {
         return "$0";
      }

      int var2 = 0;

      for (ItemStack var3 : var1.iterateNonEmpty()) {
         if (NovaSettings.G(var3)) {
            var2 += Math.max(0, var3.getCount());
         }
      }

      return A(var2);
   }

   private static String E(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Item var1 = var0.getItem();
         if (var1 instanceof BlockItem && ((BlockItem)var1).getBlock() instanceof ShulkerBoxBlock) {
            ContainerComponent var2 = (ContainerComponent)var0.get(DataComponentTypes.CONTAINER);
            if (var2 == null) {
               return null;
            }

            BigDecimal var3 = BigDecimal.ZERO;
            boolean var4 = false;

            for (ItemStack var5 : var2.iterateNonEmpty()) {
               BigDecimal var7 = NovaSettings.E(var5);
               if (var7 == null) {
                  var7 = NovaSettings.B(var5);
               }

               if (var7 != null) {
                  var3 = var3.add(var7);
                  var4 = true;
               }
            }

            return var4 && var3.signum() > 0 ? NovaSettings.A(var3) : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static String A(long var0) {
      String[] var3 = new String[]{"", "K", "M", "B", "T"};
      long var4 = 1L;

      int var2;
      for (var2 = 0; var2 < var3.length - 1 && var0 >= var4 * 1000L; var2++) {
         var4 *= 1000L;
      }

      if (var2 == 0) {
         return "$" + var0;
      }

      long var6 = var0 * 100L / var4;
      long var8 = var6 / 100L;
      long var10 = var6 % 100L;
      String var12 = var8 + "." + (var10 < 10L ? "0" : "") + var10;

      while (var12.endsWith("0")) {
         var12 = var12.substring(0, var12.length() - 1);
      }

      if (var12.endsWith(".")) {
         var12 = var12.substring(0, var12.length() - 1);
      }

      return "$" + var12 + var3[var2];
   }

   private static Text B(String var0) {
      return Text.empty()
         .append(Text.literal("Worth: ").styled(var0x -> var0x.withColor(Formatting.GRAY).withItalic(Boolean.FALSE)))
         .append(Text.literal(var0).styled(var0x -> var0x.withColor(5046092).withItalic(Boolean.FALSE)));
   }

   private static Text A(String var0) {
      String var1 = var0 == null ? "0" : var0.trim();
      if (var1.startsWith("$")) {
         var1 = var1.substring(1).trim();
      }

      return Text.empty()
         .append(Text.literal("~").styled(var0x -> var0x.withColor(5592405).withItalic(Boolean.FALSE)))
         .append(Text.literal("$").styled(var0x -> var0x.withColor(65280).withItalic(Boolean.FALSE)))
         .append(Text.literal(" " + var1).styled(var0x -> var0x.withColor(Formatting.WHITE).withItalic(Boolean.FALSE)));
   }

   private static Text B() {
      return Text.literal("Contains 27 stack(s)").styled(var0 -> var0.withColor(Formatting.GRAY).withItalic(Boolean.FALSE));
   }

   private static Text A() {
      return Text.empty()
         .append(Text.literal("Left Shift: ").styled(var0 -> var0.withColor(Formatting.GOLD).withItalic(Boolean.FALSE)))
         .append(Text.literal("view contents").styled(var0 -> var0.withColor(Formatting.WHITE).withItalic(Boolean.FALSE)));
   }

   private static List<Text> A(List<Text> var0) {
      ArrayList var1 = new ArrayList(var0.size());
      boolean var2 = false;

      for (int var3 = 0; var3 < var0.size(); var3++) {
         Text var4 = (Text)var0.get(var3);
         boolean var5 = var4.getString().trim().isEmpty();
         boolean var6 = var3 + 1 < var0.size() && C.matcher(((Text)var0.get(var3 + 1)).getString().trim()).matches();
         boolean var7 = !var1.isEmpty() && C.matcher(((Text)var1.get(var1.size() - 1)).getString().trim()).matches();
         if ((!var5 || !var6 && !var7) && (!var5 || !var1.isEmpty() && !var2)) {
            var1.add(var4);
            var2 = var5;
         }
      }

      while (!var1.isEmpty() && ((Text)var1.get(var1.size() - 1)).getString().trim().isEmpty()) {
         var1.remove(var1.size() - 1);
      }

      return var1;
   }

   private static long D(ItemStack var0) {
      return Math.max(0, var0.getCount());
   }

   private static String A(int var0) {
      int var1 = Math.max(0, var0);
      if (var1 < 1000) {
         return "$" + var1 + "K";
      } else {
         int var2 = var1 / 10;
         if (var2 % 100 != 0) {
            return var2 % 10 != 0 ? "$" + var2 / 100 + "." + var2 % 100 + "M" : "$" + var2 / 100 + "." + var2 / 10 % 10 + "M";
         } else {
            return "$" + var2 / 100 + "M";
         }
      }
   }

   private static void A(ArrayList var0, String var1) {
      Iterator var3 = var0.iterator();

      while (var3.hasNext()) {
         String var2 = ((Text)var3.next()).getString().toLowerCase(Locale.ROOT).trim();
         if (var2.contains("worth:") || var2.startsWith("contains ") || var2.contains("left shift:")) {
            var3.remove();
         }
      }

      var3 = var0.iterator();

      while (var3.hasNext()) {
         String var4 = ((Text)var3.next()).getString().trim();
         if (var4.startsWith("~") && C.matcher(var4).matches()) {
            var3.remove();
         }
      }

      var0.add(A(var1));
   }
}
