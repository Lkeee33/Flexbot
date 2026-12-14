package com.swmansion.rnscreens.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import androidx.appcompat.content.res.AppCompatResources;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawableUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DrawableUtilsKt {
    private static final String TAG = "DrawableUtils";

    public static final Drawable resolveDrawableAttr(Context context, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true) && (i3 = typedValue.resourceId) != 0) {
            return AppCompatResources.getDrawable(context, i3);
        }
        Log.w(TAG, "[RNScreens] Failed to resolve drawable attribute.");
        return null;
    }
}
