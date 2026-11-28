package com.nexonclient.gui;

import net.minecraft.client.gui.DrawContext;

public final class RoundedRectRenderer {
   private RoundedRectRenderer() {
   }

   public static void draw(DrawContext context, int x, int y, int width, int height, int radius, int color) {
      fillRounded(context, x, y, width, height, radius, color);
   }

   public static void fillRounded(DrawContext context, int x, int y, int width, int height, int radius, int color) {
      if (color != 0 && width > 0 && height > 0) {
         int r = Math.max(0, Math.min(radius, Math.min(width, height) / 2));
         if (r == 0) {
            context.fill(x, y, x + width, y + height, color);
         } else {
            for (int row = 0; row < height; row++) {
               int inset = cornerInset(row, height, r);
               int left = x + inset;
               int right = x + width - inset;
               if (right > left) {
                  context.fill(left, y + row, right, y + row + 1, color);
               }
            }
         }
      }
   }

   public static void strokeRounded(DrawContext context, int x, int y, int width, int height, int radius, int lineWidth, int borderColor, int bgColor) {
      if (bgColor != 0) {
         fillRounded(context, x + lineWidth, y + lineWidth, width - lineWidth * 2, height - lineWidth * 2, Math.max(0, radius - lineWidth), bgColor);
      }

      if (borderColor != 0 && lineWidth > 0) {
         drawRoundedOutline(context, x, y, width, height, radius, lineWidth, borderColor);
      }
   }

   public static void drawRoundedOutline(DrawContext context, int x, int y, int width, int height, int radius, int lineWidth, int color) {
      if (color != 0 && width > 0 && height > 0 && lineWidth > 0) {
         int r = Math.max(0, Math.min(radius, Math.min(width, height) / 2));
         int lw = Math.max(1, Math.min(lineWidth, Math.min(width, height) / 2));
         int innerRadius = Math.max(0, r - lw);
         int innerWidth = width - lw * 2;
         int innerHeight = height - lw * 2;

         for (int row = 0; row < height; row++) {
            int outerInset = cornerInset(row, height, r);
            int left = x + outerInset;
            int right = x + width - outerInset;
            if (right > left) {
               boolean hasInner = innerWidth > 0 && innerHeight > 0 && row >= lw && row < height - lw;
               if (hasInner) {
                  int innerInset = cornerInset(row - lw, innerHeight, innerRadius);
                  int innerLeft = x + lw + innerInset;
                  int innerRight = x + width - lw - innerInset;
                  if (innerLeft > left) {
                     context.fill(left, y + row, innerLeft, y + row + 1, color);
                  }

                  if (right > innerRight) {
                     context.fill(innerRight, y + row, right, y + row + 1, color);
                  }
               } else {
                  context.fill(left, y + row, right, y + row + 1, color);
               }
            }
         }
      }
   }

   public static void maskCorners(DrawContext context, int x, int y, int size, int radius, int color) {
      if (color != 0 && size > 0) {
         int r = Math.max(0, Math.min(radius, size / 2));
         if (r != 0) {
            for (int row = 0; row < r; row++) {
               int inset = cornerInset(row, size, r);
               context.fill(x, y + row, x + inset, y + row + 1, color);
               context.fill(x + size - inset, y + row, x + size, y + row + 1, color);
               context.fill(x, y + size - 1 - row, x + inset, y + size - row, color);
               context.fill(x + size - inset, y + size - 1 - row, x + size, y + size - row, color);
            }
         }
      }
   }

   private static int cornerInset(int row, int height, int r) {
      int distanceFromCenter;
      if (row < r) {
         distanceFromCenter = r - row;
      } else {
         if (row < height - r) {
            return 0;
         }

         distanceFromCenter = r - (height - 1 - row);
      }

      double dy = distanceFromCenter;
      double insideSq = (double)r * r - dy * dy;
      if (insideSq < 0.0) {
         insideSq = 0.0;
      }

      double xAtRow = Math.sqrt(insideSq);
      return (int)Math.round(r - xAtRow);
   }
}
