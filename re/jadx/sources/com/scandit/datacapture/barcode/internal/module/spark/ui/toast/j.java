package com.scandit.datacapture.barcode.internal.module.spark.ui.toast;

import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanViewDefaults;
import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeColor;
import com.scandit.datacapture.core.internal.sdk.extensions.NativeColorExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class j extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5461d;

    public j() {
        String text = NativeSparkScanViewDefaults.defaultUserFacingCameraEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(text, "defaultUserFacingCameraEnabledMessage(...)");
        NativeColor nativeColorDefaultToastEnabledBackgroundColor = NativeSparkScanViewDefaults.defaultToastEnabledBackgroundColor();
        Intrinsics.checkNotNullExpressionValue(nativeColorDefaultToastEnabledBackgroundColor, "defaultToastEnabledBackgroundColor(...)");
        int i2 = NativeColorExtensionsKt.toInt(nativeColorDefaultToastEnabledBackgroundColor);
        Intrinsics.checkNotNullParameter(text, "text");
        this.f5460c = text;
        this.f5461d = i2;
    }
}
