package com.zenya.utils.renderer.blur;

/** Linear-time separable box filter. Runs only on the small CPU backdrop. */
public final class CpuBlurKernel {
    private CpuBlurKernel() {}

    public static void blurRgba(byte[] pixels, int width, int height, int radius) {
        if (width <= 0 || height <= 0 || pixels.length != (long) width * height * 4 || radius < 0 || radius > 16) {
            throw new IllegalArgumentException("Invalid blur image or radius");
        }
        if (radius == 0) return;
        byte[] scratch = new byte[pixels.length];
        // Two box passes give a soft falloff without a large convolution kernel.
        for (int pass = 0; pass < 2; pass++) {
            filter(pixels, scratch, width, height, radius, true);
            filter(scratch, pixels, width, height, radius, false);
        }
    }

    private static void filter(byte[] source, byte[] target, int width, int height, int radius, boolean horizontal) {
        int lines = horizontal ? height : width;
        int length = horizontal ? width : height;
        int stride = horizontal ? 4 : width * 4;
        int divisor = radius * 2 + 1;
        for (int line = 0; line < lines; line++) {
            int start = horizontal ? line * width * 4 : line * 4;
            for (int channel = 0; channel < 4; channel++) {
                int sum = 0;
                for (int k = -radius; k <= radius; k++) {
                    sum += source[start + Math.max(0, Math.min(length - 1, k)) * stride + channel] & 255;
                }
                for (int position = 0; position < length; position++) {
                    target[start + position * stride + channel] = (byte) ((sum + divisor / 2) / divisor);
                    int leaving = Math.max(0, position - radius);
                    int entering = Math.min(length - 1, position + radius + 1);
                    sum += (source[start + entering * stride + channel] & 255)
                            - (source[start + leaving * stride + channel] & 255);
                }
            }
        }
    }
}
