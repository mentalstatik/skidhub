#version 410 core
layout(std140) uniform HaloData { mat4 projection; vec4 center; vec4 params; vec4 color; };
out vec2 uv;
void main() {
    vec2 vertices[6] = vec2[6](vec2(-1,-1), vec2(1,-1), vec2(1,1), vec2(-1,-1), vec2(1,1), vec2(-1,1));
    uv = vertices[gl_VertexID] * 1.8;
    gl_Position = projection * vec4(center.xyz + vec3(uv * center.w, 0), 1);
}
