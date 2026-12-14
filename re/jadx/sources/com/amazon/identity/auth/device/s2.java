package com.amazon.identity.auth.device;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class s2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static s2 f2355b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2356a = 130050002;

    private s2() {
    }

    public static synchronized s2 a() {
        s2 s2Var = f2355b;
        if (s2Var != null) {
            return s2Var;
        }
        s2 s2Var2 = new s2();
        f2355b = s2Var2;
        return s2Var2;
    }

    public static String b() {
        return String.valueOf(a().f2356a);
    }

    public final String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(" / MAPAndroidLib-1.3.49836.0", this.f2356a, new StringBuilder());
    }
}
