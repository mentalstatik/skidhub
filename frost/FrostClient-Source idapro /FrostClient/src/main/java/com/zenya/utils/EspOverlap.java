package com.zenya.utils;

import com.zenya.module.ModuleManager;
import java.awt.Color;

/** Keeps nested ESPs as filled boxes while preventing stacked faces from becoming opaque. */
public final class EspOverlap {
    private EspOverlap() {}
    public static boolean active() {
        int enabled=0;
        for(String name:new String[]{"Block ESP","Block Entity Debug","Storage ESP"}) {
            var module=ModuleManager.INSTANCE.getModuleByName(name);
            if(module!=null && module.isEnabled()) enabled++;
        }
        return enabled>=2;
    }
    public static Color fill(Color color) {
        // The three ESPs use different, fixed box sizes and are painted from
        // the outside in. Their own alpha therefore remains authoritative:
        // zero is invisible and 255 is genuinely opaque.
        return color;
    }
    public static void box(RenderUtils.WorldBatch batch,double x1,double y1,double z1,double x2,double y2,double z2,
                           Color color,boolean layered) {
        if(!layered) {batch.renderCameraFacingBox(x1,y1,z1,x2,y2,z2,color);return;}
        if(color.getAlpha()==0) return;
        batch.renderCameraFacingBox(x1,y1,z1,x2,y2,z2,fill(color));
    }
}
