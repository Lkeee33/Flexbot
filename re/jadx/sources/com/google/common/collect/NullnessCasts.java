package com.google.common.collect;

/* JADX INFO: loaded from: classes12.dex */
public final class NullnessCasts {
    private NullnessCasts() {
    }

    public static <T> T uncheckedCastNullableTToT(T t2) {
        return t2;
    }

    public static <T> T unsafeNull() {
        return null;
    }
}
