package com.scandit.datacapture.barcode.internal.module.spark.ui.toast;

import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanViewDefaults;
import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeColor;
import com.scandit.datacapture.core.internal.sdk.extensions.NativeColorExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5467b;

    public n() {
        NativeColor nativeColorDefaultToastTextColor = NativeSparkScanViewDefaults.defaultToastTextColor();
        Intrinsics.checkNotNullExpressionValue(nativeColorDefaultToastTextColor, "defaultToastTextColor(...)");
        this.f5466a = NativeColorExtensionsKt.toInt(nativeColorDefaultToastTextColor);
        NativeColor nativeColorDefaultToastBackgroundColor = NativeSparkScanViewDefaults.defaultToastBackgroundColor();
        Intrinsics.checkNotNullExpressionValue(nativeColorDefaultToastBackgroundColor, "defaultToastBackgroundColor(...)");
        this.f5467b = NativeColorExtensionsKt.toInt(nativeColorDefaultToastBackgroundColor);
    }
}
