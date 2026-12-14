package com.google.androidbrowserhelper.trusted;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;

/* JADX INFO: loaded from: classes12.dex */
public class Utils {
    private static void addSystemUiVisibilityFlag(Activity activity, int i2) {
        View rootView = activity.getWindow().getDecorView().getRootView();
        rootView.setSystemUiVisibility(i2 | rootView.getSystemUiVisibility());
    }

    @Nullable
    public static Bitmap convertDrawableToBitmap(Context context, int i2) {
        Drawable drawable = ContextCompat.getDrawable(context, i2);
        if (drawable == null) {
            return null;
        }
        Drawable drawableWrap = DrawableCompat.wrap(drawable);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableWrap.getIntrinsicWidth(), drawableWrap.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableWrap.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableWrap.draw(canvas);
        return bitmapCreateBitmap;
    }

    private static float luminanceOfColorComponent(float f2) {
        float f3 = f2 / 255.0f;
        return f3 < 0.03928f ? f3 / 12.92f : (float) Math.pow((f3 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static void setNavigationBarColor(Activity activity, @ColorInt int i2) {
        activity.getWindow().setNavigationBarColor(i2);
        if (shouldUseDarkIconsOnBackground(i2)) {
            addSystemUiVisibilityFlag(activity, 16);
        }
    }

    public static void setStatusBarColor(Activity activity, @ColorInt int i2) {
        activity.getWindow().setStatusBarColor(i2);
        if (shouldUseDarkIconsOnBackground(i2)) {
            addSystemUiVisibilityFlag(activity, 8192);
        }
    }

    private static boolean shouldUseDarkIconsOnBackground(@ColorInt int i2) {
        return Math.abs(1.05f / (((luminanceOfColorComponent((float) Color.blue(i2)) * 0.0722f) + ((luminanceOfColorComponent((float) Color.green(i2)) * 0.7152f) + (luminanceOfColorComponent((float) Color.red(i2)) * 0.2126f))) + 0.05f)) < 3.0f;
    }
}
