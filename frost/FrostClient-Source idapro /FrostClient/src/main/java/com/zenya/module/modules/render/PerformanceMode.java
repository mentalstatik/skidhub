package com.zenya.module.modules.render;

import com.zenya.module.Module;
import com.zenya.module.Category;
import net.minecraft.block.*;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.particle.ParticlesMode;

/** Reversible render-only reductions; does not change collision or world blocks. */
public final class PerformanceMode extends Module {
    private static final java.util.Set<String> EFFECTS=java.util.Set.of("Sky Shaders","World Particles","Item Glow","Firework ESP","Auto Crystal");
    private static PerformanceMode instance;
    private boolean ao, shadows;
    private CloudRenderMode clouds;
    private ParticlesMode particles;
    private boolean saved;
    private Object irisConfig;
    private java.lang.reflect.Method irisToggle;
    private boolean restoreShaders;
    public PerformanceMode(){super("Performance Mode",Category.RENDER);instance=this;setDescription("Disables decorative effects, sky, plants and smooth block shading; restores graphics options when disabled.");}
    public static boolean active(){return instance!=null && instance.isEnabled();}
    @Override public void onEnable(){
        if(mc.options==null)return;
        ao=mc.options.getAo().getValue();shadows=mc.options.getEntityShadows().getValue();
        clouds=mc.options.getCloudRenderMode().getValue();particles=mc.options.getParticles().getValue();saved=true;
        mc.options.getAo().setValue(false);mc.options.getEntityShadows().setValue(false);
        mc.options.getCloudRenderMode().setValue(CloudRenderMode.OFF);mc.options.getParticles().setValue(ParticlesMode.MINIMAL);
        disableShaderPack();
        if(mc.worldRenderer!=null)mc.worldRenderer.reload();
    }
    @Override public void onDisable(){
        if(restoreShaders && irisConfig!=null)try{irisToggle.invoke(irisConfig,true);}
        catch(ReflectiveOperationException e){com.zenya.ZenyaClient.LOGGER.warn("Unable to restore Iris shaders",e);}
        restoreShaders=false;irisConfig=null;irisToggle=null;
        if(saved && mc.options!=null){mc.options.getAo().setValue(ao);mc.options.getEntityShadows().setValue(shadows);
            mc.options.getCloudRenderMode().setValue(clouds);mc.options.getParticles().setValue(particles);saved=false;}
        if(mc.worldRenderer!=null)mc.worldRenderer.reload();
    }
    private void disableShaderPack(){
        if(!net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("iris"))return;
        try{
            Class<?> api=Class.forName("net.irisshaders.iris.api.v0.IrisApi");
            Object instance=api.getMethod("getInstance").invoke(null);
            irisConfig=api.getMethod("getConfig").invoke(instance);
            Class<?> config=Class.forName("net.irisshaders.iris.api.v0.IrisApiConfig");
            restoreShaders=(Boolean)config.getMethod("areShadersEnabled").invoke(irisConfig);
            irisToggle=config.getMethod("setShadersEnabledAndApply",boolean.class);
            if(restoreShaders)irisToggle.invoke(irisConfig,false);
        }catch(ReflectiveOperationException | LinkageError e){
            restoreShaders=false;irisConfig=null;irisToggle=null;
            com.zenya.ZenyaClient.LOGGER.warn("Iris shader control unavailable; vanilla performance reductions remain active",e);
        }
    }
    public static BlockState filter(BlockState state){
        if(!active())return state;
        Block b=state.getBlock();
        return b==Blocks.SHORT_GRASS || b==Blocks.TALL_GRASS || b==Blocks.FERN || b==Blocks.LARGE_FERN
                || b==Blocks.KELP || b==Blocks.KELP_PLANT || b==Blocks.SEAGRASS || b==Blocks.TALL_SEAGRASS
                || b instanceof CoralBlock || b instanceof CoralFanBlock || b instanceof CoralWallFanBlock
                || b==Blocks.REDSTONE_WIRE || b==Blocks.REPEATER || b==Blocks.COMPARATOR
                || b==Blocks.REDSTONE_TORCH || b==Blocks.REDSTONE_WALL_TORCH
                || b==Blocks.PISTON || b==Blocks.STICKY_PISTON || b==Blocks.PISTON_HEAD || b==Blocks.MOVING_PISTON
                || b==Blocks.FIRE || b==Blocks.SOUL_FIRE ? Blocks.AIR.getDefaultState() : state;
    }
    public static boolean skipEffect(Module module){
        if(!active())return false;
        return EFFECTS.contains(module.getName());
    }
}
