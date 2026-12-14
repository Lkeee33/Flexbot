package com.scandit.datacapture.barcode.capture;

import com.scandit.datacapture.barcode.internal.module.capture.NativeBarcodeCapture;
import com.scandit.datacapture.barcode.internal.module.capture.NativeBarcodeCaptureSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.capture.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C2960c extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeBarcodeCapture f3799a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2960c(NativeBarcodeCapture nativeBarcodeCapture) {
        super(0);
        this.f3799a = nativeBarcodeCapture;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NativeBarcodeCaptureSession session = this.f3799a.getSession();
        Intrinsics.checkNotNullExpressionValue(session, "getSession(...)");
        return session;
    }
}
