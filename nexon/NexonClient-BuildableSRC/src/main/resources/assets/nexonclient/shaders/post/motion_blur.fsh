#version 330

uniform sampler2D InSampler;
uniform sampler2D PrevSampler;

layout(std140) uniform MotionBlurConfig {
    float Strength;
};

in vec2 texCoord;

out vec4 fragColor;

// Blends this frame with the accumulated previous frames. The history starts out transparent,
// so the first frame after enabling simply shows the current image instead of fading from black.
void main() {
    vec4 current = texture(InSampler, texCoord);
    vec4 previous = texture(PrevSampler, texCoord);
    float amount = previous.a > 0.5 ? Strength : 0.0;
    fragColor = vec4(mix(current.rgb, previous.rgb, amount), 1.0);
}
