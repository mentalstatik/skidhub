#version 410 core
layout(std140) uniform GlowData {
    vec4 texel; vec4 style; vec4 color; vec4 options; vec4 direction; vec4 glass;
    vec4 flameA; vec4 flameB; vec4 flameC;
};
uniform sampler2D Sampler0;
uniform sampler2D Sampler1;
uniform sampler2D Sampler2;
uniform sampler2D Sampler3;
in vec2 uv;
out vec4 fragColor;
void main() {
    float original = texture(Sampler0, uv).a;
    if (texel.w < 0.5) original = smoothstep(0.01, 0.06, original);
    float expanded = texture(Sampler1, uv).a;
    float blurred = texture(Sampler2, uv).a;
    int debug = int(options.z);
    if (debug > 0 && debug < 4) {
        float value = debug == 1 ? original : debug == 2 ? expanded : blurred;
        fragColor = vec4(vec3(value), 1.0); return;
    }
    float outline = clamp(max(expanded - original, 0.0) * style.y, 0.0, 1.0);
    // Suppress faint downsampling noise without making a hard halo boundary.
    float coverage = max(blurred - original, 0.0);
    coverage *= smoothstep(0.001, 0.018, coverage);
    float energy = pow(coverage, max(style.w, .85)) * style.z * max(options.x, 0.0) * 1.8;
    float bloom = 1.0 - exp(-energy);
    if (direction.w >= 0.0) {
        vec2 centered = uv - vec2(0.5);
        float orbit = 0.82 + 0.18 * sin(atan(centered.y, centered.x) * 2.0 - direction.w * 3.0);
        bloom *= orbit;
    }
    vec3 base = options.w > 0.5 ? texture(Sampler3, vec2(0.5)).rgb : color.rgb;
    if (options.w > 1.5) base = clamp(texture(Sampler2, uv).rgb / max(blurred, .0001), 0.0, 1.0);
    // A restrained pale inner edge remains brighter even when the base color is
    // already saturated. Only the core is lifted; the bloom keeps its chosen hue.
    vec3 bright = mix(base, vec3(1.0), clamp((options.x - 1.0) * 0.45, 0.0, 0.45));
    bright *= min(options.x, 1.0);
    float alpha = outline + bloom * (1.0 - outline);
    vec3 haloColor = mix(base, bright, smoothstep(.04, .45, coverage) * .55);
    vec3 rgb = (bright * outline + haloColor * bloom * (1.0 - outline)) / max(alpha, 0.0001);
    if (flameA.x > .5) {
        float time = flameC.y * (1.3 + flameA.z * 2.1);
        float lengthPx = (14.0 + flameB.x * 22.0) * max(flameB.w, .05);
        float widthPx = 1.0 + flameB.z * 4.0;
        float trail = 0.0;
        float core = 0.0;
        for (int i = 0; i < 24; i++) {
            float f = float(i + 1) / 24.0;
            float chaos = sin((uv.y * texel.y * 720.0 + f * 13.0) * (1.2 + flameC.x)
                    + time * (2.0 + f) + sin(uv.x * 37.0 + time));
            float sway = chaos * flameA.w * widthPx * texel.x * f;
            vec2 sampleUv = uv - vec2(sway, f * lengthPx * texel.y);
            float sampled = texture(Sampler0, sampleUv).a;
            sampled = max(sampled, texture(Sampler0, sampleUv + vec2(texel.x, 0.0)).a * .72);
            sampled = max(sampled, texture(Sampler0, sampleUv - vec2(texel.x, 0.0)).a * .72);
            float tongue = sampled * pow(1.0 - f, 1.0 + flameC.x * .35);
            trail = max(trail, tongue);
            core = max(core, tongue * (1.0 - f * .65));
        }
        float lickNoise = .72 + .28 * sin(uv.x * texel.x * 520.0 * (1.0 + flameC.x)
                + uv.y * 31.0 - time * 4.0);
        float flameAlpha = clamp(trail * lickNoise * flameA.y, 0.0, 1.0);
        vec3 ember = mix(base * .62, base, core);
        vec3 flameColor = mix(ember, vec3(1.0, .92, .72), core * .48 * flameB.y);
        flameColor *= .65 + flameB.y * .75;
        float combined = flameAlpha + alpha * (1.0 - flameAlpha);
        rgb = (flameColor * flameAlpha + rgb * alpha * (1.0 - flameAlpha)) / max(combined, .0001);
        alpha = combined;
    }
    // Use the full-resolution silhouette for the fill: holes, texture cutouts,
    // and bare-arm edges stay exact even with quarter-resolution bloom.
    if (glass.x > 0.0 && original > 0.0) {
        float phase = glass.z < .5 ? 0.0 : glass.w;
        float band = pow(.5 + .5 * cos((uv.x + uv.y * .65) * 12.0 - phase), 14.0);
        float pulse = glass.z > 1.5 && glass.z < 2.5 ? .82 + .18 * sin(phase) : 1.0;
        float wave = glass.z > 2.5 ? .75 + .25 * sin(uv.y * 18.0 + uv.x * 8.0 - phase) : 1.0;
        float fillAlpha = clamp(glass.x * original * pulse * wave, 0.0, 1.0);
        vec3 itemColor = texture(Sampler0, uv).rgb / max(original, .0001);
        vec3 glassColor = mix(base, clamp(itemColor, 0.0, 1.0), .22);
        glassColor = mix(glassColor, vec3(1.0), band * glass.y * .6);
        float combined = fillAlpha + alpha * (1.0 - fillAlpha);
        rgb = (glassColor * fillAlpha + rgb * alpha * (1.0 - fillAlpha)) / max(combined, .0001);
        alpha = combined;
    }
    fragColor = vec4(rgb, alpha * color.a);
    if (debug == 4) fragColor = vec4(rgb * alpha * color.a, 1.0);
}
