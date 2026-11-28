#version 410 core
layout(std140) uniform GlowData { vec4 texel; vec4 style; vec4 color; vec4 options; vec4 direction; };
uniform sampler2D Sampler0;
in vec2 uv;
out vec4 fragColor;
void main() {
    vec3 sum = vec3(0); float total = 0.0;
    for (int y = 0; y < 48; y++) for (int x = 0; x < 48; x++) {
        vec4 sampleColor = texture(Sampler0, (vec2(x, y) + 0.5) / 48.0);
        // Off-screen translucent RGB is premultiplied by vanilla's blend.
        sum += sampleColor.rgb;
        total += sampleColor.a;
    }
    vec3 average = total > 0.01 ? sum / total : color.rgb;
    average /= max(max(average.r, max(average.g, average.b)), 0.2);
    fragColor = vec4(clamp(average, 0.0, 1.0), 1.0);
}
