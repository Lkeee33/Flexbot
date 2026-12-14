package com.scandit.datacapture.barcode.internal.module.spark.ui.toast;

import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanViewDefaults;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class m extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5465c;

    public m() {
        String text = NativeSparkScanViewDefaults.defaultZoomedOutMessage();
        Intrinsics.checkNotNullExpressionValue(text, "defaultZoomedOutMessage(...)");
        Intrinsics.checkNotNullParameter(text, "text");
        this.f5465c = text;
    }
}
