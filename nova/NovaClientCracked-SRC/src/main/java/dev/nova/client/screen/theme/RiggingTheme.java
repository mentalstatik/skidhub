package dev.nova.client.screen.theme;

import dev.nova.client.core.CasinoRiggerClient;

public enum RiggingTheme {
CORE_DARK(
         "Nova Aurora",
         -1610612736,
         -200667104,
         -1474242049,
         -150268889,
         -2143590746,
         -300868300,
         1882941094,
         -525569,
         -5785905,
         -401860821,
         -199743676,
         -232506526,
         -803153409,
         -525569,
         -5785905
      ),
CARBON(
         "Amethyst Bloom",
         -1610612736,
         -199946975,
         -1464578561,
         -149286871,
         -2140649600,
         -299559115,
         1885882240,
         -198913,
         -2965796,
         -400879062,
         -198172605,
         -230021794,
         -793489921,
         -198913,
         -2965796
      ),
OBSIDIAN(
         "Crimson Pulse",
         -1610612736,
         -199685356,
         -1459667091,
         -148894441,
         -2140065209,
         -299035360,
         1886466631,
         -2312,
         -2246206,
         -400420839,
         -197518296,
         -228974284,
         -788578451,
         -2312,
         -2246206
      ),
CRIMSON(
         "Azure Drift",
         -1610612736,
         -200796894,
         -1473863681,
         -150332628,
         -2144903038,
         -300931269,
         1881628802,
         -721665,
         -4860700,
         -401924560,
         -199871669,
         -233355418,
         -802775041,
         -721665,
         -4860700
      ),
MIDNIGHT(
         "Prism",
         -1610612736,
         -200470496,
         -1466273537,
         -149875414,
         -2142283384,
         -300343754,
         1884248456,
         -329473,
         -3750951,
         -401467604,
         -199087805,
         -231394209,
         -795184897,
         -329473,
         -3750951
      ),
ROYAL(
         "Emberfall",
         -1610612736,
         -199553015,
         -1460565461,
         -148761588,
         -2139598803,
         -298835947,
         1886933037,
         -1812,
         -2374489,
         -400156658,
         -197318118,
         -228969190,
         -789476821,
         -1812,
         -2374489
      ),
EMERALD(
         "Winterglass",
         -1610612736,
         -200731617,
         -1471034904,
         -150201815,
         -2143852932,
         -300668613,
         1882678908,
         -656129,
         -4335132,
         -401727182,
         -199609015,
         -232501146,
         -799946264,
         -656129,
         -4335132
      );

   public final String K;
   public final int R;
   public final int O;
   public final int F;
   public final int I;
   public final int X;
   public final int L;
   public final int G;
   public final int N;
   public final int D;
   public final int T;
   public final int W;
   public final int J;
   public final int V;
   public final int B;
   public final int Q;

   RiggingTheme(
      String var3,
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
      int var17,
      int var18
   ) {
      this.K = var3;
      this.R = var4;
      this.O = var5;
      this.F = var6;
      this.I = var7;
      this.X = var8;
      this.L = var9;
      this.G = var10;
      this.N = var11;
      this.D = var12;
      this.T = var13;
      this.W = var14;
      this.J = var15;
      this.V = var16;
      this.B = var17;
      this.Q = var18;
   }

   public static RiggingTheme A(int var0) {
      RiggingTheme[] var1 = values();
      return var1[Math.floorMod(var0, var1.length)];
   }

   public static RiggingTheme B() {
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      int var1;
      if (var0 != null) {
         var1 = var0.á();
      } else {
         var1 = 0;
      }

      return A(var1);
   }

}
