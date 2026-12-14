package com.scandit.datacapture.core.internal.sdk.extensions;

import com.scandit.datacapture.core.internal.sdk.CoreNativeTypeFactory;
import com.scandit.datacapture.core.internal.sdk.ui.style.NativeBrush;
import com.scandit.datacapture.core.ui.style.Brush;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BrushExtensionsKt {
    public static final Brush of(Brush.Companion companion, NativeBrush nativeBrush) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(nativeBrush, "nativeBrush");
        CoreNativeTypeFactory.INSTANCE.getClass();
        return CoreNativeTypeFactory.convert(nativeBrush);
    }
}
