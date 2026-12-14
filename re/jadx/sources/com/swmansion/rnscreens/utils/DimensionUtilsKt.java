package com.swmansion.rnscreens.utils;

import android.content.Context;
import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DimensionUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DimensionUtilsKt {
    public static final int resolveDimensionAttr(Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        throw new IllegalArgumentException("[RNScreens] Unable to resolve Material theme dimension.");
    }
}
