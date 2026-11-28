#version 150

layout(std140) uniform BlurUniforms {
    vec4 uDirectionRadius;
};

uniform sampler2D Sampler0;
in vec2 vUv;
out vec4 fragColor;

void main() {
    vec2 offset = uDirectionRadius.xy * uDirectionRadius.z;
    vec3 color = texture(Sampler0, vUv).rgb * 0.2270270270;
    color += texture(Sampler0, vUv + offset * 1.3846153846).rgb * 0.3162162162;
    color += texture(Sampler0, vUv - offset * 1.3846153846).rgb * 0.3162162162;
    color += texture(Sampler0, vUv + offset * 3.2307692308).rgb * 0.0702702703;
    color += texture(Sampler0, vUv - offset * 3.2307692308).rgb * 0.0702702703;
    fragColor = vec4(color, 1.0);
}
