package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;

public final class CustomGlintTextures {

    private static final Identifier[] glintTextureIds;

    private static final NativeImage[] originalImages;

    private static final NativeImage[] scratchImages;

    private static final GpuTexture[] uploadedTextures;

    private static final Map<String, NativeImage> customImageCache;

    private static boolean originalsLoaded;

    private static boolean overrideActive;

    private static String activeVariantKey;

    private CustomGlintTextures() {
    }

    public static void tick() {
        CustomGlint customGlint = SixSevenClient.modules() == null ? null : SixSevenClient.modules().customGlint;
        if (customGlint != null) {
            if (customGlint.isActive()) {
                if (customGlint.usesTexture()) {
                    applyTexture(customGlint.textureName(), customGlint.strengthUnit());
                } else {
                    applyTint(customGlint.glintColor());
                }
            } else if (overrideActive) {
                restore();
            }
        }
    }

    private static void ensureLoaded() {
        if (!originalsLoaded) {
            originalsLoaded = true;
            MinecraftClient client = MinecraftClient.getInstance();
            for (int index = 0; index < glintTextureIds.length; index++) {
                Optional optional = client.getResourceManager().getResource(glintTextureIds[index]);
                if (!optional.isEmpty()) {
                    try (InputStream inputStream = ((Resource) optional.get()).getInputStream()) {
                        originalImages[index] = NativeImage.read(inputStream);
                    } catch (Exception exception) {
                        originalImages[index] = null;
                    }
                }
            }
        }
    }

    private static void applyTint(int tintColor) {
        ensureLoaded();
        upload("tint:" + tintColor, layerIndex -> tintInto(layerIndex, originalImages[layerIndex], tintColor));
    }

    private static void applyTexture(String textureName, float strength) {
        ensureLoaded();
        NativeImage customImage = loadCustom(textureName);
        if (customImage != null) {
            int strengthByte = Math.round(strength * 255.0F);
            upload("tex:" + textureName + ":" + strengthByte, layerIndex -> sampleInto(layerIndex, customImage, strength));
        }
    }

    private static void upload(String variantKey, TextureLayerBuilder textureLayerBuilder) {
        TextureManager textureManager = MinecraftClient.getInstance().getTextureManager();
        boolean needsRefresh = false;
        for (int layerIndex = 0; layerIndex < glintTextureIds.length; layerIndex++) {
            AbstractTexture texture = textureManager.getTexture(glintTextureIds[layerIndex]);
            if (texture != null && texture.getGlTexture() != uploadedTextures[layerIndex]) {
                needsRefresh = true;
            }
        }
        if (!overrideActive || !variantKey.equals(activeVariantKey) || needsRefresh) {
            for (int layerIndex = 0; layerIndex < glintTextureIds.length; layerIndex++) {
                if (originalImages[layerIndex] != null) {
                    AbstractTexture texture = textureManager.getTexture(glintTextureIds[layerIndex]);
                    GpuTexture gpuTexture = texture == null ? null : texture.getGlTexture();
                    if (gpuTexture != null) {
                        NativeImage builtImage = textureLayerBuilder.build(layerIndex);
                        if (builtImage != null) {
                            RenderSystem.getDevice().createCommandEncoder().writeToTexture(gpuTexture, builtImage);
                            uploadedTextures[layerIndex] = gpuTexture;
                        }
                    }
                }
            }
            overrideActive = true;
            activeVariantKey = variantKey;
        }
    }

    private static void restore() {
        TextureManager textureManager = MinecraftClient.getInstance().getTextureManager();
        for (int layerIndex = 0; layerIndex < glintTextureIds.length; layerIndex++) {
            NativeImage original = originalImages[layerIndex];
            if (original != null) {
                AbstractTexture texture = textureManager.getTexture(glintTextureIds[layerIndex]);
                GpuTexture gpuTexture = texture == null ? null : texture.getGlTexture();
                if (gpuTexture != null) {
                    RenderSystem.getDevice().createCommandEncoder().writeToTexture(gpuTexture, original);
                    uploadedTextures[layerIndex] = gpuTexture;
                }
            }
        }
        overrideActive = false;
        activeVariantKey = null;
    }

