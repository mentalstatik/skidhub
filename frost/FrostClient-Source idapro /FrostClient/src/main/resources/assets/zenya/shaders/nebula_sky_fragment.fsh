#version 410 core

layout(std140) uniform SkyShaderData {
    vec4 uResolution;   // xy = framebuffer, z = time, w = speed
    vec4 uSettings;     // x = intensity, y = opacity, z = FOV
    vec4 uCameraDir;    // camera orientation quaternion
    vec4 uSkyZenith;
    vec4 uSkyHorizon;
    vec4 uNebColor1;
    vec4 uNebColor2;
    vec4 uStarColor;
    vec4 uFogColor;
    vec4 uFogRange;
};

in vec2 texCoord;
out vec4 fragColor;

float hash21(vec2 p) {
    p = fract(p * vec2(443.8975, 397.2973));
    p += dot(p, p + 19.19);
    return fract(p.x * p.y);
}

float smoothNoise2D(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float a = hash21(i);
    float b = hash21(i + vec2(1.0, 0.0));
    float c = hash21(i + vec2(0.0, 1.0));
    float d = hash21(i + vec2(1.0, 1.0));
    return mix(mix(a, b, f.x), mix(c, d, f.x), f.y);
}

float fbm(vec2 p) {
    float value = 0.0;
    float amplitude = 0.5;
    float frequency = 1.0;
    for (int i = 0; i < 5; i++) {
        value += amplitude * smoothNoise2D(p * frequency);
        frequency *= 2.1;
        amplitude *= 0.48;
    }
    return value;
}

vec2 warp(vec2 p, float t) {
    vec2 q = vec2(fbm(p + t * 0.12), fbm(p + vec2(5.2, 1.3) + t * 0.09));
    vec2 r = vec2(
        fbm(p + 4.0 * q + vec2(1.7, 9.2) + t * 0.06),
        fbm(p + 4.0 * q + vec2(8.3, 2.8) + t * 0.07)
    );
    return p + 1.8 * r;
}

vec3 calcRayDir() {
    vec2 sp = (gl_FragCoord.xy / uResolution.xy) * 2.0 - 1.0;
    float aspect = uFogColor.w > 0.1 ? uFogColor.w : uResolution.x / uResolution.y;
    float tanV = tan(radians(uSettings.z) * 0.5);
    vec3 ray = normalize(vec3(sp.x * tanV * aspect, sp.y * tanV, -1.0));
    vec3 qv = uCameraDir.xyz;
    float qw = uCameraDir.w;
    mat3 rot = mat3(
        1.0 - 2.0 * (qv.y*qv.y + qv.z*qv.z), 2.0 * (qv.x*qv.y + qv.z*qw), 2.0 * (qv.x*qv.z - qv.y*qw),
        2.0 * (qv.x*qv.y - qv.z*qw), 1.0 - 2.0 * (qv.x*qv.x + qv.z*qv.z), 2.0 * (qv.y*qv.z + qv.x*qw),
        2.0 * (qv.x*qv.z + qv.y*qw), 2.0 * (qv.y*qv.z - qv.x*qw), 1.0 - 2.0 * (qv.x*qv.x + qv.y*qv.y)
    );
    return rot * ray;
}

void main() {
    vec3 dir = normalize(calcRayDir());
    float horizonFade = smoothstep(-0.15, 0.05, dir.y);
    if (horizonFade < 0.005) discard;

    float anim = uResolution.z * uResolution.w;
    float up = clamp(dir.y, 0.0, 1.0);
    vec2 p = dir.xz + vec2(0.0, anim * 0.04) * 0.9;
    p.y += dir.y * 0.2;
    vec2 wp = warp(p, anim * 0.045);

    float n1 = fbm(wp * 0.9);
    float n2 = fbm(wp * 1.5 + vec2(2.7, 4.3));
    float n3 = fbm(wp * 0.5 + vec2(-1.8, 3.1));
    float n4 = fbm(wp * 2.2 + vec2(-3.0, 1.2));
    float juice = smoothstep(0.15, 0.85, n1 * 0.40 + n2 * 0.25 + n3 * 0.20 + n4 * 0.15);
    juice *= (0.7 + 0.3 * smoothstep(0.0, 0.6, up));
    juice *= 0.8 + 0.2 * sin(anim * 0.5 + dir.x * 14.0 + dir.z * 10.0);
    juice *= 0.9 + 0.1 * sin(anim * 0.9 + dir.y * 18.0);

    float glitter = 0.0;
    for (int i = 0; i < 3; i++) {
        float seed = float(i) * 2.13;
        vec2 pos = vec2(
            0.5 + 0.8 * sin(seed * 1.7 + anim * 0.2 + p.x * 0.5),
            0.5 + 0.8 * cos(seed * 2.3 + anim * 0.15 + p.y * 0.5)
        );
        float size = max(abs(0.01 + 0.02 * sin(seed * 3.1 + anim * 0.3)), 0.001);
        float distanceToStar = length(texCoord - pos);
        glitter += exp(-distanceToStar * distanceToStar / (2.0 * size * size)) * 0.6;
    }
    glitter *= 0.7 + 0.3 * sin(anim * 0.6 + p.x * 5.0);

    float mix1 = 0.5 + 0.5 * sin(anim * 0.06 + p.x * 1.2 + p.y * 0.8 + juice * 1.5);
    float mix2 = 0.5 + 0.5 * cos(anim * 0.08 + p.x * 0.9 - p.y * 1.1 + juice * 2.0);
    vec3 color1 = mix(uNebColor1.rgb, uNebColor2.rgb, mix1);
    vec3 color2 = mix(uNebColor2.rgb, vec3(1.0, 0.9, 0.8), 0.3);
    vec3 color = mix(color1, color2, mix2);

    float hot = exp(-abs(juice - 0.4) * 6.0) * 0.6;
    color += vec3(1.0, 0.95, 0.7) * hot;
    color += uStarColor.rgb * glitter * 0.8;
    color += vec3(0.9, 0.8, 1.0) * exp(-juice * 3.0) * 0.2;

    float finalIntensity = juice * 1.3 + hot * 0.3 + glitter * 0.4;
    vec3 skyGradient = mix(uSkyHorizon.rgb, uSkyZenith.rgb, smoothstep(0.0, 0.85, up));
    vec3 finalColor = skyGradient * 0.32 + color * finalIntensity * uSettings.x;
    float finalAlpha = clamp(0.25 + finalIntensity * 1.25, 0.0, 1.0) * uSettings.y * horizonFade;
    finalAlpha *= clamp(1.0 - length(dir.xz) * 0.15, 0.0, 1.0);
    if (finalAlpha < 0.01) discard;
    fragColor = vec4(clamp(finalColor, 0.0, 1.0), finalAlpha);
}
