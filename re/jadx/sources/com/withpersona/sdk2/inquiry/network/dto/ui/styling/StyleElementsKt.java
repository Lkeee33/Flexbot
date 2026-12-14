package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.content.res.Resources;
import android.util.DisplayMetrics;

/* JADX INFO: compiled from: StyleElements.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class StyleElementsKt {
    private static final DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();

    /* JADX INFO: Access modifiers changed from: private */
    public static final double getPxToDp(double d2) {
        return d2 / ((double) displayMetrics.density);
    }
}
