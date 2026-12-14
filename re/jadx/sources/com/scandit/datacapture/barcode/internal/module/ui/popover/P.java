package com.scandit.datacapture.barcode.internal.module.ui.popover;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class P {
    public static final int a(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        return size.getHeight() / 2;
    }

    public static final int b(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        return size.getWidth() / 2;
    }
}
