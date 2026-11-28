package dev.larp.addon.noise;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;

public final class DensityParser {
   private final NoiseRegistry nr;
   private final Map<String, DensityFunction> rc;
   private final boolean ip;

   public DensityParser(NoiseRegistry var1, boolean var2) {
      HashMap var4 = new HashMap();
      this.rc = var4;
      this.nr = var1;
      this.ip = var2;
   }

   public DensityFunction reference(String var1) {
      DensityFunction var12 = this.rc.get(var1);
      if (var12 != null) {
         return var12;
      } else {
         String var24;
         if (var1.startsWith("minecraft:")) {
            var24 = var1.substring(10);
         } else {
            var24 = var1;
         }

         JsonObject var31 = NoiseRegistry.loadJson("worldgen/density_function/" + var24 + ".json");
         DensityFunction var19 = this.parse(var31);
         this.rc.put(var1, var19);
         return var19;
      }
   }

   public DensityFunction parse(JsonElement var1) {
      if (var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber()) {
         double value = var1.getAsDouble();
         return (var2x, var3x, var4x) -> value;
      } else if (var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isString()) {
         String var469 = var1.getAsString();
         return this.reference(var469);
      } else {
         JsonObject var43 = var1.getAsJsonObject();
         String var46 = var43.get("type").getAsString();
         String var266;
         if (var46.startsWith("minecraft:")) {
            var266 = var46.substring(10);
         } else {
            var266 = var46;
         }

         switch (var266) {
            case "flat_cache":
            case "cache_2d":
            case "cache_once":
            case "cache_all_in_cell":
            case "blend_density":
               JsonElement var310 = var43.get("argument");
               return this.parse(var310);
            case "interpolated":
               JsonElement var351 = var43.get("argument");
               DensityFunction var148 = this.parse(var351);
               if (this.ip) {
                  return DensityFunctions.interpolated(var148);
               }

               return var148;
            case "blend_alpha":
               return (var0, var1x, var2x) -> 1.0;
            case "blend_offset":
               return (var0, var1x, var2x) -> 0.0;
            case "constant":
               double constant = var43.get("argument").getAsDouble();
               return (var2x, var3x, var4x) -> constant;
            case "add":
               JsonElement var360 = var43.get("argument1");
               DensityFunction var776 = this.parse(var360);
               JsonElement var571 = var43.get("argument2");
               return DensityFunctions.add(var776, this.parse(var571));
            case "mul":
               JsonElement var364 = var43.get("argument1");
               DensityFunction var775 = this.parse(var364);
               JsonElement var576 = var43.get("argument2");
               return DensityFunctions.mul(var775, this.parse(var576));
            case "min":
               JsonElement var330 = var43.get("argument1");
               DensityFunction var774 = this.parse(var330);
               JsonElement var542 = var43.get("argument2");
               return DensityFunctions.min(var774, this.parse(var542));
            case "max":
               JsonElement var368 = var43.get("argument1");
               DensityFunction var773 = this.parse(var368);
               JsonElement var581 = var43.get("argument2");
               return DensityFunctions.max(var773, this.parse(var581));
            case "abs":
               JsonElement var318 = var43.get("argument");
               return DensityFunctions.abs(this.parse(var318));
            case "square":
               JsonElement var306 = var43.get("argument");
               return DensityFunctions.square(this.parse(var306));
            case "cube":
               JsonElement var304 = var43.get("argument");
               return DensityFunctions.cube(this.parse(var304));
            case "half_negative":
               JsonElement var278 = var43.get("argument");
               return DensityFunctions.halfNegative(this.parse(var278));
            case "quarter_negative":
               JsonElement var290 = var43.get("argument");
               return DensityFunctions.quarterNegative(this.parse(var290));
            case "squeeze":
               JsonElement var308 = var43.get("argument");
               return DensityFunctions.squeeze(this.parse(var308));
            case "invert":
               JsonElement var325 = var43.get("argument");
               DensityFunction inverted = this.parse(var325);
               return (var1x, var2x, var3x) -> {
                  double var12x = inverted.compute(var1x, var2x, var3x);
                  return 1.0 / var12x;
               };
            case "find_top_surface":
               JsonElement var342 = var43.get("density");
               DensityFunction var136 = this.parse(var342);
               JsonElement var344 = var43.get("upper_bound");
               DensityFunction var772 = this.parse(var344);
               int var141 = var43.get("lower_bound").getAsInt();
               int cellHeight = var43.get("cell_height").getAsInt();
               return (var4x, var5, var6) -> {
                  int var20x = (int)Math.floor(var772.compute(var4x, var5, var6) / cellHeight) * cellHeight;
                  if (var20x <= var141) {
                     return var141;
                  } else {
                     for (int var12x = var20x; var12x >= var141; var12x -= cellHeight) {
                        if (var136.compute(var4x, var12x, var6) > 0.0) {
                           return var12x;
                        }
                     }

                     return var141;
                  }
               };
            case "clamp":
               JsonElement var312 = var43.get("input");
               return DensityFunctions.clampF(this.parse(var312), var43.get("min").getAsDouble(), var43.get("max").getAsDouble());
            case "y_clamped_gradient":
               return DensityFunctions.yClampedGradient(
                  var43.get("from_y").getAsInt(), var43.get("to_y").getAsInt(), var43.get("from_value").getAsDouble(), var43.get("to_value").getAsDouble()
               );
            case "range_choice":
               JsonElement var336 = var43.get("input");
               DensityFunction var771 = this.parse(var336);
               double var777 = var43.get("min_inclusive").getAsDouble();
               double var778 = var43.get("max_exclusive").getAsDouble();
               JsonElement var728 = var43.get("when_in_range");
               DensityFunction var779 = this.parse(var728);
               JsonElement var744 = var43.get("when_out_of_range");
               return DensityFunctions.rangeChoice(var771, var777, var778, var779, this.parse(var744));
            case "noise":
               return DensityFunctions.noise(
                  this.nr.get(var43.get("noise").getAsString()), var43.get("xz_scale").getAsDouble(), var43.get("y_scale").getAsDouble()
               );
            case "shifted_noise":
               NoiseBlend var10000 = this.nr.get(var43.get("noise").getAsString());
               double var10001 = var43.get("xz_scale").getAsDouble();
               double var10002 = var43.get("y_scale").getAsDouble();
               JsonElement var721 = var43.get("shift_x");
               DensityFunction var10003 = this.parse(var721);
               JsonElement var733 = var43.get("shift_y");
               DensityFunction var10004 = this.parse(var733);
               JsonElement var748 = var43.get("shift_z");
               return DensityFunctions.shiftedNoise(var10000, var10001, var10002, var10003, var10004, this.parse(var748));
            case "y":
               return (var0, var1x, var2x) -> var1x;
            case "zero":
               return (var0, var1x, var2x) -> 0.0;
            case "shift_a":
               return DensityFunctions.shiftA(this.nr.get(var43.get("argument").getAsString()));
            case "shift_b":
               return DensityFunctions.shiftB(this.nr.get(var43.get("argument").getAsString()));
            case "shift":
               return DensityFunctions.shift(this.nr.get(var43.get("argument").getAsString()));
            case "weird_scaled_sampler":
               JsonElement var320 = var43.get("input");
               return DensityFunctions.weirdScaled(
                  this.parse(var320), this.nr.get(var43.get("noise").getAsString()), var43.get("rarity_value_mapper").getAsString().equals("type_1")
               );
            case "old_blended_noise":
               Xoroshiro var486 = this.nr.sourceFor("minecraft:terrain");
               double var626 = var43.get("xz_scale").getAsDouble();
               double var712 = var43.get("y_scale").getAsDouble();
               double var739 = var43.get("xz_factor").getAsDouble();
               double var759 = var43.get("y_factor").getAsDouble();
               double var766 = var43.get("smear_scale_multiplier").getAsDouble();
               BlendedNoise blended = new BlendedNoise(var486, var626, var712, var739, var759, var766);
               return (var1x, var2x, var3x) -> {
                  double var10x = var1x;
                  double var12x = var2x;
                  double var14x = var3x;
                  return blended.sample(var10x, var12x, var14x);
               };
            case "spline":
               JsonElement var334 = var43.get("spline");
               FloatDensity splineFn = this.ps(var334);
               return (var1x, var2x, var3x) -> splineFn.compute(var1x, var2x, var3x);
            default:
               String var513 = "unknown: " + var266;
               throw new UnsupportedOperationException(var513);
         }
      }
   }

