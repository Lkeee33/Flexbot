package com.scandit.datacapture.core.internal.sdk.utils;

import android.content.Context;
import android.util.TypedValue;
import com.scandit.datacapture.core.internal.sdk.AppAndroidEnvironment;
import com.scandit.datacapture.core.internal.sdk.extensions.ContextExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class PixelExtensionsKt {
    public static final float dpFromPx(float f2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return f2 / ContextExtensionsKt.getDisplayDensity(context);
    }

    public static final float dpFromPx(int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return i2 / ContextExtensionsKt.getDisplayDensity(context);
    }

    public static /* synthetic */ float dpFromPx$default(float f2, Context context, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            AppAndroidEnvironment.INSTANCE.getClass();
            context = AppAndroidEnvironment.getApplicationContext();
        }
        return dpFromPx(f2, context);
    }

    public static /* synthetic */ float dpFromPx$default(int i2, Context context, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            AppAndroidEnvironment.INSTANCE.getClass();
            context = AppAndroidEnvironment.getApplicationContext();
        }
        return dpFromPx(i2, context);
    }

    public static final float pxFromDp(float f2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextExtensionsKt.getDisplayDensity(context) * f2;
    }

    public static final int pxFromDp(int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((i2 * ContextExtensionsKt.getDisplayDensity(context)) + 0.5f);
    }

    public static /* synthetic */ float pxFromDp$default(float f2, Context context, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            AppAndroidEnvironment.INSTANCE.getClass();
            context = AppAndroidEnvironment.getApplicationContext();
        }
        return pxFromDp(f2, context);
    }

    public static /* synthetic */ int pxFromDp$default(int i2, Context context, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            AppAndroidEnvironment.INSTANCE.getClass();
            context = AppAndroidEnvironment.getApplicationContext();
        }
        return pxFromDp(i2, context);
    }

    public static final float pxFromSp(float f2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return TypedValue.applyDimension(2, f2, context.getResources().getDisplayMetrics());
    }

    public static /* synthetic */ float pxFromSp$default(float f2, Context context, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            AppAndroidEnvironment.INSTANCE.getClass();
            context = AppAndroidEnvironment.getApplicationContext();
        }
        return pxFromSp(f2, context);
    }
}
