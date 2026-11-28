package su.catlean.model;

import su.catlean.api.addon.feature.AddonSetting;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/s3.txt]
public final class s3 {
   public static final int[] b;

   static {
      int[] aint = new int[AddonSetting.Kind.values().length];

      try {
         aint[AddonSetting.Kind.BOOLEAN.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[AddonSetting.Kind.INT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[AddonSetting.Kind.FLOAT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[AddonSetting.Kind.STRING.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[AddonSetting.Kind.ENUM.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      b = aint;
   }
}
