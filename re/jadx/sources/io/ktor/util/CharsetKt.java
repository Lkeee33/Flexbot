package io.ktor.util;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Charset.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CharsetKt {
    public static final boolean isLowerCase(char c2) {
        return Character.toLowerCase(c2) == c2;
    }

    public static final char[] toCharArray(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        char[] cArr = new char[length];
        for (int i2 = 0; i2 < length; i2++) {
            cArr[i2] = str.charAt(i2);
        }
        return cArr;
    }
}
