package com.zenya.check;

import com.zenya.module.modules.render.FacingSwingPose;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;

/** Checks repeated mining loops and both hand poses without a running client. */
public final class FacingSwingCheck {
    public static void main(String[] args) {
        for (String mode : new String[]{"Facing Slice", "Velvet Slice", "Arc Slice", "Recoil Slice", "Float Slice"}) {
            for (int side : new int[]{-1,1}) for (boolean off : new boolean[]{false,true})
                for (boolean mining : new boolean[]{false,true}) {
                    Matrix4f first = pose(mode,side,off,mining,0);
                    Matrix4f last = pose(mode,side,off,mining,1);
                    if (!first.equals(last,.00001f)) throw new AssertionError("Loop seam: " + mode);
                    if (first.equals(pose(mode,side,off,mining,.25f),.001f)) throw new AssertionError("No swing: " + mode);
                    Matrix4f previous = first;
                    for (int i=1;i<=240;i++) {
                        Matrix4f next = pose(mode,side,off,mining,i/240f);
                        if (!next.isFinite()) throw new AssertionError("Invalid pose: " + mode);
                        float[] a = previous.get(new float[16]), b = next.get(new float[16]);
                        for (int j=0;j<16;j++) if(Math.abs(a[j]-b[j])>.12f)
                            throw new AssertionError("Frame discontinuity: " + mode);
                        previous = next;
                    }
                }
        }
        if(pose("Facing Slice",1,false,false,0).equals(pose("Facing Slice",1,true,false,0),.001f))
            throw new AssertionError("Hands need distinct resting poses");
        System.out.println("Facing swings: five modes, both arms, separate hand poses, finite transforms and seamless attack/mining loops passed.");
    }
    private static Matrix4f pose(String mode,int side,boolean off,boolean mining,float p) {
        MatrixStack matrices = new MatrixStack();
        FacingSwingPose.apply(matrices,mode,side,off,true,off,mining,p,.9f);
        return new Matrix4f(matrices.peek().getPositionMatrix());
    }
}
