package dev.nova.client.screen.render;

import dev.nova.client.network.NetworkGuard;
import dev.nova.client.screen.NovaClickGui;
import dev.nova.client.screen.theme.NovaTheme;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;

public final class ModuleButtonRenderer {
   private static final int[] B;
   private static final int[] A;

   static {
      int[] var0 = new int[9];
      var0[0] = -2;
      var0[2] = 1;
      var0[3] = -1;
      var0[5] = 2;
      var0[6] = -1;
      var0[8] = 1;
      B = var0;
      int[] var1 = new int[]{-1, -1, -1, 0, 1, 0, 3, 2, 2};
      A = var1;
   }

   private ModuleButtonRenderer() {
   }

    public static void A(Object object, Object object2, int n, int n2, float f) {
        try {
            String string;
            String string2;
            int n3;
            int n4;
            Class<?> clazz = object.getClass();
            Object object3 = ModuleButtonRenderer.B(object);
            Class<?> clazz2 = object3.getClass();
            Class<?> clazz3 = object2.getClass();
            boolean bl = (Boolean)ModuleButtonRenderer.A(clazz, "selected").get(object);
            boolean bl2 = (Boolean)ModuleButtonRenderer.A(clazz, "toggled").get(object);
            Field field = ModuleButtonRenderer.A(clazz, "hoverProgress");
            Field field2 = ModuleButtonRenderer.A(clazz, "selectionProgress");
            Field field3 = ModuleButtonRenderer.A(clazz, "lastAnimNanos");
            boolean bl3 = (Boolean)NetworkGuard.invoke(ModuleButtonRenderer.A(clazz, "isHovered", 0), object, new Object[0]);
            long l = System.nanoTime();
            long l2 = field3.getLong(object);
            field3.setLong(object, l);
            double d = Math.max(0.0, Math.min(0.05, (double)(l - l2) / 1.0E9));
            float f2 = field.getFloat(object);
            double d2 = bl3 ? 0.075 : 0.12;
            float f3 = bl3 ? 1.0f : 0.0f;
            float f4 = f2 + (f3 - f2) * (float)(1.0 - Math.exp(-d / d2));
            field.setFloat(object, f4);
            float f5 = field2.getFloat(object);
            float f6 = bl ? 1.0f : 0.0f;
            float f7 = f5 + (f6 - f5) * (float)(1.0 - Math.exp(-d / 0.095));
            field2.setFloat(object, f7);
            float f8 = f7 * f7 * (3.0f - 2.0f * f7);
            int n5 = (Integer)NetworkGuard.invoke(ModuleButtonRenderer.A(clazz, "getX", 0), object, new Object[0]);
            int n6 = (Integer)NetworkGuard.invoke(ModuleButtonRenderer.A(clazz, "getY", 0), object, new Object[0]);
            int n7 = (Integer)NetworkGuard.invoke(ModuleButtonRenderer.A(clazz, "getWidth", 0), object, new Object[0]);
            int n8 = (Integer)NetworkGuard.invoke(ModuleButtonRenderer.A(clazz, "getHeight", 0), object, new Object[0]);
            Object object4 = ModuleButtonRenderer.A(NetworkGuard.invoke(ModuleButtonRenderer.A(clazz, "getMessage", 0), object, new Object[0]));
            boolean bl4 = ((String)object4).equalsIgnoreCase("Apply") || ((String)object4).equalsIgnoreCase("Save");
            NovaTheme.State state = NovaTheme.D();
            Object object5 = ModuleButtonRenderer.A(clazz2, "textRenderer").get(object3);
            Method method = ModuleButtonRenderer.A(clazz2, "fillRound", 7);
            Method method2 = ModuleButtonRenderer.A(clazz2, "drawRoundOutline", 9);
            Method method3 = ModuleButtonRenderer.A(clazz2, "withAlpha", 2);
            Method method4 = ModuleButtonRenderer.A(clazz2, "trimToWidth", 2);
            Method method5 = ModuleButtonRenderer.A(object5.getClass(), "getWidth", 1);
            Method method6 = ModuleButtonRenderer.A(clazz3, "drawText", 6);
            int n9 = NovaTheme.A();
            int n10 = Math.min(8, Math.max(6, n8 / 2 - 2));
            float f9 = f4 * f4 * (3.0f - 2.0f * f4);
            int n11 = NovaTheme.A((String)object4);
            if (n11 >= 0) {
                NovaTheme.State state2 = NovaTheme.A(n11);
                Object[] objectArray = new Object[]{state2.E, 242};
                int n12 = (Integer)NetworkGuard.invoke(method3, object3, objectArray);
                Object[] objectArray2 = new Object[]{state2.I, 250};
                int n13 = ModuleButtonRenderer.A(n12, (Integer)NetworkGuard.invoke(method3, object3, objectArray2), f9);
                if (bl) {
                    Object[] objectArray3 = new Object[]{state2.Q, 244};
                    n13 = ModuleButtonRenderer.A(n13, (Integer)NetworkGuard.invoke(method3, object3, objectArray3), 0.34f * f8);
                }
                Object[] objectArray4 = new Object[]{object2, n5, n6, n7, n8, 8, n13};
                Object object6 = NetworkGuard.invoke(method, object3, objectArray4);
                Object[] objectArray5 = new Object[2];
                int n14 = bl ? state2.Q : state2.F;
                objectArray5[0] = n14;
                int n15 = bl ? 198 : Math.round(92.0f + 42.0f * f9);
                objectArray5[1] = n15;
                int n16 = (Integer)NetworkGuard.invoke(method3, object3, objectArray5);
                Object[] objectArray6 = new Object[]{object2, n5, n6, n7, n8, 8, n16, n13, 1};
                Object object7 = NetworkGuard.invoke(method2, object3, objectArray6);
                Object[] objectArray7 = new Object[7];
                objectArray7[0] = object2;
                objectArray7[1] = n5 + 9;
                objectArray7[2] = n6 + 7;
                objectArray7[3] = 7;
                objectArray7[4] = 14;
                objectArray7[5] = 4;
                Object[] objectArray8 = new Object[]{state2.Q, 248};
                objectArray7[6] = (Integer)NetworkGuard.invoke(method3, object3, objectArray8);
                Object object8 = NetworkGuard.invoke(method, object3, objectArray7);
                Object[] objectArray9 = new Object[7];
                objectArray9[0] = object2;
                objectArray9[1] = n5 + 14;
                objectArray9[2] = n6 + 7;
                objectArray9[3] = 7;
                objectArray9[4] = 14;
                objectArray9[5] = 4;
                Object[] objectArray10 = new Object[]{state2.D, 242};
                objectArray9[6] = (Integer)NetworkGuard.invoke(method3, object3, objectArray10);
                Object object9 = NetworkGuard.invoke(method, object3, objectArray9);
                Object[] objectArray11 = new Object[]{object5, NovaClickGui.B(state2.B), n5 + 29, n6 + 5, 0xFF000000 | state2.P, false};
                Object object10 = NetworkGuard.invoke(method6, object2, objectArray11);
                Object[] objectArray12 = new Object[]{object5, NovaClickGui.E(state2.N), n5 + 29, n6 + 16, 0xFF000000 | state2.J, false};
                Object object11 = NetworkGuard.invoke(method6, object2, objectArray12);
                if (!bl) return;
                Object[] objectArray13 = new Object[7];
                objectArray13[0] = object2;
                objectArray13[1] = n5 + n7 - 13;
                objectArray13[2] = n6 + (n8 - 5) / 2;
                objectArray13[3] = 5;
                objectArray13[4] = 5;
                objectArray13[5] = 3;
                Object[] objectArray14 = new Object[]{state2.P, 238};
                objectArray13[6] = (Integer)NetworkGuard.invoke(method3, object3, objectArray14);
                Object object12 = NetworkGuard.invoke(method, object3, objectArray13);
                return;
            }
            if (bl4) {
                Object[] objectArray = new Object[]{NovaTheme.F(), 242};
                int n17 = (Integer)NetworkGuard.invoke(method3, object3, objectArray);
                Object[] objectArray15 = new Object[]{state.D, 250};
                n4 = ModuleButtonRenderer.A(n17, (Integer)NetworkGuard.invoke(method3, object3, objectArray15), f9);
            } else {
                Object[] objectArray = new Object[]{state.L, 240};
                int n18 = (Integer)NetworkGuard.invoke(method3, object3, objectArray);
                Object[] objectArray16 = new Object[]{NovaTheme.C(), 248};
                int n19 = ModuleButtonRenderer.A(n18, (Integer)NetworkGuard.invoke(method3, object3, objectArray16), f9);
                Object[] objectArray17 = new Object[]{NovaTheme.B(), 250};
                n4 = ModuleButtonRenderer.A(n19, (Integer)NetworkGuard.invoke(method3, object3, objectArray17), f8);
            }
            Object[] objectArray = new Object[]{object2, n5, n6, n7, n8, n10, n4};
            Object object13 = NetworkGuard.invoke(method, object3, objectArray);
            if (bl4) {
                Object[] objectArray18 = new Object[]{state.H, 126};
                int n20 = (Integer)NetworkGuard.invoke(method3, object3, objectArray18);
                Object[] objectArray19 = new Object[]{state.P, 166};
                n3 = ModuleButtonRenderer.A(n20, (Integer)NetworkGuard.invoke(method3, object3, objectArray19), f9);
            } else {
                Object[] objectArray20 = new Object[]{state.F, Math.round(62.0f + 34.0f * f9)};
                int n21 = (Integer)NetworkGuard.invoke(method3, object3, objectArray20);
                Object[] objectArray21 = new Object[]{n9, 176};
                n3 = ModuleButtonRenderer.A(n21, (Integer)NetworkGuard.invoke(method3, object3, objectArray21), f8);
            }
            Object[] objectArray22 = new Object[]{object2, n5, n6, n7, n8, n10, n3, n4, 1};
            Object object14 = NetworkGuard.invoke(method2, object3, objectArray22);
            if (f8 > 0.01f) {
                int n22 = Math.max(0, Math.min(220, Math.round(220.0f * f8)));
                Object[] objectArray23 = new Object[7];
                objectArray23[0] = object2;
                objectArray23[1] = n5 + n7 - 10;
                objectArray23[2] = n6 + (n8 - 3) / 2;
                objectArray23[3] = 3;
                objectArray23[4] = 3;
                objectArray23[5] = 2;
                Object[] objectArray24 = new Object[]{state.P, n22};
                objectArray23[6] = (Integer)NetworkGuard.invoke(method3, object3, objectArray24);
                Object object15 = NetworkGuard.invoke(method, object3, objectArray23);
            }
            int n23 = bl4 ? 0xFF000000 | state.P : ModuleButtonRenderer.A(0xFF000000 | state.J, 0xFF000000 | state.P, Math.max(f9, f8));
            int n24 = n6 + Math.max(3, (n8 - 8) / 2);
            boolean bl5 = ((String)object4).equals("Blur") || ((String)object4).endsWith(" ON") || ((String)object4).endsWith(" OFF");
            boolean bl6 = bl2 || ((String)object4).endsWith(" ON");
            if (bl5) {
                if (((String)object4).endsWith(" ON")) {
                    object4 = ((String)object4).substring(0, ((String)object4).length() - 3);
                } else if (((String)object4).endsWith(" OFF")) {
                    object4 = ((String)object4).substring(0, ((String)object4).length() - 4);
                }
                if (((String)object4).equalsIgnoreCase("toggle")) {
                    object4 = "";
                } else if (!((String)object4).isEmpty()) {
                    object4 = Character.toUpperCase(((String)object4).charAt(0)) + ((String)object4).substring(1);
                }
                boolean bl7 = n7 >= 72 || ((String)object4).isEmpty();
                if (bl7) {
                    int n25 = ((String)object4).isEmpty() ? n5 + (n7 - 19) / 2 : n5 + n7 - 19 - 6;
                    int n26 = n6 + n8 / 2 - 8 / 2;
                    int n27 = bl6 ? NovaTheme.A(n9, state.D, 0.38f) : NovaTheme.A(state.L, state.G, 0.34f);
                    Object[] objectArray25 = new Object[7];
                    objectArray25[0] = object2;
                    objectArray25[1] = n25;
                    objectArray25[2] = n26;
                    objectArray25[3] = 19;
                    objectArray25[4] = 8;
                    objectArray25[5] = 8 / 2;
                    Object[] objectArray26 = new Object[2];
                    objectArray26[0] = n27;
                    int n28 = bl6 ? 226 : 190;
                    objectArray26[1] = n28;
                    objectArray25[6] = (Integer)NetworkGuard.invoke(method3, object3, objectArray26);
                    Object object16 = NetworkGuard.invoke(method, object3, objectArray25);
                    int n29 = bl6 ? n25 + 19 - 8 : n25 + 2;
                    Object[] objectArray27 = new Object[]{object2, n29, n26 + 1, 6, 6, 3, -1};
                    Object object17 = NetworkGuard.invoke(method, object3, objectArray27);
                } else {
                    Object[] objectArray28 = new Object[7];
                    objectArray28[0] = object2;
                    objectArray28[1] = n5 + n7 - 12;
                    objectArray28[2] = n6 + n8 / 2 - 3;
                    objectArray28[3] = 6;
                    objectArray28[4] = 6;
                    objectArray28[5] = 3;
                    Object[] objectArray29 = new Object[2];
                    int n30 = bl6 ? n9 : state.G;
                    objectArray29[0] = n30;
                    int n31 = bl6 ? 216 : 184;
                    objectArray29[1] = n31;
                    objectArray28[6] = (Integer)NetworkGuard.invoke(method3, object3, objectArray29);
                    Object object18 = NetworkGuard.invoke(method, object3, objectArray28);
                }
                int n32 = bl7 ? 42 : 22;
                int n33 = Math.max(8, n7 - n32);
                Object[] objectArray30 = new Object[]{object4, n33};
                Object object19 = NetworkGuard.invoke(method4, object3, objectArray30);
                if (((String)object19).isEmpty()) {
                    return;
                }
                Object[] objectArray31 = new Object[]{NovaClickGui.B((String)object19)};
                int n34 = (Integer)NetworkGuard.invoke(method5, object5, objectArray31);
                Object[] objectArray32 = new Object[]{object5, ModuleButtonRenderer.B((String)object19), n5 + Math.max(6, (n33 - n34) / 2) + 1, n24, n23, false};
                Object object20 = NetworkGuard.invoke(method6, object2, objectArray32);
                return;
            }
            int n35 = ((String)object4).indexOf("  ");
            boolean bl8 = n35 > 0 && ((String)object4).codePointAt(0) >= 256;
            if (bl8) {
                string2 = ((String)object4).substring(0, n35);
                string = ((String)object4).substring(n35 + 2);
                int n36 = ModuleButtonRenderer.A(string);
                if (n36 >= 0) {
                    Object object21 = ModuleButtonRenderer.A("net.minecraft.client.gl.RenderPipelines", "GUI_TEXTURED_PREMULTIPLIED_ALPHA").get(null);
                    Object object22 = ModuleButtonRenderer.A(clazz2, "SIDEBAR_ICONS_SELECTED_TEXTURE").get(null);
                    Method method7 = ModuleButtonRenderer.A(clazz3, "drawTexture", 12);
                    Object[] objectArray33 = new Object[]{string, Math.max(8, n7 - 38)};
                    Object object23 = NetworkGuard.invoke(method4, object3, objectArray33);
                    Object[] objectArray34 = new Object[]{NovaClickGui.B((String)object23)};
                    Integer n37 = (Integer)NetworkGuard.invoke(method5, object5, objectArray34);
                    int n38 = A[n36];
                    int n39 = B[n36];
                    Object[] objectArray35 = new Object[]{object21, object22, n5 + 7 + n39, n6 + (n8 - 18) / 2 + n38, Float.valueOf(n36 % 3 * 418), Float.valueOf(n36 / 3 * 418), 18, 18, 418, 418, 1254, 1254};
                    Object object24 = NetworkGuard.invoke(method7, object2, objectArray35);
                    Object[] objectArray36 = new Object[]{object5, ModuleButtonRenderer.B((String)object23), n5 + 31, n24, n23, false};
                    Object object25 = NetworkGuard.invoke(method6, object2, objectArray36);
                    return;
                }
            } else {
                int n40 = Math.max(8, n7 - 18);
                Object object26 = bl4 && !((String)object4).isEmpty() ? Character.toUpperCase(((String)object4).charAt(0)) + ((String)object4).substring(1) : object4;
                Object[] objectArray37 = new Object[]{object26, n40};
                Object object27 = NetworkGuard.invoke(method4, object3, objectArray37);
                Object[] objectArray38 = new Object[]{NovaClickGui.B((String)object27)};
                Object[] objectArray39 = new Object[]{object5, ModuleButtonRenderer.B((String)object27), n5 + Math.max(6, (n7 - (Integer)NetworkGuard.invoke(method5, object5, objectArray38)) / 2) + 1, n24, n23, false};
                Object object28 = NetworkGuard.invoke(method6, object2, objectArray39);
                return;
            }
            Object[] objectArray40 = new Object[]{string, Math.max(8, n7 - 38)};
            Object object29 = NetworkGuard.invoke(method4, object3, objectArray40);
            Object[] objectArray41 = new Object[]{NovaClickGui.C(string2)};
            Object[] objectArray42 = new Object[6];
            objectArray42[0] = object5;
            objectArray42[1] = NovaClickGui.C(string2);
            objectArray42[2] = n5 + 7 + Math.max(0, (18 - (Integer)NetworkGuard.invoke(method5, object5, objectArray41)) / 2);
            objectArray42[3] = n24;
            int n41 = bl ? 0xFF000000 | state.P : 0xFF000000 | state.J;
            objectArray42[4] = n41;
            objectArray42[5] = false;
            Object object30 = NetworkGuard.invoke(method6, object2, objectArray42);
            Object[] objectArray43 = new Object[]{object5, ModuleButtonRenderer.B((String)object29), n5 + 31, n24, n23, false};
            Object object31 = NetworkGuard.invoke(method6, object2, objectArray43);
            return;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            RuntimeException runtimeException = new RuntimeException("Failed to render polished button", reflectiveOperationException);
            throw runtimeException;
        }
    }

