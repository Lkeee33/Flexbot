package com.scandit.datacapture.barcode.count.ui.overlay;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.count.ui.overlay.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C2971c extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2971c f3912a = new C2971c();

    public C2971c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "This overlay's mode and view are attached to different data capture contexts!";
    }
}
