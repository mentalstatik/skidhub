package com.drdonut.module;

import com.drdonut.modules.AimAssist;

public interface AimAssistCompute {

    double[] computePixels(AimAssist deltaTime, double previousX, double previousY, double value);

    void reset();
}
