package com.amazon.ion;

import com.amazon.ion.shaded_.do_not_use.kotlin.jvm.internal.Intrinsics;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;

/* JADX INFO: compiled from: _Private_Trampoline.kt */
/* JADX INFO: loaded from: classes24.dex */
public final class _Private_TrampolineKt {
    public static final String printTimestamp(Timestamp timestamp, int i2) {
        Intrinsics.checkNotNullParameter(timestamp, KirchhoffDaoConstants.COLUMN_TIMESTAMP);
        String string = timestamp.toString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
