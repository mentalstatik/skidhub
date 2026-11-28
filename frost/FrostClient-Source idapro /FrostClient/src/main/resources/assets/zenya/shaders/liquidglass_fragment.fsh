#version 150

layout(std140) uniform Uniforms {
    mat4 uProjection;
    vec4 uRect;
    vec4 uScreenFramebufferSize;
    vec4 uRadii;
    vec4 uParams;
    vec4 uFresnelColor;
    vec4 uGlass;
    vec4 uZ;
};

uniform sampler2D Sampler0;
in vec2 vLocal;
out vec4 fragColor;

float roundedDistance(vec2 point, vec2 size, float radius) {
    vec2 q = abs(point - size * 0.5) - size * 0.5 + radius;
    return length(max(q, vec2(0.0))) + min(max(q.x, q.y), 0.0) - radius;
}

void main() {
    float radius = min(uRadii.x, min(uRect.z, uRect.w) * 0.5);
    float mask = 1.0 - smoothstep(-1.0, 0.0, roundedDistance(vLocal, uRect.zw, radius));
    if (mask <= 0.0) discard;

    vec2 center = vLocal / max(uRect.zw, vec2(1.0)) - 0.5;
    float edge = clamp(length(center) * 1.7, 0.0, 1.0);
    vec2 framebufferSize = max(uScreenFramebufferSize.zw, vec2(1.0));
    vec2 distortion = center * uGlass.w * 0.0025 * (1.0 - edge);
    vec2 uv = clamp(gl_FragCoord.xy / framebufferSize + distortion, vec2(0.001), vec2(0.999));
    vec3 scene = texture(Sampler0, uv).rgb;
    float fresnel = pow(edge, max(1.0, uParams.w * 0.08));
    vec3 color = mix(scene, uFresnelColor.rgb, fresnel * 0.35);
    fragColor = vec4(color, mask * clamp(uParams.z, 0.0, 1.0));
}
