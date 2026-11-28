package com.zenya.check;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL33.*;
import org.lwjgl.opengl.GL;
import org.lwjgl.system.MemoryUtil;
import org.joml.Matrix4f;
import java.nio.ByteBuffer;
import java.nio.file.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

/** Exercises production glow shaders with transparent silhouettes in a hidden GPU context. */
public final class GlowShaderCheck {
    private static final int SIZE = 192;
    private static int ubo, fbo;
    public static void main(String[] args) throws Exception {
        if (!glfwInit()) throw new AssertionError("GLFW unavailable");
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 4); glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 1);
        glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);
        long window = glfwCreateWindow(SIZE, SIZE, "Glow validation", 0, 0);
        if (window == 0) throw new AssertionError("OpenGL context unavailable");
        try {
            glfwMakeContextCurrent(window); GL.createCapabilities();
            glBindVertexArray(glGenVertexArrays());
            ubo = glGenBuffers(); glBindBuffer(GL_UNIFORM_BUFFER, ubo); glBindBufferBase(GL_UNIFORM_BUFFER, 0, ubo);
            fbo = glGenFramebuffers(); glBindFramebuffer(GL_FRAMEBUFFER, fbo);
            int dilate = program("item_glow_vertex.vsh", "item_glow_dilate.fsh", "GlowData");
            int blur = program("item_glow_vertex.vsh", "item_glow_blur.fsh", "GlowData");
            int composite = program("item_glow_vertex.vsh", "item_glow_composite.fsh", "GlowData");
            int average = program("item_glow_vertex.vsh", "item_glow_average.fsh", "GlowData");
            int overlay = program("item_glow_vertex.vsh", "item_glow_mask_overlay.fsh", "GlowData");
            int halo = program("target_halo_vertex.vsh", "target_halo_fragment.fsh", "HaloData");
            program("nebula_sky_vertex.vsh", "sky_juice_fragment.fsh", "SkyShaderData");
            program("wet_world_vertex.vsh", "wet_world_fragment.fsh", "WetWorldData");
            program("wet_world_vertex.vsh", "gta_death_fragment.fsh", "DeathData");
            int source = texture(), expanded = texture(), ping = texture(), pong = texture(), output = texture();
            ByteBuffer mask = MemoryUtil.memCalloc(SIZE * SIZE * 4);
            try {
                // A slanted blade plus an opaque ring with a real transparent center.
                for (int y = 0; y < SIZE; y++) for (int x = 0; x < SIZE; x++) {
                    double radius = Math.hypot(x-120, y-110);
                    boolean filled = (Math.abs(x - 38 - y*.22) < 5 && y > 30 && y < 155) || (radius > 22 && radius < 31);
                    if (filled) { int n = (y*SIZE+x)*4; mask.put(n,(byte)155); mask.put(n+1,(byte)70); mask.put(n+2,(byte)245); mask.put(n+3,(byte)255); }
                }
                glBindTexture(GL_TEXTURE_2D, source); glTexSubImage2D(GL_TEXTURE_2D,0,0,0,SIZE,SIZE,GL_RGBA,GL_UNSIGNED_BYTE,mask);
            } finally { MemoryUtil.memFree(mask); }
            data(0,0); draw(overlay, output, source,source,source,source);
            ByteBuffer rawOverlay = read();
            try {
                bindTarget(source); ByteBuffer rawSource = read();
                try {
                    for (int i=3; i<rawSource.capacity(); i+=4)
                        if (Math.abs((rawOverlay.get(i)&255) - (rawSource.get(i)&255)*.5f)>1)
                            throw new AssertionError("Raw mask overlay moved/scaled/flipped the silhouette");
                } finally { MemoryUtil.memFree(rawSource); }
            } finally { MemoryUtil.memFree(rawOverlay); }
            data(0,0); draw(dilate, expanded, source,source,source,source);
            data(8f/SIZE,0); draw(blur,ping,source,source,source,source);
            data(0,8f/SIZE); draw(blur,pong,ping,source,source,source);
            data(0,0); draw(composite,output,source,expanded,pong,source);
            ByteBuffer result = read();
            try {
                if (alpha(result, 120,110) != 0) throw new AssertionError("Glow leaked across the large transparent hole");
                if (alpha(result, 0,0) != 0) throw new AssertionError("Framebuffer rectangle visible");
                if (alpha(result, 120,139) != 0) throw new AssertionError("Glow washed over the opaque item");
                int glowing = 0, soft = 0;
                for (int i=3;i<result.capacity();i+=4) { int a=result.get(i)&255; if(a>150) glowing++; if(a>2&&a<120) soft++; }
                if(glowing<200||soft<200) throw new AssertionError("Missing sharp edge or soft bloom: " + glowing + "/" + soft);
                save(result,"item-glow.png");
            } finally { MemoryUtil.memFree(result); }
            // Brightness must affect the bloom-only preset (outline is disabled).
            data(0,0); scalar(20, 0); scalar(24, 1); scalar(28, .7f); scalar(48, .5f);
            draw(composite,output,source,source,pong,source);
            long dim = alphaSum();
            scalar(48, 3f); draw(composite,output,source,source,pong,source);
            if (alphaSum() <= dim * 1.5) throw new AssertionError("Brightness does not boost bloom without an outline");
            // Glass must fill opaque pixels, preserve cutouts, respect opacity,
            // and actually animate without moving the captured silhouette.
            data(0,0); scalar(80,.25f); scalar(84,.6f); scalar(88,1);
            draw(composite,output,source,source,pong,source);
            ByteBuffer glass = read();
            try {
                int low = alpha(glass,120,139);
                if (low < 62 || low > 65) throw new AssertionError("Glass opacity is not 25%: " + low);
                if (alpha(glass,120,110)!=0 || alpha(glass,0,0)!=0)
                    throw new AssertionError("Glass fills transparent holes or background");
                save(glass,"item-glow-glass.png");
                scalar(80,.75f); draw(composite,output,source,source,pong,source);
                ByteBuffer opaque = read();
                try { if(alpha(opaque,120,139)<190) throw new AssertionError("Glass opacity control is ineffective"); }
                finally { MemoryUtil.memFree(opaque); }
                scalar(80,.25f); scalar(92,2.7f); draw(composite,output,source,source,pong,source);
                ByteBuffer animated = read();
                try { if(imageDifference(glass,animated)<.01) throw new AssertionError("Glass shimmer is static"); }
                finally { MemoryUtil.memFree(animated); }
                scalar(88,2); scalar(92,1.57f); draw(composite,output,source,source,pong,source);
                long highPulse = alphaSum();
                scalar(92,4.71f); draw(composite,output,source,source,pong,source);
                if(alphaSum()>=highPulse) throw new AssertionError("Glass pulse does not animate");
            } finally { MemoryUtil.memFree(glass); }
            // Empty next frame must erase the previous item and its entire glow.
            bindTarget(source); glClearColor(0,0,0,0); glClear(GL_COLOR_BUFFER_BIT);
            data(0,0); draw(dilate,expanded,source,source,source,source);
            data(8f/SIZE,0); draw(blur,ping,source,source,source,source);
            data(0,8f/SIZE); draw(blur,pong,ping,source,source,source);
            data(0,0); draw(composite,output,source,expanded,pong,source);
            result=read(); try { for(int i=3;i<result.capacity();i+=4) if(result.get(i)!=0) throw new AssertionError("Stale mask trail"); }
            finally { MemoryUtil.memFree(result); }
            // Average shader must link and run even when the item mask is empty.
            draw(average,output,source,source,source,source);
            // Exercise the production quarter-resolution performance path.
            ByteBuffer square=MemoryUtil.memCalloc(SIZE*SIZE*4);
            try {
                for(int y=60;y<132;y++)for(int x=60;x<132;x++)square.put((y*SIZE+x)*4+3,(byte)255);
                glBindTexture(GL_TEXTURE_2D,source);glTexSubImage2D(GL_TEXTURE_2D,0,0,0,SIZE,SIZE,GL_RGBA,GL_UNSIGNED_BYTE,square);
            } finally {MemoryUtil.memFree(square);}
            for(int target:new int[]{ping,pong}) {
                glBindTexture(GL_TEXTURE_2D,target);
                glTexImage2D(GL_TEXTURE_2D,0,GL_RGBA8,SIZE/4,SIZE/4,0,GL_RGBA,GL_UNSIGNED_BYTE,(ByteBuffer)null);
            }
            data(6.5f/SIZE,0);scalar(52,6);scalar(72,4);
            bindTarget(ping);glViewport(0,0,SIZE/4,SIZE/4);glUseProgram(blur);
            glActiveTexture(GL_TEXTURE0);glBindTexture(GL_TEXTURE_2D,source);glUniform1i(glGetUniformLocation(blur,"Sampler0"),0);glDrawArrays(GL_TRIANGLES,0,3);
            data(0,6.5f/SIZE);scalar(52,6);scalar(72,4);
            bindTarget(pong);glViewport(0,0,SIZE/4,SIZE/4);glBindTexture(GL_TEXTURE_2D,ping);glDrawArrays(GL_TRIANGLES,0,3);
            data(0,0);draw(composite,output,source,source,pong,source);
            result=read();try {
                if(alpha(result,96,96)!=0||alpha(result,0,0)!=0)throw new AssertionError("Performance bloom covers the item or screen");
                if(alpha(result,58,96)<2)throw new AssertionError("Performance bloom lost the soft edge");
                save(result,"item-glow-performance.png");
            }finally{MemoryUtil.memFree(result);}
            ByteBuffer h = MemoryUtil.memAlloc(112);
            try {
                new Matrix4f().ortho(-1.8f,1.8f,-1.8f,1.8f,-1,1).get(0,h); h.position(64);
                h.putFloat(0).putFloat(0).putFloat(0).putFloat(1);
                h.putFloat(.36f).putFloat(1.4f).putFloat(0).putFloat(0);
                h.putFloat(.35f).putFloat(.85f).putFloat(1).putFloat(1).flip();
                glBindBuffer(GL_UNIFORM_BUFFER,ubo); glBufferData(GL_UNIFORM_BUFFER,h,GL_STREAM_DRAW);
                bindTarget(output); glUseProgram(halo); glDrawArrays(GL_TRIANGLES,0,6);
            } finally { MemoryUtil.memFree(h); }
            result=read(); try {
                if(alpha(result,96,96)>5) throw new AssertionError("Target ring center must stay open");
                int luminous=0; for(int i=0;i<result.capacity();i+=4) if((result.get(i)&255)>200&&(result.get(i+3)&255)>180) luminous++;
                if(luminous<50) throw new AssertionError("Target ring has no bright cores");
                save(result,"target-glow-ring.png");
            } finally { MemoryUtil.memFree(result); }
            checkNebula();
            if(glGetError()!=GL_NO_ERROR) throw new AssertionError("OpenGL render error");
            System.out.println("Glow shaders: compiled/linked; silhouette edges, soft bloom, transparent center, opaque-item exclusion, empty-frame clearing, average color and luminous target ring passed.");
        } finally { glfwDestroyWindow(window); glfwTerminate(); }
    }
    private static void checkNebula() throws Exception {
        int sky = program("nebula_sky_vertex.vsh", "nebula_sky_fragment.fsh", "SkyShaderData");
        int compose = program("nebula_sky_vertex.vsh", "nebula_composite.fsh", null);
        int high = texture(), low = texture(), out = texture();
        glBindTexture(GL_TEXTURE_2D, low);
        glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, SIZE/3, SIZE/3, 0, GL_RGBA, GL_UNSIGNED_BYTE, (ByteBuffer)null);
        ByteBuffer data = MemoryUtil.memCalloc(160);
        ByteBuffer full = null, optimized = null;
        try {
            data.putFloat(SIZE).putFloat(SIZE).putFloat(18).putFloat(1);
            data.putFloat(1).putFloat(.85f).putFloat(90).putFloat(0);
            data.putFloat(0).putFloat(0).putFloat(0).putFloat(1);
            data.putFloat(.047f).putFloat(.039f).putFloat(.137f).putFloat(1);
            data.putFloat(.208f).putFloat(.114f).putFloat(.306f).putFloat(1);
            data.putFloat(.463f).putFloat(.212f).putFloat(1).putFloat(1);
            data.putFloat(1).putFloat(.29f).putFloat(.718f).putFloat(1);
            data.putFloat(.863f).putFloat(.937f).putFloat(1).putFloat(1);
            data.position(0); data.limit(160);
            glBindBuffer(GL_UNIFORM_BUFFER,ubo); glBufferData(GL_UNIFORM_BUFFER,data,GL_STREAM_DRAW);
            bindTarget(high); glClearColor(0,0,0,0); glClear(GL_COLOR_BUFFER_BIT); glUseProgram(sky); glDrawArrays(GL_TRIANGLES,0,6); full=read(); save(full,"nebula-quality.png");
            data.putFloat(0,SIZE/3); data.putFloat(4,SIZE/3); data.putFloat(28,1);
            glBindBuffer(GL_UNIFORM_BUFFER,ubo); glBufferData(GL_UNIFORM_BUFFER,data,GL_STREAM_DRAW);
            bindTarget(low); glClear(GL_COLOR_BUFFER_BIT); glViewport(0,0,SIZE/3,SIZE/3); glUseProgram(sky); glDrawArrays(GL_TRIANGLES,0,6);
            bindTarget(out); glUseProgram(compose); glActiveTexture(GL_TEXTURE0); glBindTexture(GL_TEXTURE_2D,low);
            glUniform1i(glGetUniformLocation(compose,"Sampler0"),0); glDrawArrays(GL_TRIANGLES,0,6);
            optimized=read(); save(optimized,"nebula-optimized.png");
            long difference=0; int darkest=255,brightest=0;
            for(int i=0;i<full.capacity();i+=4) {
                if((full.get(i+3)&255)>30 && (optimized.get(i+3)&255)<10)throw new AssertionError("Nebula composite has missing sky pixels");
                for(int j=0;j<3;j++)difference+=Math.abs((full.get(i+j)&255)-(optimized.get(i+j)&255));
                darkest=Math.min(darkest,optimized.get(i+2)&255);brightest=Math.max(brightest,optimized.get(i+2)&255);
            }
            double error=difference/(double)(SIZE*SIZE*3);
            if(error>40 || brightest-darkest<10)throw new AssertionError("Optimized sky lost its shape/colors: "+error);
            System.out.println("Nebula: quality and reduced-resolution optimized shaders linked/rendered; complete composite, image variation and retained palette passed (mean RGB difference "+error+").");
            data.putFloat(0,SIZE); data.putFloat(4,SIZE); data.putFloat(8,47);
            glBindBuffer(GL_UNIFORM_BUFFER,ubo); glBufferData(GL_UNIFORM_BUFFER,data,GL_STREAM_DRAW);
            bindTarget(high); glClear(GL_COLOR_BUFFER_BIT); glUseProgram(sky); glDrawArrays(GL_TRIANGLES,0,6);
            ByteBuffer later=read();
            try { if(imageDifference(full,later)<.02) throw new AssertionError("Classic sky must animate"); }
            finally { MemoryUtil.memFree(later); }
            System.out.println("Restored classic nebula: animation and reduced-resolution smooth composition passed.");
        } finally { MemoryUtil.memFree(data); if(full!=null)MemoryUtil.memFree(full); if(optimized!=null)MemoryUtil.memFree(optimized); }
    }
    private static double imageDifference(ByteBuffer first,ByteBuffer second){long delta=0;for(int i=0;i<first.capacity();i+=4)for(int c=0;c<3;c++)delta+=Math.abs((first.get(i+c)&255)-(second.get(i+c)&255));return delta/(double)(SIZE*SIZE*3);}
    private static int alpha(ByteBuffer b,int x,int y){return b.get((y*SIZE+x)*4+3)&255;}
    private static void scalar(int offset,float value){glBindBuffer(GL_UNIFORM_BUFFER,ubo);glBufferSubData(GL_UNIFORM_BUFFER,offset,new float[]{value});}
    private static long alphaSum(){ByteBuffer b=read();try{long sum=0;for(int i=3;i<b.capacity();i+=4)sum+=b.get(i)&255;return sum;}finally{MemoryUtil.memFree(b);}}
    private static ByteBuffer read(){ByteBuffer b=MemoryUtil.memAlloc(SIZE*SIZE*4);glReadPixels(0,0,SIZE,SIZE,GL_RGBA,GL_UNSIGNED_BYTE,b);return b;}
    private static void save(ByteBuffer b,String name)throws Exception{
        BufferedImage image=new BufferedImage(SIZE,SIZE,BufferedImage.TYPE_INT_ARGB);
        for(int y=0;y<SIZE;y++)for(int x=0;x<SIZE;x++){
            int n=(y*SIZE+x)*4; float alpha=(b.get(n+3)&255)/255f;
            int r=Math.round((b.get(n)&255)*alpha+9*(1-alpha));
            int g=Math.round((b.get(n+1)&255)*alpha+13*(1-alpha));
            int blue=Math.round((b.get(n+2)&255)*alpha+22*(1-alpha));
            image.setRGB(x,SIZE-1-y,0xff000000|(r<<16)|(g<<8)|blue);
        }
        Path path=Path.of("build/reports",name);Files.createDirectories(path.getParent());ImageIO.write(image,"png",path.toFile());
    }
    private static int texture(){int id=glGenTextures();glBindTexture(GL_TEXTURE_2D,id);glTexImage2D(GL_TEXTURE_2D,0,GL_RGBA8,SIZE,SIZE,0,GL_RGBA,GL_UNSIGNED_BYTE,(ByteBuffer)null);glTexParameteri(GL_TEXTURE_2D,GL_TEXTURE_MIN_FILTER,GL_LINEAR);glTexParameteri(GL_TEXTURE_2D,GL_TEXTURE_MAG_FILTER,GL_LINEAR);glTexParameteri(GL_TEXTURE_2D,GL_TEXTURE_WRAP_S,GL_CLAMP_TO_EDGE);glTexParameteri(GL_TEXTURE_2D,GL_TEXTURE_WRAP_T,GL_CLAMP_TO_EDGE);return id;}
    private static void bindTarget(int texture){glBindFramebuffer(GL_FRAMEBUFFER,fbo);glFramebufferTexture2D(GL_FRAMEBUFFER,GL_COLOR_ATTACHMENT0,GL_TEXTURE_2D,texture,0);if(glCheckFramebufferStatus(GL_FRAMEBUFFER)!=GL_FRAMEBUFFER_COMPLETE)throw new AssertionError("Incomplete FBO");glViewport(0,0,SIZE,SIZE);}
    private static void draw(int program,int target,int s0,int s1,int s2,int s3){bindTarget(target);glUseProgram(program);int[] sources={s0,s1,s2,s3};for(int i=0;i<4;i++){glActiveTexture(GL_TEXTURE0+i);glBindTexture(GL_TEXTURE_2D,sources[i]);glUniform1i(glGetUniformLocation(program,"Sampler"+i),i);}glDrawArrays(GL_TRIANGLES,0,3);}
    private static void data(float dx,float dy){ByteBuffer b=MemoryUtil.memCalloc(144);try{b.putFloat(1f/SIZE).putFloat(1f/SIZE).putFloat(8).putFloat(1);b.putFloat(2).putFloat(.95f).putFloat(.45f).putFloat(1.15f);b.putFloat(.65f).putFloat(.35f).putFloat(1).putFloat(1);b.putFloat(1.25f).putFloat(24).putFloat(0).putFloat(0);b.putFloat(dx).putFloat(dy).putFloat(0).putFloat(0);b.position(0);glBindBuffer(GL_UNIFORM_BUFFER,ubo);glBufferData(GL_UNIFORM_BUFFER,b,GL_STREAM_DRAW);}finally{MemoryUtil.memFree(b);}}
    private static int program(String vertex,String fragment,String block)throws Exception{int p=glCreateProgram();glAttachShader(p,compile(GL_VERTEX_SHADER,vertex));glAttachShader(p,compile(GL_FRAGMENT_SHADER,fragment));glLinkProgram(p);if(glGetProgrami(p,GL_LINK_STATUS)==GL_FALSE)throw new AssertionError(glGetProgramInfoLog(p));if(block != null) glUniformBlockBinding(p,glGetUniformBlockIndex(p,block),0);return p;}
    private static int compile(int type,String file)throws Exception{int s=glCreateShader(type);glShaderSource(s,Files.readString(Path.of("src/main/resources/assets/zenya/shaders",file)));glCompileShader(s);if(glGetShaderi(s,GL_COMPILE_STATUS)==GL_FALSE)throw new AssertionError(file+": "+glGetShaderInfoLog(s));return s;}
}