    public static void A(Object object, Object object2, int n, int n2, int n3, int n4, int n5, float f) {
        try {
            int n6;
            Object object3;
            int n7;
            Class<?> clazz;
            block13: {
                clazz = object.getClass();
                n7 = ((Enum)ModuleButtonRenderer.A(clazz, "selectedModule").get(object)).ordinal();
                object3 = NetworkGuard.invoke(ModuleButtonRenderer.A(clazz, "frame", 0), object, new Object[0]);
                switch (n7) {
                    case 10: {
                        int n8 = ((int[])object3)[3];
                        n6 = Math.min(244, n8 - 92);
                        break block13;
                    }
                    case 4: {
                        n6 = 238;
                        break block13;
                    }
                    case 8: {
                        break;
                    }
                    case 7: {
                        n6 = 160;
                        break block13;
                    }
                    case 0: {
                        n6 = ((int[])object3)[3] - 92;
                        break block13;
                    }
                    case 5: {
                        break;
                    }
                    default: {
                        n6 = 160;
                        break block13;
                    }
                    case 9: {
                        break;
                    }
                    case 6:
                }
                int n9 = ((int[])object3)[3];
                n6 = Math.min(230, n9 - 92);
            }
            int n10 = ((int[])object3)[3];
            int n11 = Math.min(n6, n10 - 92);
            Method method = ModuleButtonRenderer.A(clazz, "fillRound", 7);
            Method method2 = ModuleButtonRenderer.A(clazz, "drawRoundOutline", 9);
            Method method3 = ModuleButtonRenderer.A(clazz, "withAlpha", 2);
            NovaTheme.State state = NovaTheme.D();
            Object[] objectArray = new Object[]{state.E, Math.round(230.0f + 16.0f * f)};
            int n12 = (Integer)NetworkGuard.invoke(method3, object, objectArray);
            Object[] objectArray2 = new Object[]{object2, n, n2, n3, n11, 8, n12};
            Object object4 = NetworkGuard.invoke(method, object, objectArray2);
            Object[] objectArray3 = new Object[9];
            objectArray3[0] = object2;
            objectArray3[1] = n;
            objectArray3[2] = n2;
            objectArray3[3] = n3;
            objectArray3[4] = n11;
            objectArray3[5] = 8;
            Object[] objectArray4 = new Object[]{state.F, Math.round(82.0f + 24.0f * f)};
            objectArray3[6] = (Integer)NetworkGuard.invoke(method3, object, objectArray4);
            objectArray3[7] = n12;
            objectArray3[8] = 1;
            Object object5 = NetworkGuard.invoke(method2, object, objectArray3);
            Object[] objectArray5 = new Object[7];
            objectArray5[0] = object2;
            objectArray5[1] = n + 10;
            objectArray5[2] = n2 + 29;
            objectArray5[3] = n3 - 20;
            objectArray5[4] = 1;
            objectArray5[5] = 0;
            Object[] objectArray6 = new Object[]{NovaTheme.A(), 58};
            objectArray5[6] = (Integer)NetworkGuard.invoke(method3, object, objectArray6);
            Object object6 = NetworkGuard.invoke(method, object, objectArray5);
            if (n7 != 0) return;
            int n13 = 0;
            while (n13 < 4) {
                int n14 = n2 + 126;
                int n15 = n13 * 18;
                int n16 = n14 + n15;
                Object[] objectArray7 = new Object[2];
                int n17 = state.L;
                Integer n18 = n17;
                objectArray7[0] = n18;
                Integer n19 = 234;
                objectArray7[1] = n19;
                Object object7 = NetworkGuard.invoke(method3, object, objectArray7);
                int n20 = (Integer)object7;
                Object[] objectArray8 = new Object[7];
                objectArray8[0] = object2;
                int n21 = n + 10;
                Integer n22 = n21;
                objectArray8[1] = n22;
                Integer n23 = n16;
                objectArray8[2] = n23;
                int n24 = n3 - 20;
                Integer n25 = n24;
                objectArray8[3] = n25;
                Integer n26 = 16;
                objectArray8[4] = n26;
                Integer n27 = 5;
                objectArray8[5] = n27;
                Integer n28 = n20;
                objectArray8[6] = n28;
                Object object8 = NetworkGuard.invoke(method, object, objectArray8);
                Object[] objectArray9 = new Object[9];
                objectArray9[0] = object2;
                int n29 = n + 10;
                Integer n30 = n29;
                objectArray9[1] = n30;
                Integer n31 = n16;
                objectArray9[2] = n31;
                int n32 = n3 - 20;
                Integer n33 = n32;
                objectArray9[3] = n33;
                Integer n34 = 16;
                objectArray9[4] = n34;
                Integer n35 = 5;
                objectArray9[5] = n35;
                Object[] objectArray10 = new Object[2];
                int n36 = state.F;
                Integer n37 = n36;
                objectArray10[0] = n37;
                Integer n38 = 88;
                objectArray10[1] = n38;
                Object object9 = NetworkGuard.invoke(method3, object, objectArray10);
                objectArray9[6] = (Integer)object9;
                Integer n39 = n20;
                objectArray9[7] = n39;
                Integer n40 = 1;
                objectArray9[8] = n40;
                Object object10 = NetworkGuard.invoke(method2, object, objectArray9);
                ++n13;
            }
            return;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            RuntimeException runtimeException = new RuntimeException("Failed to render polished content panel", reflectiveOperationException);
            throw runtimeException;
        }
    }

