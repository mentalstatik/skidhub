package padej.soup.base.util.render.compat;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL20;
import org.lwjgl.system.MemoryStack;

public final class LegacyShaderProgram {
    private static final Map<Identifier, LegacyShaderProgram> CACHE = new HashMap<>();
    private static final Matrix4f IDENTITY = new Matrix4f();
    private static final Matrix4f ORTHOGRAPHIC = new Matrix4f();
    private static int previousProgram;
    private static boolean directProgramBound;
    private final int programId;
    private final Map<String, LegacyShaderProgram.LegacyUniform> uniformCache = new HashMap<>();

    private LegacyShaderProgram(ShaderProgramKey key) {
        Identifier id = key.id();
        String path = stripCorePrefix(id.getPath());
        String vertexPath = path.endsWith("/data") ? path.substring(0, path.length() - 4) + "vertex" : path;
        String fragmentPath = path.endsWith("/data") ? path.substring(0, path.length() - 4) + "fragment" : path;
        int program = GL20.glCreateProgram();

        try {
            int vertexShader = createShader(preprocess(readSource(vertexPath + ".vsh")), 35633);
            int fragmentShader = createShader(preprocess(readSource(fragmentPath + ".fsh")), 35632);
            GL20.glAttachShader(program, vertexShader);
            GL20.glAttachShader(program, fragmentShader);
            GL20.glLinkProgram(program);
            GL20.glDeleteShader(vertexShader);
            GL20.glDeleteShader(fragmentShader);
            if (GL20.glGetProgrami(program, 35714) == 0) {
                throw new IllegalStateException("Shader link failed: " + GL20.glGetProgramInfoLog(program));
            }
        } catch (Exception e) {
            GL20.glDeleteProgram(program);
            throw new RuntimeException("Failed to create Soup shader " + id, e);
        }

        this.programId = program;
    }

    public static LegacyShaderProgram bind(ShaderProgramKey key) {
        RenderSystem.assertOnRenderThread();
        if (!directProgramBound) {
            previousProgram = GL20.glGetInteger(35725);
            directProgramBound = true;
        }

        LegacyShaderProgram shader = CACHE.computeIfAbsent(key.id(), ignored -> new LegacyShaderProgram(key));
        shader.bind();
        return shader;
    }

    static void restoreEngineProgram() {
        if (directProgramBound) {
            GL20.glUseProgram(previousProgram);
            previousProgram = 0;
            directProgramBound = false;
        }
    }

    public void bind() {
        GL20.glUseProgram(this.programId);
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && client.getWindow() != null) {
            ORTHOGRAPHIC.setOrtho(0.0F, client.getWindow().getScaledWidth(), client.getWindow().getScaledHeight(), 0.0F, -1000.0F, 1000.0F);
            this.setMatrix("ModelViewMat", IDENTITY.identity());
            this.setMatrix("ProjMat", ORTHOGRAPHIC);
        }

        LegacyShaderProgram.LegacyUniform color = this.getUniform("ColorModulator");
        if (color.location >= 0) {
            color.set(GLCompat.getShaderRed(), GLCompat.getShaderGreen(), GLCompat.getShaderBlue(), GLCompat.getShaderAlpha());
        }

        LegacyShaderProgram.LegacyUniform sampler = this.getUniform("Sampler0");
        if (sampler.location >= 0) {
            sampler.set(0);
        }

        LegacyShaderProgram.LegacyUniform inputSampler = this.getUniform("InputSampler");
        if (inputSampler.location >= 0) {
            inputSampler.set(0);
        }
    }

    public LegacyShaderProgram.LegacyUniform getUniform(String name) {
        return this.uniformCache.computeIfAbsent(name, key -> new LegacyShaderProgram.LegacyUniform(GL20.glGetUniformLocation(this.programId, key)));
    }

    public LegacyShaderProgram.LegacyUniform getUniformOrDefault(String name) {
        return this.getUniform(name);
    }

    public void setMatrices(Matrix4f modelView, Matrix4f projection) {
        this.setMatrix("ModelViewMat", modelView);
        this.setMatrix("ProjMat", projection);
    }

    private void setMatrix(String name, Matrix4f value) {
        LegacyShaderProgram.LegacyUniform uniform = this.getUniform(name);
        if (uniform.location >= 0) {
            MemoryStack stack = MemoryStack.stackPush();

            try {
                GL20.glUniformMatrix4fv(uniform.location, false, value.get(stack.mallocFloat(16)));
            } catch (Throwable var8) {
                if (stack != null) {
                    try {
                        stack.close();
                    } catch (Throwable var7) {
                        var8.addSuppressed(var7);
                    }
                }

                throw var8;
            }

            if (stack != null) {
                stack.close();
            }
        }
    }

    private static String stripCorePrefix(String path) {
        return path.startsWith("core/") ? path.substring("core/".length()) : path;
    }

    private static String readSource(String path) throws IOException {
        String resourcePath = "/assets/minecraft/shaders/core/" + path;

        try (InputStream stream = LegacyShaderProgram.class.getResourceAsStream(resourcePath)) {
            if (stream == null) {
                throw new IOException("Shader file not found: " + resourcePath);
            } else {
                return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            }
        }
    }

    private static String preprocess(String source) throws IOException {
        String include = "#moj_import <minecraft:common.glsl>";
        if (source.contains(include)) {
            source = source.replace(include, readInclude("common.glsl"));
        }

        return source;
    }

    private static String readInclude(String name) throws IOException {
        String resourcePath = "/assets/minecraft/shaders/include/" + name;

        try (InputStream stream = LegacyShaderProgram.class.getResourceAsStream(resourcePath)) {
            if (stream == null) {
                throw new IOException("Shader include not found: " + resourcePath);
            } else {
                return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            }
        }
    }

    private static int createShader(String source, int type) {
        int shaderId = GL20.glCreateShader(type);
        GL20.glShaderSource(shaderId, source);
        GL20.glCompileShader(shaderId);
        if (GL20.glGetShaderi(shaderId, 35713) == 0) {
// Sourced by 648k.exe
            throw new IllegalStateException("Shader compile failed: " + GL20.glGetShaderInfoLog(shaderId, 4096));
        } else {
            return shaderId;
        }
    }

    public static final class LegacyUniform {
        private final int location;

        private LegacyUniform(int location) {
            this.location = location;
        }

        public void set(int value) {
            if (this.location >= 0) {
                GL20.glUniform1i(this.location, value);
            }
        }

        public void set(float value) {
            if (this.location >= 0) {
                GL20.glUniform1f(this.location, value);
            }
        }

        public void set(float x, float y) {
            if (this.location >= 0) {
                GL20.glUniform2f(this.location, x, y);
            }
        }

        public void set(float x, float y, float z) {
            if (this.location >= 0) {
                GL20.glUniform3f(this.location, x, y, z);
            }
        }

        public void set(float x, float y, float z, float w) {
            if (this.location >= 0) {
                GL20.glUniform4f(this.location, x, y, z, w);
            }
        }

// Sourced by 648k.exe
        public void set(Vector4f value) {
            this.set(value.x, value.y, value.z, value.w);
        }

        public void set(float[] values) {
            if (this.location >= 0) {
                GL20.glUniform1fv(this.location, values);
            }
        }
    }
}

