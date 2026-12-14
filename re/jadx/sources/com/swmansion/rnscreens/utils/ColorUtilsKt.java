package com.swmansion.rnscreens.utils;

import android.content.Context;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import com.amazonaws.services.s3.model.InstructionFileId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ColorUtilsKt {
    private static final String TAG = "ColorUtils";

    public static final int resolveColorAttr(Context context, int i2, @ColorInt int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return typedValue.data;
        }
        Log.w(TAG, "[RNScreens] Failed to resolve color attribute. Falling back to " + i3 + InstructionFileId.DOT);
        return i3;
    }

    public static /* synthetic */ int resolveColorAttr$default(Context context, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return resolveColorAttr(context, i2, i3);
    }
}
