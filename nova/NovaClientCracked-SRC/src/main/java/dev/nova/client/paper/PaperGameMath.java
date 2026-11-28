package dev.nova.client.paper;

import java.util.random.RandomGenerator;

public final class PaperGameMath {
   private PaperGameMath() {
   }

   public static int[] A(RandomGenerator var0) {
      return A(var0, true);
   }

   public static int[] B(RandomGenerator var0) {
      return A(var0, false);
   }

   public static int[] C(RandomGenerator var0) {
      int var1 = var0.nextInt(1, 10);
      return new int[]{var1, var1};
   }

   public static boolean A(PaperGameClient.WinnerSide var0, int var1, int var2) {
      if (var1 >= 1 && var1 <= 9 && var2 >= 1 && var2 <= 9) {
         return switch (var0) {
            case HOST -> {
               if (var1 > var2) {
                  yield true;
               } else {
                  yield false;
               }
            }
            case VIEWER -> {
               if (var2 > var1) {
                  yield true;
               } else {
                  yield false;
               }
            }
            case TIE -> {
               if (var1 == var2) {
                  yield true;
               } else {
                  yield false;
               }
            }
            case NONE -> false;
            default -> {
               MatchException var3 = new MatchException(null, null);
               throw var3;
            }
         };
      } else {
         return false;
      }
   }

   private static int[] A(RandomGenerator var0, boolean var1) {
      int var3 = var0.nextInt(1, 10);

      int var2;
      do {
         var2 = var0.nextInt(1, 10);
      } while (var2 == var3);

      int var4 = Math.min(var3, var2);
      int var5 = Math.max(var3, var2);
      int[] var6;
      if (var1) {
         var6 = new int[]{var5, var4};
      } else {
         var6 = new int[]{var4, var5};
      }

      return var6;
   }

   public static int B(int[] var0, boolean[] var1, int[] var2) {
      int var3 = -1;
      int var4 = 0;

      for (int var5 = 0; var5 < 9; var5++) {
         boolean var7 = var1[var5];
         if (var7) {
            int var8 = var0[var5];
            int var10 = var2[var5];
            int var6 = var8 - var10;
            if (var6 > var4) {
               var3 = var5;
               var4 = var6;
            }
         }
      }

      if (var3 >= 0) {
         return var3;
      }

      int var11 = -1;

      for (int var12 = 0; var12 < 9; var12++) {
         int var9 = var2[var12];
         if (var9 == 0) {
            if (var11 >= 0) {
               return -1;
            }

            var11 = var12;
         }
      }

      return var11;
   }

   public static int A(int[] var0, boolean[] var1, int[] var2) {
      int var3 = -1;

      for (int var4 = 0; var4 < 9; var4++) {
         boolean var5 = var1[var4];
         if (var5) {
            int var6 = var2[var4];
            int var7 = var0[var4];
            if (var6 < var7) {
               if (var3 >= 0) {
                  return -1;
               }

               var3 = var4;
            }
         }
      }

      if (var3 < 0) {
         var3 = B(var0, var1, var2);
      }

      return var3;
   }

   public static int A(int var0, int var1, int var2) {
      if (var1 < 0 || var1 > 8 || var2 < 0 || var2 > 8 || var1 == var2) {
         return var0;
      } else if (var0 == var1) {
         return var2;
      } else {
         return var0 == var2 ? var1 : var0;
      }
   }

   public static void A(int[] var0, int var1, int var2) {
      if (var1 >= 0 && var1 <= 8 && var2 >= 0 && var2 <= 8) {
         int var3 = -1;

         for (int var4 = 0; var4 < 9; var4++) {
            int var5 = var0[var4];
            if (var5 == var1) {
               var3 = var4;
               break;
            }
         }

         if (var3 >= 0 && var3 != var2) {
            int var6 = var0[var2];
            var0[var2] = var1;
            var0[var3] = var6;
         }
      }
   }

   public static int A(int var0) {
      int var1;
      if (var0 >= 1 && var0 <= 9) {
         var1 = var0 - 1;
      } else {
         var1 = -1;
      }

      return var1;
   }

   public static int A(int[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 <= 8) {
         int var2 = 0;

         while (true) {
            int var4 = Math.min(9, var0.length);
            if (var2 >= var4) {
               return -1;
            }

            int var3 = var0[var2];
            if (var3 == var1) {
               return var2;
            }

            var2++;
         }
      } else {
         return -1;
      }
   }

   public static int B(int var0, int var1) {
      if (var0 >= 0 && var0 <= 8) {
         if (var1 < 0 || var1 > 8) {
            var1 = var0;
         }

         return var1;
      } else {
         return -1;
      }
   }