   public static void A(Object var0, Object var1, int var2, int var3, int var4) {
      Class var5;
      Object var18;
      try {
         var5 = var0.getClass();
         var18 = A(var5, "message").get(var0);
         if ((String)var18 == null
            || ((String)var18).isBlank()
            || ((String)var18).equals("Ready.")
            || ((String)var18).startsWith("Saved")
            || ((String)var18).startsWith("Theme changed")
            || ((String)var18).startsWith("Cleared")
            || ((String)var18).endsWith(" is ON.")
            || ((String)var18).endsWith(" is OFF.")) {
            return;
         }
      } catch (ReflectiveOperationException var41) {
         RuntimeException var26 = new RuntimeException("Failed to render polished status", var41);
         throw var26;
      }

      Object var6;
      Method var7;
      Method var8;
      Method var9;
      Method var10;
      Method var11;
      int var12;
      int var13;
      int var14;
      NovaTheme.State var15;
      boolean var19;
      label119: {
         try {
            var6 = A(var5, "textRenderer").get(var0);
            var7 = A(var5, "fillRound", 7);
            var8 = A(var5, "drawRoundOutline", 9);
            var9 = A(var5, "withAlpha", 2);
            var10 = A(var5, "trimToWidth", 2);
            var11 = A(var1.getClass(), "drawText", 6);
            var12 = var2 + 10;
            var13 = var3 - 3;
            var14 = Math.max(80, var4 - 20);
            var15 = NovaTheme.D();
            String var16 = ((String)var18).toLowerCase(Locale.ROOT);
            if (!var16.contains("invalid")
               && !var16.contains("error")
               && !var16.contains("failed")
               && !var16.contains("missing")
               && !var16.contains("join a world")
               && !var16.contains("hold an item")
               && !var16.contains("nothing to save")) {
               var19 = false;
               break label119;
            }
         } catch (ReflectiveOperationException var40) {
            RuntimeException var42 = new RuntimeException("Failed to render polished status", var40);
            throw var42;
         }

          {
            var19 = true;
         }
      }

      int var20;
      label118: {
          {
            if (var19) {
               var20 = var15.M;
               break label118;
            }
         }

          {
            var20 = var15.O;
         }
      }

      try {
         Object[] var27 = new Object[]{NovaTheme.A(var15.I, var20, 0.08F), 242};
         int var17 = (Integer)NetworkGuard.invoke(var9, var0, var27);
         Object[] var28 = new Object[]{var1, var12, var13, var14, 20, 8, var17};
         Object var21 = NetworkGuard.invoke(var7, var0, var28);
         Object[] var29 = new Object[9];
         var29[0] = var1;
         var29[1] = var12;
         var29[2] = var13;
         var29[3] = var14;
         var29[4] = 20;
         var29[5] = 8;
         Object[] var33 = new Object[]{var20, 118};
         var29[6] = (Integer)NetworkGuard.invoke(var9, var0, var33);
         var29[7] = var17;
         var29[8] = 1;
         Object var22 = NetworkGuard.invoke(var8, var0, var29);
         Object[] var30 = new Object[]{var1, var12 + 5, var13 + 7, 3, 6, 2, null};
         Object[] var34 = new Object[]{var20, 224};
         var30[6] = (Integer)NetworkGuard.invoke(var9, var0, var34);
         Object var23 = NetworkGuard.invoke(var7, var0, var30);
         Object[] var31 = new Object[]{(String)var18, var14 - 20};
         Object var24 = NetworkGuard.invoke(var10, var0, var31);
         Object[] var32 = new Object[]{var6, B((String)var24), var12 + 12, var13 + 6, 0xFF000000 | var15.P, false};
         Object var25 = NetworkGuard.invoke(var11, var1, var32);
      } catch (ReflectiveOperationException var36) {
         RuntimeException var46 = new RuntimeException("Failed to render polished status", var36);
         throw var46;
      }
   }