   private FloatDensity ps(JsonElement var1) {
      if (var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber()) {
         float var62 = (float)var1.getAsDouble();
         return new ConstantDensity(var62);
      } else {
         JsonObject var24 = var1.getAsJsonObject();
         JsonElement var49 = var24.get("coordinate");
         DensityFunction var26 = this.parse(var49);
         JsonArray var28 = var24.getAsJsonArray("points");
         int var30 = var28.size();
         float[] var32 = new float[var30];
         float[] var34 = new float[var30];
         FloatDensity[] var36 = new FloatDensity[var30];

         for (int var14 = 0; var14 < var30; var14++) {
            JsonObject var42 = var28.get(var14).getAsJsonObject();
            var32[var14] = (float)var42.get("location").getAsDouble();
            float var75;
            if (var42.has("derivative")) {
               var75 = (float)var42.get("derivative").getAsDouble();
            } else {
               var75 = 0.0F;
            }

            var34[var14] = var75;
            JsonElement var46 = var42.get("value");
            Object var87;
            if (var46.isJsonPrimitive() && var46.getAsJsonPrimitive().isNumber()) {
               float var114 = (float)var46.getAsDouble();
               var87 = new ConstantDensity(var114);
            } else {
               JsonElement var101;
               if (var46.isJsonObject() && var46.getAsJsonObject().has("spline")) {
                  var101 = var46.getAsJsonObject().get("spline");
               } else {
                  var101 = var46;
               }

               var87 = this.ps(var101);
            }

            var36[var14] = (FloatDensity)var87;
         }

         return new SplineDensity(var26, var32, var36, var34);
      }
   }

   public DensityFunction routerEntry(String var1) {
      JsonObject var14 = NoiseRegistry.loadJson("worldgen/noise_settings/overworld.json").getAsJsonObject("noise_router");
      if (!var14.has(var1)) {
         String var26 = "no entry: " + var1;
         throw new IllegalArgumentException(var26);
      } else {
         JsonElement var24 = var14.get(var1);
         return this.parse(var24);
      }
   }

   public DensityFunction finalDensity() {
      return this.routerEntry("final_density");
   }
}
