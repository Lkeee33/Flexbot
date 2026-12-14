package com.mrousavy.camera.core.extensions;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Size+aspectRatio.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class Size_aspectRatioKt {
    public static final float getAspectRatio(Size size) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        return size.getWidth() / size.getHeight();
    }
}
