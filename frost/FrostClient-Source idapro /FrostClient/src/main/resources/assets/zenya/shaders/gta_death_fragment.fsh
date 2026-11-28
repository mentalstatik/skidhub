#version 410 core
layout(std140) uniform DeathData { vec4 screen; vec4 effect; };
uniform sampler2D Sampler0;
in vec2 texCoord;
out vec4 fragColor;

float hash(vec2 p) { return fract(sin(dot(p, vec2(127.1,311.7))) * 43758.5453); }
void main() {
    vec2 px = 1.0 / max(screen.xy, vec2(1.0));
    float strength = screen.z;
    float radius = screen.w * strength * 3.25;
    vec2 fromCenter = texCoord - .5;
    vec2 radial = fromCenter * px * radius * 2.0;
    vec3 color = vec3(0.0);
    float weight = 0.0;
    for (int i = -4; i <= 4; i++) {
        float f = float(i) / 4.0;
        float w = exp(-f*f*2.2);
        vec2 uv = clamp(texCoord + vec2(px.x * f * radius, px.y * f * radius * .55) + radial * f, 0.0, 1.0);
        color += texture(Sampler0, uv).rgb * w;
        weight += w;
    }
    color /= max(weight, .001);
    float gray = dot(color, vec3(.299,.587,.114));
    color = mix(color, vec3(gray), strength * .96);
    color *= 1.0 - smoothstep(.22, .76, length(fromCenter)) * strength * .78;
    color = mix(color, color * vec3(1.12,.80,.80), strength * .18);
    if (effect.x > .5) {
        float grain = hash(gl_FragCoord.xy + effect.z * 173.0) - .5;
        color += grain * .055 * strength;
    }
    fragColor = vec4(max(color, 0.0), 1.0);
}
