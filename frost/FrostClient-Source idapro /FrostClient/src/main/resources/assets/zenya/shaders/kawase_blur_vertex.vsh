#version 150

layout(std140) uniform Uniforms {
    mat4 uProjection;
    vec4 uRect;
    vec4 uFramebufferRadiusStrength;
    vec4 uZPadding;
    vec4 uRadii; // top-left, top-right, bottom-right, bottom-left
    vec4 uSurfaceTop;
    vec4 uSurfaceMiddle;
    vec4 uSurfaceBottom;
};

out vec2 vLocal;

void main() {
    const vec2 corners[4] = vec2[4](
        vec2(0.0, 0.0), vec2(1.0, 0.0),
        vec2(1.0, 1.0), vec2(0.0, 1.0)
    );
    const int indices[6] = int[6](0, 1, 2, 2, 3, 0);
    vec2 corner = corners[indices[gl_VertexID]];
    vLocal = corner * uRect.zw;
    gl_Position = uProjection * vec4(uRect.xy + vLocal, uZPadding.x, 1.0);
}
