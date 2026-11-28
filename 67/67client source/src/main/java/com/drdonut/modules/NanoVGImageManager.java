package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.system.MemoryUtil;

public final class NanoVGImageManager {

    private static final Map<Identifier, Integer> resourceImages;

    private static final Map<Integer, Integer> glTextureImages;

    private static int cachedFileImage;

    private static int cachedFileVersion;

    private static Path cachedFilePath;

    private NanoVGImageManager() {
    }

    public static int fromResource(Identifier id) {
        return resourceImages.computeIfAbsent(id, NanoVGImageManager::loadResource);
    }

    private static int loadResource(Identifier id) {
        long vg = NanoVGRenderer.get().ctx();
        Optional resourceOptional = MinecraftClient.getInstance().getResourceManager().getResource(id);
        if (resourceOptional.isEmpty()) {
            return -1;
        }
        try (InputStream inputStream = ((Resource) resourceOptional.get()).getInputStream()) {
            byte[] bytes = inputStream.readAllBytes();
            ByteBuffer buffer = MemoryUtil.memAlloc(bytes.length);
            try {
                buffer.put(bytes).flip();
                return NanoVG.nvgCreateImageMem(vg, 32, buffer);
            } finally {
                MemoryUtil.memFree(buffer);
            }
        } catch (Exception exception) {
            SixSevenClient.LOGGER.warn("Failed to load image {}", id, exception);
            return -1;
        }
    }

    public static int fromFile(Path path, int version) {
        if (version == cachedFileVersion && path.equals(cachedFilePath)) {
            return cachedFileImage;
        }
        long vg = NanoVGRenderer.get().ctx();
        if (cachedFileImage > 0) {
            NanoVG.nvgDeleteImage(vg, cachedFileImage);
            cachedFileImage = -1;
        }
        cachedFileVersion = version;
        cachedFilePath = path;
        try {
            byte[] bytes = Files.readAllBytes(path);
            ByteBuffer buffer = MemoryUtil.memAlloc(bytes.length);
            try {
                buffer.put(bytes).flip();
                cachedFileImage = NanoVG.nvgCreateImageMem(vg, 0, buffer);
            } finally {
                MemoryUtil.memFree(buffer);
            }
        } catch (Exception loadFailure) {
            cachedFileImage = -1;
        }
        return cachedFileImage;
    }

    public static int wrapGlTexture(Identifier id, int width, int height) {
        AbstractTexture texture = MinecraftClient.getInstance().getTextureManager().getTexture(id);
        if (texture != null && texture.getGlTexture() instanceof GlTexture glTexture) {
            int glId = glTexture.getGlId();
            return glTextureImages.computeIfAbsent(glId, glTextureId -> NanoVGGL3.nvglCreateImageFromHandle(NanoVGRenderer.get().ctx(), glTextureId, width, height, 65536));
        } else {
            return -1;
        }
    }

    public static int createDynamic(int width, int height) {
        long vg = NanoVGRenderer.get().ctx();
        ByteBuffer pixels = MemoryUtil.memCalloc(width * height * 4);
        try {
            return NanoVG.nvgCreateImageRGBA(vg, width, height, 32, pixels);
        } finally {
            MemoryUtil.memFree(pixels);
        }
    }

    public static void updateDynamic(int image, ByteBuffer pixels) {
        if (image > 0) {
            NanoVG.nvgUpdateImage(NanoVGRenderer.get().ctx(), image, pixels);
        }
    }

    public static void deleteImage(int image) {
        if (image > 0) {
            NanoVG.nvgDeleteImage(NanoVGRenderer.get().ctx(), image);
        }
    }

    public static void drawSubImage(NanoVGRenderer nanoVGRenderer, int imageId, float imageWidth, float imageHeight, float srcX, float srcY, float srcWidth, float srcHeight, float destX, float destY, float destWidth, float destHeight, float alpha) {
        if (imageId > 0) {
            float scaleX = destWidth / (srcWidth - srcX);
            float scaleY = destHeight / (srcHeight - srcY);
            nanoVGRenderer.imagePattern(imageId, destX - srcX * scaleX, destY - srcY * scaleY, imageWidth * scaleX, imageHeight * scaleY, destX, destY, destWidth, destHeight, alpha);
        }
    }

    static {
        resourceImages = new HashMap<>();
        glTextureImages = new HashMap<>();
        cachedFileImage = -1;
        cachedFileVersion = -1;
    }
}
