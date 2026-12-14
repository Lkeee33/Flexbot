package org.apache.commons.math3.random;

import java.io.Serializable;

/* JADX INFO: loaded from: classes20.dex */
public abstract class BitsStreamGenerator implements RandomGenerator, Serializable {
    private static final long serialVersionUID = 20130104;

    public abstract int next(int i2);
}
