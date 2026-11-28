package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.nanovg.NSVGImage;
import org.lwjgl.nanovg.NanoSVG;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.system.MemoryUtil;

public final class CategoryIconCache {

    private static final int ICON_SIZE;

    private static final Map<String, Integer> iconImages;

    private static boolean loaded;

    private CategoryIconCache() {
    }

    public static int get(Category category) {
        ensureLoaded();
        return iconImages.getOrDefault(category.getIconId(), -1);
    }

    private static void ensureLoaded() {
        if (!loaded) {
            loaded = true;
            for (Category category : Category.values()) {
                int imageId = loadSvg("assets/sixsevenclient/icons/" + category.getIconId() + ".svg");
                if (imageId > 0) {
                    iconImages.put(category.getIconId(), imageId);
                }
            }
        }
    }

    private static int loadSvg(String path) {
        long context = NanoVGRenderer.get().ctx();
        try (InputStream inputStream = CategoryIconCache.class.getClassLoader().getResourceAsStream(path)) {
            if (inputStream == null) {
                SixSevenClient.LOGGER.warn("Icon resource missing: {}", path);
                return -1;
            }
            String svg = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            svg = svg.replaceAll("#[0-9a-fA-F]{6}", "#ffffff").replaceAll("#[0-9a-fA-F]{3}\\b", "#fff").replace("currentColor", "#ffffff").replace("\"black\"", "\"white\"");
            ByteBuffer svgBytes = MemoryUtil.memUTF8(svg, true);
            ByteBuffer units = MemoryUtil.memASCII("px");
            NSVGImage svgImage = null;
            long rasterizer = 0L;
            ByteBuffer rasterBuffer = null;
            try {
                svgImage = NanoSVG.nsvgParse(svgBytes, units, 96.0F);
                if (svgImage == null) {
                    return -1;
                }
                rasterizer = NanoSVG.nsvgCreateRasterizer();
                float scale = 64.0F / Math.max(svgImage.width(), svgImage.height());
                rasterBuffer = MemoryUtil.memAlloc(16384);
                NanoSVG.nsvgRasterize(rasterizer, svgImage, 0.0F, 0.0F, scale, rasterBuffer, 64, 64, 256);
                return NanoVG.nvgCreateImageRGBA(context, 64, 64, 0, rasterBuffer);
            } finally {
                if (rasterBuffer != null) {
                    MemoryUtil.memFree(rasterBuffer);
                }
                if (rasterizer != 0L) {
                    NanoSVG.nsvgDeleteRasterizer(rasterizer);
                }
                if (svgImage != null) {
                    NanoSVG.nsvgDelete(svgImage);
                }
                MemoryUtil.memFree(svgBytes);
                MemoryUtil.memFree(units);
            }
        } catch (Exception exception) {
            SixSevenClient.LOGGER.error("Failed to rasterize icon {}", path, exception);
            return -1;
        }
    }

    static {
        ICON_SIZE = 64;
        iconImages = new HashMap<>();
    }
}
