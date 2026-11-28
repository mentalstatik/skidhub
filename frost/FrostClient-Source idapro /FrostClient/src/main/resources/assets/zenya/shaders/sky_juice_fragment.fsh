#version 410 core

layout(std140) uniform SkyShaderData {
    vec4 uResolution; vec4 uSettings; vec4 uCameraDir; vec4 uSkyZenith; vec4 uSkyHorizon;
    vec4 uNebColor1; vec4 uNebColor2; vec4 uStarColor; vec4 uFogColor; vec4 uFogRange;
};
in vec2 texCoord;
out vec4 fragColor;

float hash21(vec2 p) { p=fract(p*vec2(443.8975,397.2973)); p+=dot(p,p+19.19); return fract(p.x*p.y); }
float noise2d(vec2 p) {
    vec2 i=floor(p),f=fract(p); f=f*f*(3.0-2.0*f);
    return mix(mix(hash21(i),hash21(i+vec2(1,0)),f.x),mix(hash21(i+vec2(0,1)),hash21(i+1.0),f.x),f.y);
}
float fbm(vec2 p) { float v=0.0,a=.5; for(int i=0;i<5;i++){v+=a*noise2d(p);p=p*2.1+vec2(1.7,9.2);a*=.48;}return v; }
vec2 warp(vec2 p,float t) {
    vec2 q=vec2(fbm(p+t*.12),fbm(p+vec2(5.2,1.3)+t*.09));
    vec2 r=vec2(fbm(p+4.0*q+vec2(1.7,9.2)+t*.06),fbm(p+4.0*q+vec2(8.3,2.8)+t*.07));
    return p+1.8*r;
}
vec3 rayDirection() {
    vec2 sp=texCoord*2.0-1.0; float aspect=uFogColor.w>.1?uFogColor.w:uResolution.x/uResolution.y;
    float tangent=tan(radians(uSettings.z)*.5); vec3 ray=normalize(vec3(sp.x*tangent*aspect,sp.y*tangent,-1.0));
    vec3 q=uCameraDir.xyz; float w=uCameraDir.w;
    mat3 rotation=mat3(1.-2.*(q.y*q.y+q.z*q.z),2.*(q.x*q.y+q.z*w),2.*(q.x*q.z-q.y*w),
        2.*(q.x*q.y-q.z*w),1.-2.*(q.x*q.x+q.z*q.z),2.*(q.y*q.z+q.x*w),
        2.*(q.x*q.z+q.y*w),2.*(q.y*q.z-q.x*w),1.-2.*(q.x*q.x+q.y*q.y));
    return rotation*ray;
}
void main() {
    vec3 dir=normalize(rayDirection()); float horizon=smoothstep(-.15,.05,dir.y); if(horizon<.005)discard;
    float time=uResolution.z*uResolution.w, up=clamp(dir.y,0.,1.); vec2 p=dir.xz+vec2(0.,time*.036); p.y+=dir.y*.2;
    vec2 w=warp(p,time*.045);
    float juice=smoothstep(.15,.85,fbm(w*.9)*.4+fbm(w*1.5+vec2(2.7,4.3))*.25+fbm(w*.5+vec2(-1.8,3.1))*.2+fbm(w*2.2+vec2(-3.,1.2))*.15);
    juice*=.7+.3*smoothstep(0.,.6,up); juice*=.82+.18*sin(time*.5+dir.x*14.+dir.z*10.);
    float glitter=0.;
    for(int i=0;i<3;i++){float seed=float(i)*2.13;vec2 star=vec2(.5+.8*sin(seed*1.7+time*.2+p.x*.5),.5+.8*cos(seed*2.3+time*.15+p.y*.5));float size=max(.01+.02*sin(seed*3.1+time*.3),.002);float d=length(texCoord-star);glitter+=exp(-d*d/(2.*size*size))*.6;}
    float mixA=.5+.5*sin(time*.06+p.x*1.2+p.y*.8+juice*1.5),mixB=.5+.5*cos(time*.08+p.x*.9-p.y*1.1+juice*2.);
    vec3 color=mix(mix(uNebColor1.rgb,uNebColor2.rgb,mixA),mix(uNebColor2.rgb,vec3(1.,.9,.8),.3),mixB);
    float hot=exp(-abs(juice-.4)*6.)*.6; color+=vec3(1.,.95,.7)*hot+uStarColor.rgb*glitter*.8+vec3(.9,.8,1.)*exp(-juice*3.)*.2;
    float energy=juice*1.3+hot*.3+glitter*.4; vec3 sky=mix(uSkyHorizon.rgb,uSkyZenith.rgb,smoothstep(0.,.85,up));
    vec3 result=sky*.22+color*energy*uSettings.x; float alpha=clamp(energy*1.5,0.,1.)*uSettings.y*horizon;
    if(alpha<.01)discard; fragColor=vec4(clamp(result,0.,1.),alpha);
}
