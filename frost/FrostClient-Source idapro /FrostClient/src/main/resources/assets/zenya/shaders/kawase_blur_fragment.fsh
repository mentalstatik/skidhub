#version 150

layout(std140) uniform Uniforms {
    mat4 uProjection;
    vec4 uRect;
    vec4 uFramebufferRadiusStrength;
    vec4 uZPadding;
    vec4 uRadii; // top-left, top-right, bottom-right, bottom-left
    vec4 uSurfaceTop;
    vec4 uSurfaceMiddle;
    vec4 uSurfaceBottom;
};

uniform sampler2D Sampler0;
in vec2 vLocal;
out vec4 fragColor;

float roundedDistance(vec2 point, vec2 size, float radius) {
    vec2 q = abs(point - size * 0.5) - size * 0.5 + radius;
    return length(max(q, vec2(0.0))) + min(max(q.x, q.y), 0.0) - radius;
}

void main() {
    bool right = vLocal.x > uRect.z * 0.5;
    bool lower = vLocal.y > uRect.w * 0.5;
    float corner = lower ? (right ? uRadii.z : uRadii.w) : (right ? uRadii.y : uRadii.x);
    float radius = min(corner, min(uRect.z, uRect.w) * 0.5);
    float distance = roundedDistance(vLocal, uRect.zw, radius);
    float edge = max(fwidth(distance) * 0.5, 0.001);
    float mask = 1.0 - smoothstep(-edge, edge, distance);
    if (mask <= 0.0) discard;

    // gl_FragCoord is in physical framebuffer pixels. The cached blur texture
    // may be half/quarter sized, so normalize using the original framebuffer.
    vec2 framebufferSize = max(uFramebufferRadiusStrength.xy, vec2(1.0));
    vec2 uv = clamp(gl_FragCoord.xy / framebufferSize, vec2(0.001), vec2(0.999));
    vec3 blurred = texture(Sampler0, uv).rgb;
    float t = clamp(vLocal.y / max(uRect.w, 1.0), 0.0, 1.0);
    vec4 film = t < 0.5 ? mix(uSurfaceTop, uSurfaceMiddle, smoothstep(0.0, 0.5, t))
                         : mix(uSurfaceMiddle, uSurfaceBottom, smoothstep(0.5, 1.0, t));
    fragColor = vec4(mix(blurred, film.rgb, film.a), mask);
}
