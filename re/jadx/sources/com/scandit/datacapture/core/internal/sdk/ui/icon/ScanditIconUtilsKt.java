package com.scandit.datacapture.core.internal.sdk.ui.icon;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.scandit.datacapture.core.ui.icon.ScanditIcon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ScanditIconUtilsKt {
    public static final Drawable getDrawable(ScanditIcon scanditIcon, Context context) {
        Intrinsics.checkNotNullParameter(scanditIcon, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return scanditIcon.getDrawable$scandit_capture_core(context);
    }

    public static final Drawable getDrawableIgnoringBackground(ScanditIcon scanditIcon, Context context) {
        Intrinsics.checkNotNullParameter(scanditIcon, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return scanditIcon.getDrawableIgnoringBackground$scandit_capture_core(context);
    }
}
