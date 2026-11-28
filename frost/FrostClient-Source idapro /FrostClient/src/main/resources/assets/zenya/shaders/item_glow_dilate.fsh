#version 410 core
layout(std140) uniform GlowData { vec4 texel; vec4 style; vec4 color; vec4 options; vec4 direction; };
uniform sampler2D Sampler0;
in vec2 uv;
out vec4 fragColor;
float mask(vec2 p) {
    if (any(lessThan(p, vec2(0))) || any(greaterThan(p, vec2(1)))) return 0.0;
    float a = texture(Sampler0, p).a;
    return texel.w > 0.5 ? a : smoothstep(0.01, 0.06, a);
}
void main() {
    float expanded = mask(uv);
    // Opaque interiors already saturate the maximum; skip their neighborhood search.
    if (expanded >= 0.999) { fragColor = vec4(expanded); return; }
    int count = int(options.y);
    for (int i = 0; i < 32; i++) {
        if (i >= count) break;
        float angle = 6.2831853 * float(i) / float(count);
        vec2 offset = vec2(cos(angle), sin(angle)) * texel.xy * style.x;
        expanded = max(expanded, mask(uv + offset));
        expanded = max(expanded, mask(uv + offset * 0.5));
    }
    fragColor = vec4(expanded);
}
