package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.awt.Color;

/** Humorous wireframe player cosmetic adapted to Frost's batched renderer. */
public final class PenisESP extends Module {
    private final Setting<Double> length = new Setting<>("Length", 1.0, .1, 2.0);
    private final Setting<Double> thickness = new Setting<>("Thickness", .07, .02, .20);
    private final Setting<Double> ballSize = new Setting<>("Ball Size", .14, .05, .30);
    private final Setting<Integer> quality = new Setting<>("Quality", 18, 10, 32);
    private final Setting<Color> bodyColor = new Setting<>("Body Color", new Color(255, 182, 193, 220));
    private final Setting<Color> tipColor = new Setting<>("Tip Color", new Color(255, 105, 180, 230));
    public PenisESP(){super("Penis ESP", Category.VISUAL); setDescription("Draws a humorous batched wireframe cosmetic on players.");
        addSetting(length);addSetting(thickness);addSetting(ballSize);addSetting(quality);addSetting(bodyColor);addSetting(tipColor);}
    @Override public void onRender(MatrixStack matrices,float delta){
        if(mc.player==null||mc.world==null||RenderUtils.getCamera()==null)return;
        Vec3d camera=RenderUtils.getCameraPos(RenderUtils.getCamera()); var batch=RenderUtils.beginVisualBatch(matrices);
        for(PlayerEntity player:mc.world.getPlayers()){
            if(player==mc.player||!player.isAlive()||player.isInvisible()||player.squaredDistanceTo(mc.player)>4096)continue;
            Vec3d position=player.getLerpedPos(delta).subtract(camera);
            double yaw=Math.toRadians(-MathHelper.lerpAngleDegrees(delta,player.lastYaw,player.getYaw()));
            Vec3d forward=new Vec3d(Math.sin(yaw),0,Math.cos(yaw)); Vec3d side=new Vec3d(forward.z,0,-forward.x);
            double ball=ballSize.getValue(); Vec3d base=position.add(0,player.getHeight()/2.4,0);
            sphere(batch,base.add(side.multiply(ball*.9)),ball,quality.getValue(),bodyColor.getValue());
            sphere(batch,base.subtract(side.multiply(ball*.9)),ball,quality.getValue(),bodyColor.getValue());
            Vec3d start=base.add(forward.multiply(.1+ball*.5)).add(0,ball*.15,0),end=start.add(forward.multiply(length.getValue()));
            cylinder(batch,start,end,forward,thickness.getValue(),quality.getValue(),bodyColor.getValue());
            sphere(batch,end,ball*.75,quality.getValue(),tipColor.getValue());
        }batch.flush();
    }
    private static void cylinder(RenderUtils.WorldBatch b,Vec3d start,Vec3d end,Vec3d forward,double r,int n,Color c){Vec3d side=new Vec3d(forward.z,0,-forward.x),up=new Vec3d(0,1,0);for(int i=0;i<n;i++){double a=i*Math.PI*2/n,d=(i+1)*Math.PI*2/n;Vec3d oa=side.multiply(Math.cos(a)*r).add(up.multiply(Math.sin(a)*r)),ob=side.multiply(Math.cos(d)*r).add(up.multiply(Math.sin(d)*r));b.renderLine(c,start.add(oa),start.add(ob),1f);b.renderLine(c,end.add(oa),end.add(ob),1f);if((i&1)==0)b.renderLine(c,start.add(oa),end.add(oa),1f);}}
    private static void sphere(RenderUtils.WorldBatch b,Vec3d center,double r,int n,Color c){for(int ring=-1;ring<=1;ring++){double y=ring*r*.5,rr=Math.sqrt(Math.max(0,r*r-y*y));for(int i=0;i<n;i++){double a=i*Math.PI*2/n,d=(i+1)*Math.PI*2/n;b.renderLine(c,center.add(Math.cos(a)*rr,y,Math.sin(a)*rr),center.add(Math.cos(d)*rr,y,Math.sin(d)*rr),1f);}}for(int i=0;i<n;i+=Math.max(1,n/6)){double lon=i*Math.PI*2/n;for(int j=0;j<n;j++){double a=-Math.PI/2+j*Math.PI/n,d=-Math.PI/2+(j+1)*Math.PI/n;b.renderLine(c,center.add(Math.cos(lon)*Math.cos(a)*r,Math.sin(a)*r,Math.sin(lon)*Math.cos(a)*r),center.add(Math.cos(lon)*Math.cos(d)*r,Math.sin(d)*r,Math.sin(lon)*Math.cos(d)*r),1f);}}}
}
