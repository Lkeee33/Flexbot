package com.scandit.datacapture.id.internal.module;

import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.id.data.DateResult;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateExtensions.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DateExtensionsKt {
    public static final DateResult toDateResult(NativeDate nativeDate) {
        Intrinsics.checkNotNullParameter(nativeDate, "<this>");
        int iDay = nativeDate.day();
        int iMonth = nativeDate.month();
        return new DateResult(nativeDate.year(), iDay != 0 ? Integer.valueOf(iDay) : null, iMonth != 0 ? Integer.valueOf(iMonth) : null);
    }
}
