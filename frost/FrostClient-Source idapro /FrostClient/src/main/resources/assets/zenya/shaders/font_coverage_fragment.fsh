#version 330
#moj_import <minecraft:dynamictransforms.glsl>

uniform sampler2D Sampler0;
in vec4 vertexColor;
in vec2 texCoord0;
out vec4 fragColor;

void main() {
    vec2 dx = dFdx(texCoord0);
    vec2 dy = dFdy(texCoord0);
    vec2 atlasSize = vec2(textureSize(Sampler0, 0));
    // Each bilinear sample integrates roughly two atlas texels. Integrate
    // the actual screen-pixel footprint, never an arbitrary blur radius.
    int nx = int(clamp(ceil(length(dx * atlasSize) * 0.5), 1.0, 8.0));
    int ny = int(clamp(ceil(length(dy * atlasSize) * 0.5), 1.0, 8.0));
    float coverage = 0.0;
    for (int y = 0; y < ny; ++y) {
        for (int x = 0; x < nx; ++x) {
            vec2 offset = dx * ((float(x) + 0.5) / float(nx) - 0.5)
                        + dy * ((float(y) + 0.5) / float(ny) - 0.5);
            coverage += texture(Sampler0, texCoord0 + offset).r;
        }
    }
    coverage /= float(nx * ny);
    // TRANSLUCENT expects straight RGB. Applying coverage to both RGB and
    // alpha darkens edges twice. Do not threshold away faint edge coverage.
    vec4 tint = vertexColor * ColorModulator;
    fragColor = vec4(tint.rgb, tint.a * coverage);
}
