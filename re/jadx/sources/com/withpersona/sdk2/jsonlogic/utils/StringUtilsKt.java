package com.withpersona.sdk2.jsonlogic.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* JADX INFO: compiled from: StringUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class StringUtilsKt {
    public static final double getDoubleOrZero(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str);
        if (doubleOrNull != null) {
            return doubleOrNull.doubleValue();
        }
        return 0.0d;
    }

    public static final int getIntOrZero(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return (int) getDoubleOrZero(str);
    }

    public static final long getLongOrZero(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return (long) getDoubleOrZero(str);
    }
}
