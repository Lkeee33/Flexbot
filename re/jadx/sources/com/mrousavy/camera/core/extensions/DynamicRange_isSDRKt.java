package com.mrousavy.camera.core.extensions;

import androidx.camera.core.DynamicRange;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicRange+isSDR.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class DynamicRange_isSDRKt {
    public static final boolean isSDR(DynamicRange dynamicRange) {
        Intrinsics.checkNotNullParameter(dynamicRange, "<this>");
        return dynamicRange.getEncoding() == 1 || dynamicRange.getEncoding() == 0;
    }
}
