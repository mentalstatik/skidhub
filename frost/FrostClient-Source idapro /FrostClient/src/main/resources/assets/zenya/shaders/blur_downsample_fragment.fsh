#version 150

uniform sampler2D Sampler0;
in vec2 vUv;
out vec4 fragColor;

void main() {
    vec2 texel = 1.0 / vec2(textureSize(Sampler0, 0));
    vec3 color = texture(Sampler0, vUv + texel * vec2(-0.5, -0.5)).rgb;
    color += texture(Sampler0, vUv + texel * vec2(0.5, -0.5)).rgb;
    color += texture(Sampler0, vUv + texel * vec2(-0.5, 0.5)).rgb;
    color += texture(Sampler0, vUv + texel * vec2(0.5, 0.5)).rgb;
    fragColor = vec4(color * 0.25, 1.0);
}
