package com.scandit.datacapture.core.source;

import com.scandit.datacapture.core.internal.module.serialization.NativeEnumSerializer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class TorchStateUtilsKt {
    public static final /* synthetic */ String toJson(TorchState torchState) {
        Intrinsics.checkNotNullParameter(torchState, "<this>");
        String str = NativeEnumSerializer.torchStateToString(torchState);
        Intrinsics.checkNotNullExpressionValue(str, "torchStateToString(...)");
        return str;
    }
}