   private static String A(Object var0) throws ReflectiveOperationException {
      return (String)NetworkGuard.invoke(A(var0.getClass(), "getString", 0), var0, new Object[0]);
   }

   private static Object B(String var0) throws ReflectiveOperationException {
      return NovaClickGui.B(var0);
   }

   private static int A(String var0) {
      int var10000 = var0.trim().hashCode();
      if (var10000 == -773165566) {
         return 0;
      } else if (var10000 == -1317642423) {
         return 1;
      } else if (var10000 == 788811101) {
         return 2;
      } else if (var10000 == -787621002) {
         return 3;
      } else if (var10000 == 2136541204) {
         return 4;
      } else if (var10000 == 1616553071) {
         return 5;
      } else if (var10000 == -1924903163) {
         return 6;
      } else if (var10000 == 1499275331) {
         return 7;
      } else {
         return var10000 == 80774569 ? 8 : -1;
      }
   }

   private static int A(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      return Math.round((var0 >>> 24) + ((float)(var1 >>> 24) - (var0 >>> 24)) * var3) << 24
         | Math.round((var0 >> 16 & 0xFF) + ((float)(var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var3) << 16
         | Math.round((var0 >> 8 & 0xFF) + ((float)(var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var3) << 8
         | Math.round((var0 & 0xFF) + ((float)(var1 & 0xFF) - (var0 & 0xFF)) * var3);
   }

   private static Field A(String var0, String var1) throws ReflectiveOperationException {
      Field var2 = dev.nova.client.loader.MappedReflection.getDeclaredField(dev.nova.client.loader.MappedReflection.forName(var0), var1);
      var2.setAccessible(true);
      return var2;
   }

   private static Object B(Object var0) throws ReflectiveOperationException {
      try {
         return A(var0.getClass(), "this$0").get(var0);
      } catch (NoSuchFieldException var6) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2 != null && var2.currentScreen instanceof NovaClickGui) {
            return var2.currentScreen;
         }

         NoSuchFieldException var3 = new NoSuchFieldException("UiButton has no synthetic owner and the active screen is not LarpTabsScreen");
         Throwable var5 = var3.initCause(var6);
         throw var3;
      }
   }

   private static Field A(Class<?> var0, String var1) throws ReflectiveOperationException {
      while (var0 != null) {
         try {
            Field var2 = dev.nova.client.loader.MappedReflection.getDeclaredField(var0, var1);
            var2.setAccessible(true);
            return var2;
         } catch (NoSuchFieldException var6) {
            Class var4 = var0.getSuperclass();
            var0 = var4;
         }
      }

      NoSuchFieldException var5 = new NoSuchFieldException(var1);
      throw var5;
   }

   private static Method A(Class<?> var0, String var1, int var2) throws ReflectiveOperationException {
      Method exactRenderMethod = GuiRenderMethods.resolve(var0, var1, var2);
      if (exactRenderMethod != null) return exactRenderMethod;
      Method[] var5 = var0.getMethods();

      for (int var4 = 0; var4 < var5.length; var4++) {
         Method var7 = var5[var4];
         Method var3 = var7;
         Method var8 = var3;
         String var9 = var8.getName();
         boolean var10 = dev.nova.client.loader.MappedReflection.matchesName(var8, var1);
         if (var10) {
            Method var11 = var3;
            int var12 = var11.getParameterCount();
            if (var12 == var2) {
               var3.setAccessible(true);
               return var3;
            }
         }
      }

      while (var0 != null) {
         Method[] var6 = var0.getDeclaredMethods();

         for (int var22 = 0; var22 < var6.length; var22++) {
            Method var14 = var6[var22];
            Method var21 = var14;
            Method var15 = var21;
            String var16 = var15.getName();
            boolean var17 = dev.nova.client.loader.MappedReflection.matchesName(var15, var1);
            if (var17) {
               Method var18 = var21;
               int var19 = var18.getParameterCount();
               if (var19 == var2) {
                  var21.setAccessible(true);
                  return var21;
               }
            }
         }

         Class var13 = var0.getSuperclass();
         var0 = var13;
      }

      NoSuchMethodException var20 = new NoSuchMethodException(var1);
      throw var20;
   }
}
