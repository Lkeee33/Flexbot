package org.apache.http.util;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes20.dex */
public class Asserts {
    public static void check(boolean z2, String str) {
        if (!z2) {
            throw new IllegalStateException(str);
        }
    }

    public static void check(boolean z2, String str, Object obj) {
        if (!z2) {
            throw new IllegalStateException(String.format(str, obj));
        }
    }

    public static void check(boolean z2, String str, Object... objArr) {
        if (!z2) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }

    public static void notBlank(CharSequence charSequence, String str) {
        if (TextUtils.isBlank(charSequence)) {
            throw new IllegalStateException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " is blank"));
        }
    }

    public static void notEmpty(CharSequence charSequence, String str) {
        if (TextUtils.isEmpty(charSequence)) {
            throw new IllegalStateException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " is empty"));
        }
    }

    public static void notNull(Object obj, String str) {
        if (obj == null) {
            throw new IllegalStateException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " is null"));
        }
    }
}