   public static boolean A(boolean var0, boolean var1) {
      boolean var2;
      if (!var0 && var1) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public static boolean A(boolean var0, boolean var1, boolean var2, boolean var3, int var4, int var5) {
      boolean var6;
      if (var0 || var1 || !var2 && var3 && var5 <= var4) {
         var6 = false;
      } else {
         var6 = true;
      }

      return var6;
   }

   public static int A(int[] var0, int[] var1, boolean[] var2) {
      long var4 = 0L;

      for (int var6 = 0; var6 < var0.length; var6++) {
         int var12 = var0[var6];
         int var7 = var12;
         int var3 = var7;
         int var21 = Math.max(0, var3);
         long var13 = var4 + var21;
         var4 = var13;
      }

      long var22 = 0L;
      int var24 = -1;
      int var25 = -1;
      int var8 = 0;
      int var9 = Math.min(var1.length, var2.length);

      for (int var10 = 0; var10 < var9; var10++) {
         boolean var15 = var2[var10];
         if (var15) {
            int var19 = var1[var10];
            int var11 = Math.max(0, var19);
            long var16 = var22 + var11;
            var22 = var16;
            int var18;
            if (var10 < var0.length) {
               int var20 = var0[var10];
               var18 = Math.max(0, var20);
            } else {
               var18 = 0;
            }

            if (var24 < 0 && var11 > var18) {
               var24 = var10;
            }

            if (var11 > var8) {
               var25 = var10;
               var8 = var11;
            }
         }
      }

      if (var22 <= var4) {
         return -1;
      }

      if (var24 < 0) {
         var24 = var25;
      }

      return var24;
   }

   public static boolean A(int var0, boolean var1) {
      boolean var2;
      if (var0 > 1 && var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static int A(int var0, int var1) {
      return Math.max(0, var0 - Math.max(0, var1));
   }

   public static boolean A(long var0, long var2, int var4) {
      boolean var5;
      if (var4 >= 0 && var2 > var0 + var4) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public static int A(boolean[] var0, boolean[] var1, int var2) {
      int var4 = Math.min(var0.length, 36);
      int var3 = 9;

      while (true) {
         if (var3 >= var4) {
            int var10 = 0;

            while (true) {
               int var9 = Math.min(var4, 9);
               if (var10 >= var9) {
                  return -1;
               }

               if (var10 != var2) {
                  boolean var7 = var0[var10];
                  if (var7) {
                     if (var10 >= var1.length) {
                        break;
                     }

                     boolean var8 = var1[var10];
                     if (!var8) {
                        break;
                     }
                  }
               }

               var10++;
            }

            return var10;
         }

         if (var3 != var2) {
            boolean var5 = var0[var3];
            if (var5) {
               if (var3 >= var1.length) {
                  break;
               }

               boolean var6 = var1[var3];
               if (!var6) {
                  break;
               }
            }
         }

         var3++;
      }

      return var3;
   }

   public static int A(int var0, int var1, boolean var2, boolean var3) {
      if (var0 >= 0 && var1 >= 0 && var1 <= 1) {
         if ((var1 != 0 || !var2) && (var1 != 1 || !var3)) {
            var1 = -1;
         }

         return var1;
      } else {
         return -1;
      }
   }

   public static int A(String var0) {
      if (var0 == null) {
         return -1;
      }

      String var1 = var0.stripLeading();
      if (var1.isEmpty()) {
         return -1;
      }

      char var2 = var1.charAt(0);
      if (var1.length() > 1 && Character.isDigit(var1.charAt(1))) {
         return -1;
      }

      int var3;
      if (var2 >= '1' && var2 <= '9') {
         var3 = var2 - '1';
      } else {
         var3 = -1;
      }

      return var3;
   }

   public static String A(String var0, int var1) {
      if (var1 < 1 || var1 > 9) {
         return var0;
      }

      if (var0 != null && !var0.isEmpty()) {
         int var2 = 0;

         while (true) {
            int var6 = var0.length();
            if (var2 >= var6) {
               break;
            }

            char var4 = var0.charAt(var2);
            boolean var5 = Character.isWhitespace(var4);
            if (!var5) {
               break;
            }

            var2++;
         }

         if (var2 >= var0.length()) {
            return String.valueOf(var1);
         }

         char var3 = var0.charAt(var2);
         return var3 >= '1' && var3 <= '9' && (var2 + 1 >= var0.length() || !Character.isDigit(var0.charAt(var2 + 1)))
            ? var0.substring(0, var2) + var1 + var0.substring(var2 + 1)
            : String.valueOf(var1);
      } else {
         return String.valueOf(var1);
      }
   }

   public static boolean A(boolean var0, boolean var1, boolean var2, boolean var3, int var4, int var5, int var6) {
      if (var5 >= 1 && var6 >= 1 && (!var0 || !var1) && (!var2 || !var3)) {
         if (var4 != 0) {
            var0 = var1;
         }

         return var0;
      } else {
         return true;
      }
   }

   public static int A(boolean var0, int var1, boolean var2, boolean var3) {
      if (!var0) {
         return 3;
      }

      int var4;
      if (!var2 && !var3) {
         var4 = 1 << var1;
      } else {
         var4 = 0;
      }

      return var4;
   }

   public static boolean A(long var0, long var2, int var4, int var5, int var6, int var7, long var8, long var10) {
      boolean var12;
      if (var2 == var0 && var5 == var4 && var7 == var6 && var10 >= var8) {
         var12 = true;
      } else {
         var12 = false;
      }

      return var12;
   }
}
