package com.drdonut.offline;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class Crypto {

    private Crypto() {
    }

    public static byte[] decrypt(byte[] blob, byte[] key, String className) throws Exception {
        byte[] nonce = new byte[12];
        System.arraycopy(blob, 0, nonce, 0, 12);
        byte[] ct = new byte[blob.length - 12];
        System.arraycopy(blob, 12, ct, 0, ct.length);
        Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
        c.init(2, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, nonce));
        if (className != null) {
            c.updateAAD(className.getBytes("UTF-8"));
        }
        return c.doFinal(ct);
    }
}
