package com.drdonut.secured;

import com.drdonut.license.ProtectedFeature;
import org.slf4j.Logger;

public final class SecuredFeature implements ProtectedFeature {

    @Override
    public String name() {
        return "SecuredFeature";
    }

    @Override
    public void activate(Logger logger) {
        logger.info("[secured] protected content decrypted and running — license valid ✔");
    }
}
