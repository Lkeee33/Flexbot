package com.scandit.datacapture.core.internal.sdk;

import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/OcrBackendGuard;", "", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class OcrBackendGuard {
    public static final OcrBackendGuard INSTANCE = new OcrBackendGuard();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakReference f6952a = new WeakReference(null);

    private OcrBackendGuard() {
    }

    public static void setBackend(OcrBackend backend) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        OcrBackend ocrBackend = (OcrBackend) f6952a.get();
        if (ocrBackend != null) {
            ocrBackend.deinitialize();
        }
        f6952a = new WeakReference(backend);
    }
}
