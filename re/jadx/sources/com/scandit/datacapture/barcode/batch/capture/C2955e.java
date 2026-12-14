package com.scandit.datacapture.barcode.batch.capture;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.batch.capture.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C2955e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f3724a;

    public C2955e(BarcodeBatchDeserializer owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f3724a = new WeakReference(owner);
    }
}
