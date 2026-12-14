package com.scandit.datacapture.barcode.batch.capture;

import com.scandit.datacapture.barcode.batch.internal.module.capture.NativeBarcodeTracking;
import com.scandit.datacapture.barcode.batch.internal.module.capture.NativeBarcodeTrackingSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.batch.capture.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C2951a extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeBarcodeTracking f3720a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2951a(NativeBarcodeTracking nativeBarcodeTracking) {
        super(0);
        this.f3720a = nativeBarcodeTracking;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NativeBarcodeTrackingSession session = this.f3720a.getSession();
        Intrinsics.checkNotNullExpressionValue(session, "getSession(...)");
        return session;
    }
}
