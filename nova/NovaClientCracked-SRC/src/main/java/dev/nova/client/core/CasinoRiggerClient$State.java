package dev.nova.client.core;

import dev.nova.client.module.rigging.DispenserRoles;

class CasinoRiggerClient$State {
   public static final int[] A = new int[DispenserRoles.RigSide.values().length];

   static {
      try {
         A[DispenserRoles.RigSide.FIRST.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         A[DispenserRoles.RigSide.SECOND.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         A[DispenserRoles.RigSide.MIDDLE.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
