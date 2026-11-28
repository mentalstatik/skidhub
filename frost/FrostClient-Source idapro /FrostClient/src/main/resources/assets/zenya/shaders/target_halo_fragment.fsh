#version 410 core
layout(std140) uniform HaloData { mat4 projection; vec4 center; vec4 params; vec4 color; };
in vec2 uv;
out vec4 fragColor;
void main() {
    // Four short circular arcs with rounded caps, evaluated continuously in screen space.
    float a = mod(atan(uv.y, uv.x) - params.x + 0.78539816, 1.57079633) - 0.78539816;
    float arcAngle = clamp(a, -0.34, 0.34);
    vec2 local = length(uv) * vec2(cos(a), sin(a));
    float distanceToArc = length(local - vec2(cos(arcAngle), sin(arcAngle)));
    float edge = max(fwidth(distanceToArc), 0.005);
    float core = 1.0 - smoothstep(.085 - edge, .085 + edge, distanceToArc);
    float halo = exp(-distanceToArc * distanceToArc / .055) * .7 * params.y;
    float bloom = exp(-distanceToArc * distanceToArc / .18) * .16 * params.y;
    float alpha = clamp(core + halo + bloom, 0.0, 1.0) * color.a;
    alpha *= 1.0 - smoothstep(1.6, 1.8, length(uv));
    vec3 rgb = mix(color.rgb, vec3(.92, 1.0, 1.0), core * .92);
    fragColor = vec4(rgb, alpha);
}
