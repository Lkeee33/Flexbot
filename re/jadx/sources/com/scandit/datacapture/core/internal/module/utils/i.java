package com.scandit.datacapture.core.internal.module.utils;

/* JADX INFO: loaded from: classes19.dex */
public abstract class i {
    public static final int a(int i2, Object obj) {
        return (i2 * 31) + (obj != null ? obj.hashCode() : 0);
    }
}
