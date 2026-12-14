package com.nimbusds.jose.shaded.gson.internal;

/* JADX INFO: loaded from: classes17.dex */
public final class GsonPreconditions {
    private GsonPreconditions() {
        throw new UnsupportedOperationException();
    }

    public static void checkArgument(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    @Deprecated
    public static <T> T checkNotNull(T t2) {
        t2.getClass();
        return t2;
    }
}
