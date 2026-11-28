#version 410 core

layout(std140) uniform SkyShaderData {
    vec4 uResolution;
    vec4 uSettings;
    vec4 uCameraDir;
    vec4 uSkyZenith;
    vec4 uSkyHorizon;
    vec4 uNebColor1;
    vec4 uNebColor2;
    vec4 uStarColor;
    vec4 uFogColor;
    vec4 uFogRange;
};

in vec2 texCoord;
out vec4 fragColor;

float hash21(vec2 p) {
    p = fract(p * vec2(443.8975, 397.2973));
    p += dot(p, p + 19.19);
    return fract(p.x * p.y);
}

float noise2d(vec2 p) {
    vec2 i = floor(p), f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash21(i), hash21(i + vec2(1, 0)), f.x),
               mix(hash21(i + vec2(0, 1)), hash21(i + vec2(1, 1)), f.x), f.y);
}

float fbm(vec2 p) {
    float v = 0.0, a = 0.5, frequency = 1.0;
    for (int i = 0; i < 5; i++) {
        v += a * noise2d(p * frequency);
        frequency *= 2.1;
        a *= 0.48;
    }
    return v;
}

vec2 warp(vec2 p, float t) {
    vec2 q = vec2(fbm(p + t * .12), fbm(p + vec2(5.2, 1.3) + t * .09));
    vec2 r = vec2(fbm(p + 4.0*q + vec2(1.7, 9.2) + t*.06),
                  fbm(p + 4.0*q + vec2(8.3, 2.8) + t*.07));
    return p + 1.8*r;
}

vec3 rayDirection() {
    vec2 sp = texCoord * 2.0 - 1.0;
    float aspect = uFogColor.w > .1 ? uFogColor.w : uResolution.x / uResolution.y;
    float tangent = tan(radians(uSettings.z) * .5);
    vec3 ray = normalize(vec3(sp.x * tangent * aspect, sp.y * tangent, -1.0));
    vec3 q = uCameraDir.xyz; float w = uCameraDir.w;
    mat3 rotation = mat3(
        1.-2.*(q.y*q.y+q.z*q.z), 2.*(q.x*q.y+q.z*w), 2.*(q.x*q.z-q.y*w),
        2.*(q.x*q.y-q.z*w), 1.-2.*(q.x*q.x+q.z*q.z), 2.*(q.y*q.z+q.x*w),
        2.*(q.x*q.z+q.y*w), 2.*(q.y*q.z-q.x*w), 1.-2.*(q.x*q.x+q.y*q.y));
    return rotation * ray;
}

void main() {
    vec3 dir = normalize(rayDirection());
    float horizon = smoothstep(-.15, .05, dir.y);
    if (horizon < .005) discard;
    float time = uResolution.z * uResolution.w;
    float up = clamp(dir.y, 0., 1.);
    vec2 p = dir.xz + vec2(0., time*.036);
    p.y += dir.y*.2;
    vec2 warped = warp(p, time*.045);
    int mode = int(uFogColor.x + .5);

    if (mode == 3) {
        vec2 gridP = (dir.xz / max(.16, abs(dir.y))) * 5.0;
        gridP += vec2(noise2d(gridP * .13 + time * .025), noise2d(gridP * .11 - time * .022)) * .75;
        vec2 cell = abs(fract(gridP) - .5);
        float line = 1.0 - smoothstep(.025, .09, min(cell.x, cell.y));
        float pulse = .78 + .22 * sin(time * .7 + gridP.x * .22 + gridP.y * .18);
        vec3 sky = mix(uSkyHorizon.rgb, uSkyZenith.rgb, smoothstep(0., .85, up));
        vec3 gridColor = mix(uNebColor1.rgb, uNebColor2.rgb, clamp(line * pulse, 0., 1.));
        float glow = line * pulse;
        fragColor = vec4(clamp(sky * .35 + gridColor * glow * uSettings.x, 0., 1.),
                         clamp(.22 + glow * .78, 0., 1.) * uSettings.y * horizon);
        return;
    }
    float juice = smoothstep(.15, .85,
        fbm(warped*.9)*.4 + fbm(warped*1.5+vec2(2.7,4.3))*.25 +
        fbm(warped*.5+vec2(-1.8,3.1))*.2 + fbm(warped*2.2+vec2(-3.,1.2))*.15);
    juice *= .7 + .3*smoothstep(0., .6, up);
    juice *= .86 + .14*sin(time*.5 + dir.x*14. + dir.z*10.);
    if (mode == 2) {
        float ridge = 1.0 - abs(juice * 2.0 - 1.0);
        juice = smoothstep(.18, .92, juice) + pow(max(ridge, 0.0), 7.0) * .48;
    } else if (mode == 4) {
        float plasma = .5 + .5 * sin(warped.x * 5.5 + warped.y * 3.7 + time * .32
                + fbm(warped * 1.8) * 7.0);
        juice = mix(juice, smoothstep(.18, .88, plasma), .68);
    }

    float glitter = 0.;
    for (int i=0; i<3; i++) {
        float seed=float(i)*2.13;
        vec2 star=vec2(.5+.8*sin(seed*1.7+time*.2+p.x*.5), .5+.8*cos(seed*2.3+time*.15+p.y*.5));
        float size=max(abs(.01+.02*sin(seed*3.1+time*.3)), .001);
        float d=length(texCoord-star);
        glitter += exp(-d*d/(2.*size*size))*.6;
    }
    float mixA=.5+.5*sin(time*.06+p.x*1.2+p.y*.8+juice*1.5);
    float mixB=.5+.5*cos(time*.08+p.x*.9-p.y*1.1+juice*2.);
    vec3 color=mix(mix(uNebColor1.rgb,uNebColor2.rgb,mixA), mix(uNebColor2.rgb,vec3(1.,.9,.8),.3), mixB);
    float hot=exp(-abs(juice-.4)*6.)*.6;
    color += vec3(1.,.95,.7)*hot + uStarColor.rgb*glitter*.8 + vec3(.9,.8,1.)*exp(-juice*3.)*.2;
    float energy=juice*1.3+hot*.3+glitter*.4;
    vec3 sky=mix(uSkyHorizon.rgb,uSkyZenith.rgb,smoothstep(0.,.85,up));
    vec3 result=sky*.28+color*energy*uSettings.x;
    float alpha=clamp(.2+energy*1.3,0.,1.)*uSettings.y*horizon;
    if (alpha < .01) discard;
    fragColor=vec4(clamp(result,0.,1.),alpha);
}
