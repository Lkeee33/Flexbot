package com.scandit.datacapture.barcode.capture;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.capture.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C2962e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f3801a;

    public C2962e(BarcodeCaptureDeserializer owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f3801a = new WeakReference(owner);
    }
}
