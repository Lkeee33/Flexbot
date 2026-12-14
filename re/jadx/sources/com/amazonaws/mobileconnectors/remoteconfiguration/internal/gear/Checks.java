package com.amazonaws.mobileconnectors.remoteconfiguration.internal.gear;

/* JADX INFO: loaded from: classes18.dex */
public final class Checks {
    private Checks() {
    }

    public static void checkArgument(boolean z2, String str) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }
}
