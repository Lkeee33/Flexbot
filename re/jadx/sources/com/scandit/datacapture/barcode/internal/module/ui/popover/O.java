package com.scandit.datacapture.barcode.internal.module.ui.popover;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f5561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Size f5562b;

    public O(Size horizontal, Size vertical) {
        Intrinsics.checkNotNullParameter(horizontal, "horizontal");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        this.f5561a = horizontal;
        this.f5562b = vertical;
    }
}
