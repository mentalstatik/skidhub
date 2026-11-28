#version 410 core
layout(std140) uniform AspectData { vec4 aspect; };
uniform sampler2D Sampler0;
in vec2 uv;
out vec4 fragColor;
void main() {
    vec2 p = vec2((uv.x - .5) / aspect.x + .5, uv.y);
    fragColor = p.x < 0.0 || p.x > 1.0 ? vec4(0,0,0,1) : texture(Sampler0, p);
}
