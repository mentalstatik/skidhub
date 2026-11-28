#version 410 core
layout(std140) uniform Uniforms {
    mat4 uProjection;
    vec4 uRect;
    vec4 uRadii;
    float uZ;
    float _pad;
    vec2 _pad2;
    vec4 uColors[9];
};
in vec2 vUV;
in vec2 vSize;
out vec4 fragColor;
float segmentDistance(vec2 p, vec2 a, vec2 b) {
    vec2 edge = b - a;
    return length(p - a - edge * clamp(dot(p - a, edge) / dot(edge, edge), 0.0, 1.0));
}
float cross2(vec2 a, vec2 b) { return a.x * b.y - a.y * b.x; }
void main() {
    float size = uRadii.x;
    vec2 p = (vUV - 0.5) * vSize;
    vec2 a = vec2(0.0, -0.78) * size;
    vec2 b = vec2(0.50, 0.46) * size;
    vec2 c = vec2(-0.50, 0.46) * size;
    float dist = min(segmentDistance(p, a, b), min(segmentDistance(p, b, c), segmentDistance(p, c, a)));
    bool inside = cross2(b-a, p-a) >= 0.0 && cross2(c-b, p-b) >= 0.0 && cross2(a-c, p-c) >= 0.0;
    dist = (inside ? -dist : dist) - size * 0.075;
    float aa = max(fwidth(dist), 0.001);
    float fill = 1.0 - smoothstep(-aa * 0.5, aa * 0.5, dist);
    float halo = uRadii.z * 0.22 * exp(-max(dist, 0.0) * 1.2) * (1.0 - smoothstep(3.5, 4.5, dist));
    float alpha = fill + (1.0 - fill) * halo;
    if (alpha < 0.001) discard;
    vec4 color = uColors[0];
    fragColor = vec4(color.rgb, color.a * alpha);
}
