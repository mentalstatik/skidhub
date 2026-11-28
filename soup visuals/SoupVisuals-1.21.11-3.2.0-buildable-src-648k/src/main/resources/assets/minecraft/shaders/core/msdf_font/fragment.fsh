#version 150

in vec2 TexCoord;
in vec4 FragColor;
in vec2 GlobalPos;

uniform sampler2D Sampler0;
uniform float Range;
uniform float Thickness;
uniform float Smoothness;
uniform int Outline;
uniform float OutlineThickness;
uniform vec4 OutlineColor;
uniform vec4 ColorModulator;

uniform int EnableFadeout;
uniform float FadeoutStart;
uniform float FadeoutEnd;
uniform float MaxWidth;
uniform float TextPosX;

out vec4 OutColor;

float median(vec3 color) {
    return max(min(color.r, color.g), min(max(color.r, color.g), color.b));
}

void main() {
    vec4 atlasSample = texture(Sampler0, TexCoord);
    float dist = median(atlasSample.rgb) - 0.5 + Thickness;

    // Convert the atlas distance range to screen pixels. This is the
    // msdfgen-recommended scale calculation and remains stable at every GUI
    // scale as well as for rotated Soup icon glyphs.
    vec2 atlasSize = vec2(textureSize(Sampler0, 0));
    vec2 unitRange = vec2(Range) / atlasSize;
    vec2 screenTexSize = vec2(1.0) / max(fwidth(TexCoord), vec2(1e-6));
    float screenPxRange = max(0.5 * dot(unitRange, screenTexSize), 1.0);
    float alpha = smoothstep(-Smoothness, Smoothness, dist * screenPxRange);
    vec4 color = vec4(FragColor.rgb, FragColor.a * alpha);

    if (Outline == 1) {
        color = mix(OutlineColor, FragColor, alpha);
        color.a *= smoothstep(-Smoothness, Smoothness,
                (dist + OutlineThickness) * screenPxRange);
    }

    if (EnableFadeout == 1 && MaxWidth > 0.0) {
        float relativeX = GlobalPos.x - TextPosX;
        float normalizedX = relativeX / MaxWidth;
        if (normalizedX > FadeoutStart) {
            color.a *= 1.0 - smoothstep(FadeoutStart, FadeoutEnd, normalizedX);
        }
    }

    vec4 finalColor = color * ColorModulator;
    if (finalColor.a <= 0.01) discard;
    OutColor = finalColor;
}
