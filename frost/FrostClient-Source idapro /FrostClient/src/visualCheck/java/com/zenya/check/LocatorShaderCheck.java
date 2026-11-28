package com.zenya.check;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL33.*;
import org.lwjgl.opengl.GL;
import org.lwjgl.system.MemoryUtil;
import org.joml.Matrix4f;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

/** Runs the production arrow shader in an invisible OpenGL context. */
public final class LocatorShaderCheck {
    public static void main(String[] args) throws Exception {
        if (!glfwInit()) throw new AssertionError("OpenGL initialization failed");
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 4);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 1);
        glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);
        long window = glfwCreateWindow(480, 160, "Locator shader validation", 0, 0);
        if (window == 0) throw new AssertionError("Hidden OpenGL context unavailable");
        try {
            glfwMakeContextCurrent(window);
            GL.createCapabilities();
            int vertex = compile(GL_VERTEX_SHADER, "rectangle_vertex.vsh");
            int fragment = compile(GL_FRAGMENT_SHADER, "locator_arrow_fragment.fsh");
            int program = glCreateProgram();
            glAttachShader(program, vertex); glAttachShader(program, fragment); glLinkProgram(program);
            if (glGetProgrami(program, GL_LINK_STATUS) == GL_FALSE) throw new AssertionError(glGetProgramInfoLog(program));
            glUseProgram(program);
            int vao = glGenVertexArrays(); glBindVertexArray(vao);
            int ubo = glGenBuffers(); glBindBuffer(GL_UNIFORM_BUFFER, ubo);
            glUniformBlockBinding(program, glGetUniformBlockIndex(program, "Uniforms"), 0);
            glBindBufferBase(GL_UNIFORM_BUFFER, 0, ubo);
            glViewport(0, 0, 480, 160);
            glClearColor(.03f, .045f, .07f, 1); glClear(GL_COLOR_BUFFER_BIT);
            glEnable(GL_BLEND); glBlendFunc(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA);
            ByteBuffer data = MemoryUtil.memAlloc(256);
            try {
                for (int i = 0; i < 6; i++) {
                    data.clear();
                    Matrix4f matrix = new Matrix4f().ortho(0, 480, 160, 0, -1, 1)
                            .translate(40 + i * 80, 80, 0).rotateZ(i * .47f);
                    matrix.get(0, data);
                    float size = 8 + i * 3, extent = size + 5;
                    data.position(64); data.putFloat(-extent).putFloat(-extent).putFloat(extent * 2).putFloat(extent * 2);
                    data.putFloat(size).putFloat(0).putFloat(i % 2).putFloat(0);
                    data.putFloat(0).putFloat(0).putFloat(0).putFloat(0);
                    for (int j = 0; j < 9; j++) data.putFloat(.35f).putFloat(.85f).putFloat(1f).putFloat(1f);
                    data.flip(); glBufferData(GL_UNIFORM_BUFFER, data, GL_STREAM_DRAW); glDrawArrays(GL_TRIANGLES, 0, 6);
                }
            } finally { MemoryUtil.memFree(data); }
            glFinish();
            if (glGetError() != GL_NO_ERROR) throw new AssertionError("OpenGL render error");
            ByteBuffer pixels = MemoryUtil.memAlloc(480 * 160 * 4);
            try {
                glReadPixels(0, 0, 480, 160, GL_RGBA, GL_UNSIGNED_BYTE, pixels);
                BufferedImage image = new BufferedImage(480, 160, BufferedImage.TYPE_INT_ARGB);
                int filled = 0, softened = 0;
                for (int y = 0; y < 160; y++) for (int x = 0; x < 480; x++) {
                    int n = (y * 480 + x) * 4;
                    int r = pixels.get(n) & 255, g = pixels.get(n+1) & 255, b = pixels.get(n+2) & 255;
                    if (g > 200) filled++; else if (g > 20 && g < 190) softened++;
                    image.setRGB(x, 159 - y, 0xff000000 | r << 16 | g << 8 | b);
                }
                if (filled < 100 || softened < 30) throw new AssertionError("Expected filled arrows and anti-aliased edges");
                Path path = Path.of("build/reports/locator-arrow.png"); Files.createDirectories(path.getParent());
                ImageIO.write(image, "png", path.toFile());
                System.out.println("Locator shader: compiled, linked and rendered rounded filled arrows at six sizes/rotations with anti-aliased edges.");
            } finally { MemoryUtil.memFree(pixels); }
            glDeleteBuffers(ubo); glDeleteVertexArrays(vao); glDeleteProgram(program); glDeleteShader(vertex); glDeleteShader(fragment);
        } finally { glfwDestroyWindow(window); glfwTerminate(); }
    }
    private static int compile(int type, String name) throws Exception {
        int shader = glCreateShader(type);
        glShaderSource(shader, Files.readString(Path.of("src/main/resources/assets/zenya/shaders/" + name)));
        glCompileShader(shader);
        if (glGetShaderi(shader, GL_COMPILE_STATUS) == GL_FALSE) throw new AssertionError(glGetShaderInfoLog(shader));
        return shader;
    }
}
