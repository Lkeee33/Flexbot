package com.scandit.datacapture.core.internal.sdk.extensions;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.SuggestionsAdapter$$ExternalSyntheticOutline0;
import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselVideoHelperKt;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ContextExtensionsKt {
    public static final Bitmap getBitmap(Context context, @DrawableRes int i2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return DrawableExtensionsKt.toBitmap(requireDrawable(context, i2));
    }

    public static final float getDisplayDensity(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getDisplayMetrics().density;
    }

    public static final int getOrientation(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getConfiguration().orientation;
    }

    @SuppressLint({"DiscouragedApi"})
    public static final int getResourceByName(Context context, String resName) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(resName, "resName");
        return context.getResources().getIdentifier(resName, ViewGuidanceCarouselVideoHelperKt.RESOURCE_DEF_TYPE_RAW, context.getPackageName());
    }

    public static final int getRotation(Context context) {
        return ((WindowManager) SuggestionsAdapter$$ExternalSyntheticOutline0.m(context, "<this>", "window", "null cannot be cast to non-null type android.view.WindowManager")).getDefaultDisplay().getRotation();
    }

    public static /* synthetic */ void getRotation$annotations(Context context) {
    }

    public static final AssetFileDescriptor openAssetFd(Context context, String assetName) throws IOException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(assetName);
        Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "openFd(...)");
        return assetFileDescriptorOpenFd;
    }

    public static final Drawable requireDrawable(Context context, @DrawableRes int i2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Drawable drawable = context.getDrawable(i2);
        if (drawable != null) {
            return drawable;
        }
        throw new IllegalStateException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m(i2, "Cannot retrieve drawable for resource "));
    }
}
