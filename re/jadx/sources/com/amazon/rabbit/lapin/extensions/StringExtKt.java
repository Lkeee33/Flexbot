package com.amazon.rabbit.lapin.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: StringExt.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"asPantherKey", "", "getAsPantherKey", "(Ljava/lang/String;)Ljava/lang/String;", "LapinCommon-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StringExtKt {
    public static final String getAsPantherKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt__StringsJVMKt.replace$default(str, '.', '_', false, 4, (Object) null);
    }
}
