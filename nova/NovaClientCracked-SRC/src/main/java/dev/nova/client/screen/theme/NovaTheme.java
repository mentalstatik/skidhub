package dev.nova.client.screen.theme;

import dev.nova.client.config.NovaSettings;

public final class NovaTheme {
   private static final NovaTheme.State[] A;

   private NovaTheme() {
   }

   public static NovaTheme.State D() {
      return A(NovaSettings.getThemeIndex2());
   }

   public static NovaTheme.State A(int var0) {
      return A[Math.floorMod(var0, A.length)];
   }

   public static int E() {
      return A.length;
   }

   public static String B(int var0) {
      return A(var0).B;
   }

   public static String C(int var0) {
      return A(var0).N;
   }

   public static int A(String var0) {
      if (var0 == null) {
         return -1;
      }

      int var2 = 0;

      while (true) {
         NovaTheme.State[] var1 = A;
         if (var2 >= var1.length) {
            return -1;
         }

         NovaTheme.State[] var3 = A;
         NovaTheme.State var4 = var3[var2];
         String var5 = var4.B;
         boolean var6 = var5.equalsIgnoreCase(var0);
         if (var6) {
            return var2;
         }

         var2++;
      }
   }

   public static int A() {
      return NovaSettings.getThemeIndex2() == 4 ? A(0.0F) : D().Q;
   }

   public static int A(float var0) {
      if (NovaSettings.getThemeIndex2() == 4) {
         return A(((float)(System.currentTimeMillis() % 9000L) / 9000.0F + var0) % 1.0F, 0.66F, 1.0F);
      }

      NovaTheme.State var1 = D();
      return A(var1.Q, var1.D, Math.max(0.0F, Math.min(1.0F, var0)));
   }

   public static int B() {
      return A(D().E, A(), 0.42F);
   }

   public static int C() {
      return A(D().I, A(), 0.11F);
   }

   public static int F() {
      return A(A(), D().C, 0.1F);
   }

   public static int A(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      return Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var3) << 16
         | Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var3) << 8
         | Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var3);
   }

   private static int A(float var0, float var1, float var2) {
      float var3 = (var0 - (float)Math.floor(var0)) * 6.0F;
      double var8 = Math.floor(var3);
      float var4 = var3 - (int)var8;
      float var5 = var2 * (1.0F - var1);
      float var6 = var2 * (1.0F - var4 * var1);
      float var7 = var2 * (1.0F - (1.0F - var4) * var1);
      switch (Math.floorMod((int)var8, 6)) {
         case 0:
            var6 = var5;
            var5 = var7;
            break;
         case 1:
            float var12 = var2;
            var2 = var6;
            var6 = var5;
            var5 = var12;
            break;
         case 2:
            var6 = var7;
            float var13 = var2;
            var2 = var5;
            var5 = var13;
            break;
         case 3:
            float var11 = var2;
            var2 = var5;
            var5 = var6;
            var6 = var11;
            break;
         case 4:
            var6 = var2;
            var2 = var7;
      }

      int var10 = Math.round(var6 * 255.0F);
      return Math.round(var2 * 255.0F) << 16 | Math.round(var5 * 255.0F) << 8 | var10;
   }

   static {
      NovaTheme.State[] var1 = new NovaTheme.State[7];
      NovaTheme.State var0 = new NovaTheme.State(
         "Nova Purple",
         "Violet + electric blue",
         527125,
         593176,
         856864,
         1186347,
         527640,
         2370896,
         6123519,
         9126655,
         5209343,
         16251133,
         10989772,
         7700121,
         4449186,
         16735352,
         92
      );
      var1[0] = var0;
      NovaTheme.State var2 = new NovaTheme.State(
         "Amethyst Bloom",
         "Velvet plum + luminous lilac",
         1379617,
         1708073,
         2430773,
         3153987,
         1774122,
         6834048,
         13667071,
         11816447,
         15771391,
         16578303,
         13811420,
         9599389,
         6742204,
         16739729,
         96
      );
      var1[1] = var2;
      NovaTheme.State var3 = new NovaTheme.State(
         "Crimson Pulse",
         "Rose red + warm ember",
         1641236,
         2100503,
         2954528,
         3808296,
         2232345,
         7418439,
         16740748,
         16727917,
         16751447,
         16774904,
         14531010,
         10188160,
         6479279,
         16733556,
         96
      );
      var1[2] = var3;
      NovaTheme.State var4 = new NovaTheme.State(
         "Azure Drift",
         "Ocean blue + electric cyan",
         529698,
         662316,
         1058619,
         1454923,
         728624,
         2580610,
         6674431,
         2531327,
         4648191,
         16055551,
         11916516,
         7575466,
         5825207,
         16739202,
         90
      );
      var1[3] = var4;
      NovaTheme.State var5 = new NovaTheme.State(
         "Prism",
         "Living spectrum + midnight glass",
         856096,
         1119530,
         1646134,
         2238787,
         1185580,
         5200264,
         11897855,
         10121471,
         5105090,
         16447743,
         13026265,
         8749983,
         6152627,
         16737926,
         88
      );
      var1[4] = var5;
      NovaTheme.State var6 = new NovaTheme.State(
         "Emberfall",
         "Burnished copper + golden amber",
         1773577,
         2233356,
         3153941,
         4008474,
         2496526,
         7884845,
         16761707,
         15829547,
         16175983,
         16775404,
         14402727,
         10190946,
         7527850,
         16738904,
         94
      );
      var1[5] = var6;
      NovaTheme.State var7 = new NovaTheme.State(
         "Winterglass",
         "Arctic cyan + moonlit ice",
         594975,
         793129,
         1321275,
         1717577,
         926002,
         3630716,
         11006207,
         5360104,
         12973823,
         16121087,
         12442084,
         8035500,
         6938552,
         16740484,
         86
      );
      var1[6] = var7;
      A = var1;
   }

   public static final class State {
      public final String B;
      public final String N;
      public final int C;
      public final int A;
      public final int E;
      public final int I;
      public final int L;
      public final int F;
      public final int H;
      public final int Q;
      public final int D;
      public final int P;
      public final int J;
      public final int G;
      public final int O;
      public final int M;
      public final int K;

      private State(
         String var1,
         String var2,
         int var3,
         int var4,
         int var5,
         int var6,
         int var7,
         int var8,
         int var9,
         int var10,
         int var11,
         int var12,
         int var13,
         int var14,
         int var15,
         int var16,
         int var17
      ) {
         this.B = var1;
         this.N = var2;
         this.C = var3;
         this.A = var4;
         this.E = var5;
         this.I = var6;
         this.L = var7;
         this.F = var8;
         this.H = var9;
         this.Q = var10;
         this.D = var11;
         this.P = var12;
         this.J = var13;
         this.G = var14;
         this.O = var15;
         this.M = var16;
         this.K = var17;
      }
   }
}
