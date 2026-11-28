package com.zenya.module.modules.render;

import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public final class TotemParticles extends VisualModule {
    private final Setting<Integer> amount = new Setting<>("Particles", 24, 8, 64);
    private final Setting<Float> duration = new Setting<>("Duration", 1.25f, .4f, 3f);
    private final List<Burst> bursts = new ArrayList<>();
    private record Burst(Vec3d origin, long born, Vec3d[] directions) {}

    public TotemParticles() {
        super("Totem Particles");
        setDescription("Bright custom particles burst from players when a totem activates.");
        addSetting(amount); addSetting(duration);
    }
    @Override public void onPacketReceive(Packet<?> packet) {
        if (!(packet instanceof EntityStatusS2CPacket status) || status.getStatus()!=35 || mc.world==null) return;
        Entity entity=status.getEntity(mc.world); if(entity==null)return;
        Random random=new Random(entity.getId()*73L+entity.age); Vec3d[] directions=new Vec3d[amount.getValue()];
        for(int i=0;i<directions.length;i++){
            double a=random.nextDouble()*Math.PI*2, y=random.nextDouble()*1.5-.25, r=.3+random.nextDouble()*.7;
            directions[i]=new Vec3d(Math.cos(a)*r,y,Math.sin(a)*r);
        }
        if(bursts.size()>=12)bursts.removeFirst(); bursts.add(new Burst(entity.getEntityPos().add(0,entity.getHeight()*.5,0),System.nanoTime(),directions));
    }
    @Override public void onRender(MatrixStack matrices,float tickDelta){
        if(bursts.isEmpty()||RenderUtils.getCamera()==null)return; long now=System.nanoTime(); double life=duration.getValue()*1e9;
        Vec3d camera=RenderUtils.getCameraPos(RenderUtils.getCamera()); var batch=RenderUtils.beginVisualBatch(matrices); Iterator<Burst> it=bursts.iterator();
        while(it.hasNext()){Burst burst=it.next();float p=(float)((now-burst.born())/life);if(p>=1){it.remove();continue;}float fade=(1-p)*(1-p);
            for(Vec3d direction:burst.directions()){Vec3d q=burst.origin().add(direction.multiply(p*1.8)).add(0,-p*p*.7,0).subtract(camera);VisualGeometry.glow(batch,q,.035*(1-p),tint(fade));}}
        batch.flush();
    }
    @Override public void onDisable(){bursts.clear();}
}
