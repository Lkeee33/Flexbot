package com.swmansion.rnscreens.gamma.helpers;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.appcompat.content.res.AppCompatResources;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemDrawable.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SystemDrawableKt {
    private static final String TAG = "SystemDrawable";

    public static final Drawable getSystemDrawableResource(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return null;
        }
        int identifier = context.getResources().getIdentifier(str, ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, context.getPackageName());
        if (identifier > 0) {
            return AppCompatResources.getDrawable(context, identifier);
        }
        int identifier2 = context.getResources().getIdentifier(str, ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "android");
        if (identifier2 > 0) {
            return AppCompatResources.getDrawable(context, identifier2);
        }
        Log.w(TAG, "[RNScreens] Unable to resolve drawable resource with the name ".concat(str));
        return null;
    }
}
