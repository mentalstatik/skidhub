package dev.sober.gui;

import java.nio.ByteBuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

final class CardTexture {
   private static int counter;
   private final Identifier id;

   private CardTexture(Identifier id) {
      this.id = id;
   }

   Identifier id() {
      return this.id;
   }

   static CardTexture fromPixels(ByteBuffer rgba, int size) {
      NativeImage image = new NativeImage(size, size, false);

      for (int y = 0; y < size; y++) {
         for (int x = 0; x < size; x++) {
            int i = (y * size + x) * 4;
            int r = rgba.get(i) & 255;
            int g = rgba.get(i + 1) & 255;
            int b = rgba.get(i + 2) & 255;
            int a = rgba.get(i + 3) & 255;
            image.setColorArgb(x, y, a << 24 | r << 16 | g << 8 | b);
         }
      }

      Identifier id = Identifier.of("sober", "spotify/cover_" + counter++);
      MinecraftClient.getInstance().getTextureManager().registerTexture(id, new NativeImageBackedTexture(() -> "sober spotify cover", image));
      return new CardTexture(id);
   }

   void release() {
      MinecraftClient.getInstance().getTextureManager().destroyTexture(this.id);
   }
}
