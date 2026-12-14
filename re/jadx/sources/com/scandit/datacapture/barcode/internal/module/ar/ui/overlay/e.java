package com.scandit.datacapture.barcode.internal.module.ar.ui.overlay;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.ar.ui.l f4156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.ar.ui.m f4157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.scandit.datacapture.barcode.ar.ui.n f4158c;

    public e(com.scandit.datacapture.barcode.ar.ui.l highlightRequestor, com.scandit.datacapture.barcode.ar.ui.m annotationRequestor, com.scandit.datacapture.barcode.ar.ui.n quadrilateralMapper) {
        Intrinsics.checkNotNullParameter(highlightRequestor, "highlightRequestor");
        Intrinsics.checkNotNullParameter(annotationRequestor, "annotationRequestor");
        Intrinsics.checkNotNullParameter(quadrilateralMapper, "quadrilateralMapper");
        this.f4156a = highlightRequestor;
        this.f4157b = annotationRequestor;
        this.f4158c = quadrilateralMapper;
    }
}
