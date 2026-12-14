package com.withpersona.sdk2.jsonlogic.string;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplaceMode.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FewReplace extends ReplaceMode {
    public final ReplaceData replaceData;
    public final int times;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FewReplace(ReplaceData replaceData, int i2) {
        super(0);
        Intrinsics.checkNotNullParameter(replaceData, "replaceData");
        this.replaceData = replaceData;
        this.times = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ReplaceData replaceData = this.replaceData;
        return ReplaceModeKt.replace(replaceData.replaceCandidate, replaceData.oldString, replaceData.newString, this.times);
    }
}
