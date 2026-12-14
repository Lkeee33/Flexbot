package com.swmansion.rnscreens.utils;

import android.view.View;
import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InsetsKt.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class InsetsKtKt {
    public static final Insets resolveInsetsOrZero(View view, int i2, WindowInsets windowInsets, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (windowInsets == null) {
            Insets NONE = Insets.NONE;
            Intrinsics.checkNotNullExpressionValue(NONE, "NONE");
            return NONE;
        }
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(windowInsets);
        Intrinsics.checkNotNullExpressionValue(windowInsetsCompat, "toWindowInsetsCompat(...)");
        if (z2) {
            Insets insetsIgnoringVisibility = windowInsetsCompat.getInsetsIgnoringVisibility(i2);
            Intrinsics.checkNotNull(insetsIgnoringVisibility);
            return insetsIgnoringVisibility;
        }
        Insets insets = windowInsetsCompat.getInsets(i2);
        Intrinsics.checkNotNull(insets);
        return insets;
    }

    public static /* synthetic */ Insets resolveInsetsOrZero$default(View view, int i2, WindowInsets windowInsets, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            windowInsets = view.getRootWindowInsets();
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return resolveInsetsOrZero(view, i2, windowInsets, z2);
    }
}