    private static NativeImage tintInto(int layerIndex, NativeImage source, int tintColor) {
        int width = source.getWidth();
        int height = source.getHeight();
        NativeImage scratch = ensureScratch(layerIndex, width, height);
        int red = ColorHelper.getRed(tintColor);
        int green = ColorHelper.getGreen(tintColor);
        int blue = ColorHelper.getBlue(tintColor);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int argb = source.getColorArgb(x, y);
                int intensity = Math.max(ColorHelper.getRed(argb), Math.max(ColorHelper.getGreen(argb), ColorHelper.getBlue(argb)));
                scratch.setColorArgb(x, y, ColorHelper.getArgb(ColorHelper.getAlpha(argb), red * intensity / 255, green * intensity / 255, blue * intensity / 255));
            }
        }
        return scratch;
    }

    private static NativeImage sampleInto(int layerIndex, NativeImage source, float strength) {
        int targetWidth = originalImages[layerIndex].getWidth();
        int targetHeight = originalImages[layerIndex].getHeight();
        int sourceWidth = source.getWidth();
        int sourceHeight = source.getHeight();
        NativeImage scratch = ensureScratch(layerIndex, targetWidth, targetHeight);
        for (int y = 0; y < targetHeight; y++) {
            float sampleY = (y + 0.5F) * sourceHeight / targetHeight - 0.5F;
            for (int x = 0; x < targetWidth; x++) {
                float sampleX = (x + 0.5F) * sourceWidth / targetWidth - 0.5F;
                int argb = bilinearWrapped(source, sampleX, sampleY, sourceWidth, sourceHeight);
                int red = Math.round(ColorHelper.getRed(argb) * strength);
                int green = Math.round(ColorHelper.getGreen(argb) * strength);
                int blue = Math.round(ColorHelper.getBlue(argb) * strength);
                scratch.setColorArgb(x, y, ColorHelper.getArgb(ColorHelper.getAlpha(argb), red, green, blue));
            }
        }
        return scratch;
    }

    private static NativeImage ensureScratch(int layerIndex, int width, int height) {
        NativeImage scratch = scratchImages[layerIndex];
        if (scratch == null || scratch.getWidth() != width || scratch.getHeight() != height) {
            if (scratch != null) {
                scratch.close();
            }
            scratch = new NativeImage(width, height, false);
            scratchImages[layerIndex] = scratch;
        }
        return scratch;
    }

    private static int bilinearWrapped(NativeImage image, float x, float y, int width, int height) {
        int x0 = Math.floorMod((int) Math.floor(x), width);
        int y0 = Math.floorMod((int) Math.floor(y), height);
        int x1 = (x0 + 1) % width;
        int y1 = (y0 + 1) % height;
        float fracX = x - (float) Math.floor(x);
        float fracY = y - (float) Math.floor(y);
        int topLeft = image.getColorArgb(x0, y0);
        int topRight = image.getColorArgb(x1, y0);
        int bottomLeft = image.getColorArgb(x0, y1);
        int bottomRight = image.getColorArgb(x1, y1);
        int alpha = mix(ColorHelper.getAlpha(topLeft), ColorHelper.getAlpha(topRight), ColorHelper.getAlpha(bottomLeft), ColorHelper.getAlpha(bottomRight), fracX, fracY);
        int red = mix(ColorHelper.getRed(topLeft), ColorHelper.getRed(topRight), ColorHelper.getRed(bottomLeft), ColorHelper.getRed(bottomRight), fracX, fracY);
        int green = mix(ColorHelper.getGreen(topLeft), ColorHelper.getGreen(topRight), ColorHelper.getGreen(bottomLeft), ColorHelper.getGreen(bottomRight), fracX, fracY);
        int blue = mix(ColorHelper.getBlue(topLeft), ColorHelper.getBlue(topRight), ColorHelper.getBlue(bottomLeft), ColorHelper.getBlue(bottomRight), fracX, fracY);
        return ColorHelper.getArgb(alpha, red, green, blue);
    }

    private static int mix(int a, int b, int c, int d, float lerpX, float lerpY) {
        float top = a + (b - a) * lerpX;
        float bottom = c + (d - c) * lerpX;
        return Math.round(top + (bottom - top) * lerpY);
    }

    private static NativeImage loadCustom(String textureName) {
        if (customImageCache.containsKey(textureName)) {
            return customImageCache.get(textureName);
        }
        NativeImage image = null;
        Identifier id = Identifier.of("sixsevenclient", "textures/misc/glints/" + textureName + ".png");
        Optional resource = MinecraftClient.getInstance().getResourceManager().getResource(id);
        if (resource.isPresent()) {
            try (InputStream inputStream = ((Resource) resource.get()).getInputStream()) {
                image = NativeImage.read(inputStream);
            } catch (Exception exception) {
                image = null;
            }
        }
        customImageCache.put(textureName, image);
        return image;
    }

    static {
        glintTextureIds = new Identifier[] { ItemRenderer.ITEM_ENCHANTMENT_GLINT, ItemRenderer.ENTITY_ENCHANTMENT_GLINT };
        originalImages = new NativeImage[glintTextureIds.length];
        scratchImages = new NativeImage[glintTextureIds.length];
        uploadedTextures = new GpuTexture[glintTextureIds.length];
        customImageCache = new HashMap<>();
    }
}
