package com.zenya.utils.renderer.blur;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.texture.NativeImage;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** One asynchronous readback/worker job at a time; never waits on the render thread. */
final class CpuBackdrop implements AutoCloseable {
    private final ExecutorService worker = Executors.newSingleThreadExecutor(task -> {
        Thread thread = new Thread(task, "Frost CPU backdrop");
        thread.setDaemon(true);
        thread.setPriority(Thread.MIN_PRIORITY);
        return thread;
    });
    private GpuBuffer readback;
    private ByteBuffer upload;
    private volatile Result completed;
    private volatile boolean busy;
    private volatile boolean failed;
    private boolean readbackPending;
    private boolean closed;
    private int generation;

    boolean isBusy() { return busy; }
    boolean hasFailed() { return failed; }

    void request(CommandEncoder encoder, GpuTexture source, int width, int height) {
        if (closed || busy || failed) return;
        int bytes = width * height * 4;
        if (readback == null || readback.size() != bytes) {
            if (readback != null) readback.close();
            readback = RenderSystem.getDevice().createBuffer(() -> "Frost small CPU blur readback",
                    GpuBuffer.USAGE_COPY_DST | GpuBuffer.USAGE_MAP_READ, bytes);
        }
        busy = true;
        readbackPending = true;
        int requestedGeneration = generation;
        try {
            encoder.copyTextureToBuffer(source, readback, 0L, () -> {
                // Minecraft invokes this after the GPU copy completes. Only the
                // byte copy touches the render thread; filtering uses the worker.
                readbackPending = false;
                if (closed) {
                    readback.close();
                    readback = null;
                    busy = false;
                    return;
                }
                if (requestedGeneration != generation) {
                    busy = false;
                    return;
                }
                try {
                    byte[] pixels = new byte[bytes];
                    try (GpuBuffer.MappedView view = RenderSystem.getDevice().createCommandEncoder()
                            .mapBuffer(readback, true, false)) {
                        view.data().get(pixels);
                    }
                    worker.execute(() -> {
                        try {
                            CpuBlurKernel.blurRgba(pixels, width, height,
                                    com.zenya.module.modules.client.GuiSettings.cpuBlurPasses());
                            completed = new Result(requestedGeneration, width, height, pixels);
                        } catch (RuntimeException error) {
                            failed = true;
                        } finally {
                            busy = false;
                        }
                    });
                } catch (RuntimeException error) {
                    failed = true;
                    busy = false;
                }
            }, 0);
        } catch (RuntimeException error) {
            readbackPending = false;
            busy = false;
            failed = true;
        }
    }

    boolean uploadCompleted(CommandEncoder encoder, GpuTexture destination, int width, int height) {
        Result result = completed;
        if (result == null) return false;
        completed = null;
        if (closed || result.generation != generation || result.width != width || result.height != height) return false;
        if (upload == null || upload.capacity() != result.pixels.length) {
            if (upload != null) MemoryUtil.memFree(upload);
            upload = MemoryUtil.memAlloc(result.pixels.length);
        }
        upload.clear();
        upload.put(result.pixels).flip();
        encoder.writeToTexture(destination, upload, NativeImage.Format.RGBA, 0, 0, 0, 0, width, height);
        return true;
    }

    void invalidate() {
        generation++;
        completed = null;
    }

    @Override public void close() {
        closed = true;
        invalidate();
        worker.shutdown();
        // An in-flight GPU transfer owns its buffer until its completion callback.
        if (!readbackPending && readback != null) {
            readback.close();
            readback = null;
        }
        if (upload != null) {
            MemoryUtil.memFree(upload);
            upload = null;
        }
    }

    private record Result(int generation, int width, int height, byte[] pixels) {}
}
