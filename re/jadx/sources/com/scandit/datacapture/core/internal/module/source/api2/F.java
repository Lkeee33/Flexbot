package com.scandit.datacapture.core.internal.module.source.api2;

import android.hardware.camera2.TotalCaptureResult;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class F implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TotalCaptureResult f6468a;

    public F(TotalCaptureResult totalCaptureResult) {
        Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
        this.f6468a = totalCaptureResult;
    }
}
