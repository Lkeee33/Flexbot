package com.amazonaws.util;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import java.util.Collection;

/* JADX INFO: loaded from: classes18.dex */
public class ValidationUtils {
    public static void assertAllAreNull(String str, Object... objArr) {
        for (Object obj : objArr) {
            if (obj != null) {
                throw new IllegalArgumentException(str);
            }
        }
    }

    public static int assertIsPositive(int i2, String str) {
        if (i2 > 0) {
            return i2;
        }
        throw new IllegalArgumentException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " must be positive"));
    }

    public static <T extends Collection<?>> T assertNotEmpty(T t2, String str) {
        assertNotNull(t2, str);
        if (t2.isEmpty()) {
            throw new IllegalArgumentException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " cannot be empty"));
        }
        return t2;
    }

    public static <T> T[] assertNotEmpty(T[] tArr, String str) {
        assertNotNull(tArr, str);
        if (tArr.length != 0) {
            return tArr;
        }
        throw new IllegalArgumentException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " cannot be empty"));
    }

    public static <T> T assertNotNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new IllegalArgumentException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " cannot be null"));
    }

    public static void assertParameterNotNull(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static String assertStringNotEmpty(String str, String str2) {
        assertNotNull(str, str2);
        if (str.isEmpty()) {
            throw new IllegalArgumentException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str2, " cannot be empty"));
        }
        return str;
    }
}
