package com.drdonut.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;

public final class WorldScreenProjection {

    private static final Matrix4f viewProjectionMatrix = new Matrix4f();

    private static final Matrix4f viewMatrix = new Matrix4f();

    private static final Matrix4f projectionMatrix = new Matrix4f();

    private static final Vector4f projectionVector = new Vector4f();

    private static Vec3d cameraPosition = Vec3d.ZERO;

    private static int screenWidth;

    private static int screenHeight;

    private static float partialTick;

    private static boolean valid;

    private WorldScreenProjection() {
    }

    public static void capture(Matrix4f view, Matrix4f projection, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        Camera camera = client.gameRenderer.getCamera();
        if (camera != null && view != null && projection != null) {
            viewMatrix.set(view);
            projectionMatrix.set(projection);
            viewProjectionMatrix.set(projectionMatrix).mul(viewMatrix);
            cameraPosition = camera.getCameraPos();
            Framebuffer framebuffer = client.getFramebuffer();
            screenWidth = framebuffer.textureWidth;
            screenHeight = framebuffer.textureHeight;
            partialTick = tickDelta;
            valid = true;
        } else {
            valid = false;
        }
    }

    public static void invalidate() {
        valid = false;
    }

    public static boolean isValid() {
        return valid;
    }

    public static float partialTick() {
        return partialTick;
    }

    static Vec3d cameraPosition() {
        return cameraPosition;
    }

    static Matrix4fc viewMatrix() {
        return viewMatrix;
    }

    static Matrix4fc projectionMatrix() {
        return projectionMatrix;
    }

    static float projectionM00() {
        return projectionMatrix.m00();
    }

    static float projectionM11() {
        return projectionMatrix.m11();
    }

    public static float[] project(double x, double y, double z) {
        float[] screenPoint = projectRaw(x, y, z);
        if (screenPoint == null) {
            return null;
        }
        float uiScale = NanoVGOverlayRenderer.uiScale();
        return new float[] { screenPoint[0] / uiScale, screenPoint[1] / uiScale };
    }

    public static float[] projectRaw(double x, double y, double z) {
        if (!valid) {
            return null;
        }
        projectionVector.set((float) (x - cameraPosition.x), (float) (y - cameraPosition.y), (float) (z - cameraPosition.z), 1.0F);
        viewProjectionMatrix.transform(projectionVector);
        if (projectionVector.w <= 1.0E-4F) {
            return null;
        }
        float ndcX = projectionVector.x / projectionVector.w;
        float ndcY = projectionVector.y / projectionVector.w;
        float screenX = (ndcX * 0.5F + 0.5F) * screenWidth;
        float screenY = (1.0F - (ndcY * 0.5F + 0.5F)) * screenHeight;
        return new float[] { screenX, screenY };
    }
}
