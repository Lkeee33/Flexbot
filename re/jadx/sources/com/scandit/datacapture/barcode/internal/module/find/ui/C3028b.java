package com.scandit.datacapture.barcode.internal.module.find.ui;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.find.ui.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3028b extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4983b;

    public C3028b(m mVar, int i2, int i3) {
        this.f4982a = i2;
        this.f4983b = i3;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        outline.setOval(0, 0, this.f4982a, this.f4983b);
    }
}
