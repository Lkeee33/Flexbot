package com.google.crypto.tink.internal;

import android.os.Build;

/* JADX INFO: loaded from: classes12.dex */
public final class BuildDispatchedCode {
    private BuildDispatchedCode() {
    }

    public static Integer getApiLevel() {
        return Integer.valueOf(Build.VERSION.SDK_INT);
    }
}
