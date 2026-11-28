#version 330

// Frosted glass for Nexon Client's HUD cards: a wide, soft blur of a copy of the game's picture,
// drawn only inside the card. The copy comes straight from the screen, so it is stored bottom-up.
//
// 5 x 5 samples spread 4 pixels apart (smoothed by the texture's linear filtering) give the same
// wide, soft look as the old 13 x 13 grid at about a seventh of the cost: that grid was 169 reads
// for every pixel of every card, every frame.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;

in vec2 texCoord0;
in vec4 vertexColor;

out vec4 fragColor;

void main() {
    vec2 texel = 1.0 / vec2(textureSize(Sampler0, 0));
    vec2 uv = vec2(texCoord0.x, 1.0 - texCoord0.y);
    vec3 sum = vec3(0.0);
    float total = 0.0;
    for (int x = -2; x <= 2; x++) {
        for (int y = -2; y <= 2; y++) {
            float w = exp(-float(x * x + y * y) / 4.5);
            sum += texture(Sampler0, uv + vec2(float(x), float(y)) * texel * 4.0).rgb * w;
            total += w;
        }
    }
    vec3 c = sum / total;
    // A touch brighter and less saturated, like light through frosted glass.
    float l = dot(c, vec3(0.299, 0.587, 0.114));
    c = mix(vec3(l), c, 0.8) * 1.04 + 0.02;
    fragColor = vec4(c, 1.0) * vertexColor * ColorModulator;
}
