package com.withpersona.sdk2.jsonlogic.string;

import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: ReplaceMode.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ReplaceModeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String replace(String str, String str2, String str3, int i2) {
        return i2 > 0 ? replace(StringsKt__StringsJVMKt.replaceFirst$default(str, str2, str3, false, 4, (Object) null), str2, str3, i2 - 1) : str;
    }
}
