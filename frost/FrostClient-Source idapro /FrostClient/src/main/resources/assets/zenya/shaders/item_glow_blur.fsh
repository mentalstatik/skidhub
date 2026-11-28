#version 410 core
layout(std140) uniform GlowData { vec4 texel; vec4 style; vec4 color; vec4 options; vec4 direction; };
uniform sampler2D Sampler0;
in vec2 uv;
out vec4 fragColor;
void main() {
    // Sampling more often than once per blur pixel adds cost without visible detail.
    float pixelRadius = length(direction.xy / texel.xy) / max(direction.z, 1.0);
    int kernel = clamp(min(int(options.y) / 2, int(ceil(pixelRadius))), 2, 16);
    vec4 value = vec4(0.0); float total = 0.0;
    for (int i = -kernel; i <= kernel; i++) {
        float x = float(i) / float(kernel);
        float weight = exp(-4.5 * x * x);
        vec2 p = uv + direction.xy * x;
        if (all(greaterThanEqual(p, vec2(0))) && all(lessThanEqual(p, vec2(1))))
            value += texture(Sampler0, p) * weight;
        total += weight;
    }
    fragColor = value / total;
}
