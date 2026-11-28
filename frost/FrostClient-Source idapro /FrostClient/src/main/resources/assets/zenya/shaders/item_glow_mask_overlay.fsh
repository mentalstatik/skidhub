#version 410 core
layout(std140) uniform GlowData { vec4 texel; vec4 style; vec4 color; vec4 options; vec4 direction; };
uniform sampler2D Sampler0;
in vec2 uv;
out vec4 fragColor;
void main() {
    float alpha = texture(Sampler0, uv).a;
    if (texel.w < 0.5) alpha = smoothstep(0.01, 0.06, alpha);
    fragColor = vec4(1.0, 1.0, 1.0, alpha * 0.5);
}
