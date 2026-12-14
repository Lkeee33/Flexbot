package org.jmrtd.cbeff;

import org.jmrtd.cbeff.BiometricDataBlock;

/* JADX INFO: loaded from: classes21.dex */
public class SimpleCBEFFInfo<B extends BiometricDataBlock> implements CBEFFInfo<B> {
    private B bdb;

    public SimpleCBEFFInfo(B b2) {
        this.bdb = b2;
    }

    public B getBiometricDataBlock() {
        return this.bdb;
    }
}
