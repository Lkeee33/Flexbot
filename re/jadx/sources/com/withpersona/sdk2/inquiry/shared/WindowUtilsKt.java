package com.withpersona.sdk2.inquiry.shared;

import android.graphics.Color;
import android.view.View;
import android.view.Window;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.WindowInsetsControllerCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class WindowUtilsKt {
    public static final void updateUiColor(Window window, int i2) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        int iRgb = Color.rgb(Color.red(i2), Color.green(i2), Color.blue(i2));
        double dCalculateContrast = ColorUtils.calculateContrast(-1, iRgb);
        double dCalculateContrast2 = ColorUtils.calculateContrast(-16777216, iRgb);
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, decorView);
        windowInsetsControllerCompat.setAppearanceLightStatusBars(dCalculateContrast < dCalculateContrast2);
        windowInsetsControllerCompat.setAppearanceLightNavigationBars(dCalculateContrast < dCalculateContrast2);
    }
}
