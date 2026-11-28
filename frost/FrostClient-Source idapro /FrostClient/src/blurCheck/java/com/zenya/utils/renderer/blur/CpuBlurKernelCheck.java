package com.zenya.utils.renderer.blur;

import java.util.Arrays;

/** Standalone regression checks; no game window or GPU is required. */
public final class CpuBlurKernelCheck {
    public static void main(String[] args) {
        for (int[] size : new int[][]{{1, 1}, {1, 9}, {9, 1}, {3, 2}, {320, 180}}) {
            byte[] constant = new byte[size[0] * size[1] * 4];
            for (int i = 0; i < constant.length; i += 4) {
                constant[i] = (byte) 220;
                constant[i + 1] = 83;
                constant[i + 2] = 17;
                constant[i + 3] = (byte) 255;
            }
            byte[] expected = constant.clone();
            CpuBlurKernel.blurRgba(constant, size[0], size[1], 2);
            require(Arrays.equals(expected, constant), "Constant RGBA color changed at an edge");
        }
        int width = 17;
        byte[] impulse = new byte[width * width * 4];
        for (int i = 3; i < impulse.length; i += 4) impulse[i] = (byte) 255;
        impulse[(8 * width + 8) * 4] = (byte) 255;
        CpuBlurKernel.blurRgba(impulse, width, width, 2);
        int peak = impulse[(8 * width + 8) * 4] & 255;
        require(peak > 0 && peak < 255, "Bright pixel was not blurred");
        require((impulse[(8 * width + 7) * 4] & 255) > 0, "Blur did not spread to neighbors");
        for (int y = 0; y < width; y++) for (int x = 0; x < width; x++) {
            int index = (y * width + x) * 4;
            require(impulse[index] == impulse[(y * width + width - 1 - x) * 4], "Horizontal symmetry lost");
            require(impulse[index] == impulse[((width - 1 - y) * width + x) * 4], "Vertical symmetry lost");
            require((impulse[index] & 255) <= peak, "Filter created a bright halo");
            require(impulse[index + 1] == 0 && impulse[index + 2] == 0, "Color channels leaked");
            require((impulse[index + 3] & 255) == 255, "Opaque image became transparent");
        }
        byte[] identity = {1, 2, 3, 4};
        CpuBlurKernel.blurRgba(identity, 1, 1, 0);
        require(Arrays.equals(identity, new byte[]{1, 2, 3, 4}), "Zero-radius blur changed pixels");
        boolean rejected = false;
        try { CpuBlurKernel.blurRgba(new byte[3], 1, 1, 2); }
        catch (IllegalArgumentException expected) { rejected = true; }
        require(rejected, "Malformed image was accepted");
        System.out.println("CPU blur: color, opacity, edges, symmetry, impulse and input checks passed.");
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
