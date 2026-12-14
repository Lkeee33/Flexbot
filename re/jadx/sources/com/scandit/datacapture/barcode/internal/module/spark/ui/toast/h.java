package com.scandit.datacapture.barcode.internal.module.spark.ui.toast;

import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanViewDefaults;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class h extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5457c;

    public h() {
        String text = NativeSparkScanViewDefaults.defaultTorchDisabledMessage();
        Intrinsics.checkNotNullExpressionValue(text, "defaultTorchDisabledMessage(...)");
        Intrinsics.checkNotNullParameter(text, "text");
        this.f5457c = text;
    }
}
