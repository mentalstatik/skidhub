package com.zenya.utils.renderer;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.*;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import java.awt.Color;

/** Reuses a single small vertex buffer; smoothly shaded billboards test against terrain depth. */
public final class WorldParticleRenderer implements AutoCloseable {
    private static final RenderLayer LAYER = RenderLayer.of("frost_world_stars", RenderSetup.builder(
            RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
                    .withLocation("pipeline/frost_world_stars").withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                    .withDepthWrite(false).withCull(false).build()).translucent().build());
    private final BufferAllocator allocator=new BufferAllocator(128*1024);
    private final VertexConsumerProvider.Immediate immediate=VertexConsumerProvider.immediate(allocator);
    private final Matrix4f inverse=new Matrix4f();
    private final Vector3f right=new Vector3f(), up=new Vector3f(), forward=new Vector3f();
    private MatrixStack.Entry matrix;
    private VertexConsumer vertices;

    public void begin(MatrixStack matrices) {
        matrix=matrices.peek(); inverse.set(matrix.getPositionMatrix()).invert();
        inverse.transformDirection(right.set(1,0,0)).normalize();
        inverse.transformDirection(up.set(0,1,0)).normalize();
        inverse.transformDirection(forward.set(0,0,-1)).normalize();
        vertices=null;
    }
    public boolean inFront(double x,double y,double z){return x*forward.x+y*forward.y+z*forward.z>-.2;}
    public void star(double x,double y,double z,double size,Color color,float opacity,boolean star){
        if(vertices==null)vertices=immediate.getBuffer(LAYER);
        int alpha=Math.clamp(Math.round(color.getAlpha()*opacity),0,255);
        int rgb=color.getRGB()&0xffffff;
        int center=(Math.round(alpha*.65f)<<24)|rgb;
        for(int i=0;i<10;i++){
            double a=i*Math.PI/5,b=(i+1)*Math.PI/5;
            vertex(x,y,z,0,0,center);
            vertex(x,y,z,Math.cos(a)*size*3.3,Math.sin(a)*size*3.3,rgb);
            vertex(x,y,z,Math.cos(b)*size*3.3,Math.sin(b)*size*3.3,rgb);
            vertex(x,y,z,0,0,center);
        }
        int core=(alpha<<24)|(((color.getRed()+255)/2)<<16)|(((color.getGreen()+255)/2)<<8)|((color.getBlue()+255)/2);
        double length=size*(star?1.8:.65),width=size*(star?.22:.65);
        diamond(x,y,z,length,width,core,rgb);
        if(star)diamond(x,y,z,width,length,core,rgb);
    }
    private void diamond(double x,double y,double z,double sx,double sy,int center,int edge){
        for(int i=0;i<4;i++){
            int j=(i+1)&3;
            double ax=i==0?-sx:i==2?sx:0, ay=i==1?sy:i==3?-sy:0;
            double bx=j==0?-sx:j==2?sx:0, by=j==1?sy:j==3?-sy:0;
            vertex(x,y,z,0,0,center);vertex(x,y,z,ax,ay,edge);
            vertex(x,y,z,bx,by,edge);vertex(x,y,z,0,0,center);
        }
    }
    /**
     * A real five-point star silhouette with softly rounded tips, filled bright like the classic
     * star icon, plus a layered glow that radiates from the star body itself (Target ESP style).
     */
    public void roundedStar(double x,double y,double z,double size,Color color,float opacity,double spin){
        if(vertices==null)vertices=immediate.getBuffer(LAYER);
        float op=Math.clamp(opacity,0f,1f);
        if(op<.01f)return;
        halo(x,y,z,size*3.6f,color,op*.10f);
        halo(x,y,z,size*2.5f,color,op*.17f);
        halo(x,y,z,size*1.7f,color,op*.26f);
        starBody(x,y,z,size,color,op,spin);
        halo(x,y,z,size*.8f,mixTowardWhite(color,.7f),op*.30f);
    }
    /** Twenty-vertex star outline fanned from the center: rounded shoulders, inset apex, inner valleys. */
    private void starBody(double x,double y,double z,double size,Color color,float op,double spin){
        int rgb=color.getRGB()&0xffffff;
        int bodyA=Math.round(op*214);
        int coreA=Math.round(op*255);
        int body=(bodyA<<24)|rgb;
        int apex=(coreA<<24)|(mixTowardWhite(color,.42f).getRGB()&0xffffff);
        int center=(coreA<<24)|(mixTowardWhite(color,.72f).getRGB()&0xffffff);
        double inner=size*.475, shoulder=.085;
        double base=spin-Math.PI/2;
        double[] px=new double[20], py=new double[20];
        int[] pc=new int[20];
        for(int p=0;p<5;p++){
            double tip=base+p*2*Math.PI/5;
            int o=p*4;
            px[o]=Math.cos(tip-shoulder)*size; py[o]=Math.sin(tip-shoulder)*size; pc[o]=body;
            px[o+1]=Math.cos(tip)*size*.94; py[o+1]=Math.sin(tip)*size*.94; pc[o+1]=apex;
            px[o+2]=Math.cos(tip+shoulder)*size; py[o+2]=Math.sin(tip+shoulder)*size; pc[o+2]=body;
            px[o+3]=Math.cos(tip+Math.PI/5)*inner; py[o+3]=Math.sin(tip+Math.PI/5)*inner; pc[o+3]=body;
        }
        for(int i=0;i<20;i++){
            int j=(i+1)%20;
            vertex(x,y,z,0,0,center);
            vertex(x,y,z,px[i],py[i],pc[i]);
            vertex(x,y,z,px[j],py[j],pc[j]);
            vertex(x,y,z,0,0,center);
        }
    }
    /** Radial-gradient disc: bright center fading to fully transparent at the rim. */
    private void halo(double x,double y,double z,double radius,Color color,float opacity){
        float op=Math.clamp(opacity,0f,1f);
        if(op<.01f)return;
        int rgb=color.getRGB()&0xffffff;
        int center=(Math.round(op*255)<<24)|rgb;
        for(int i=0;i<12;i++){
            double a=i*Math.PI/6,b=(i+1)*Math.PI/6;
            vertex(x,y,z,0,0,center);
            vertex(x,y,z,Math.cos(a)*radius,Math.sin(a)*radius,rgb);
            vertex(x,y,z,Math.cos(b)*radius,Math.sin(b)*radius,rgb);
            vertex(x,y,z,0,0,center);
        }
    }
    private static Color mixTowardWhite(Color c,float amount){
        return new Color(
                Math.round(c.getRed()+(255-c.getRed())*amount),
                Math.round(c.getGreen()+(255-c.getGreen())*amount),
                Math.round(c.getBlue()+(255-c.getBlue())*amount),
                255);
    }
    private void vertex(double x,double y,double z,double dx,double dy,int color){
        vertices.vertex(matrix,(float)(x+right.x*dx+up.x*dy),(float)(y+right.y*dx+up.y*dy),(float)(z+right.z*dx+up.z*dy)).color(color);
    }
    public void flush(){if(vertices!=null)immediate.draw();vertices=null;}
    @Override public void close(){allocator.close();}
}
