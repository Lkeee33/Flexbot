package org.maplibre.android.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes21.dex */
public class BitmapUtils {
    public static Bitmap createBitmapFromView(@NonNull View view) {
        view.setDrawingCacheEnabled(true);
        view.setDrawingCacheQuality(524288);
        view.buildDrawingCache();
        if (view.getDrawingCache() == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getDrawingCache());
        view.setDrawingCacheEnabled(false);
        view.destroyDrawingCache();
        return bitmapCreateBitmap;
    }

    @VisibleForTesting
    public static boolean equals(Bitmap bitmap, Bitmap bitmap2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bitmap2.getRowBytes() * bitmap2.getHeight());
        bitmap2.copyPixelsToBuffer(byteBufferAllocate2);
        return Arrays.equals(byteBufferAllocate.array(), byteBufferAllocate2.array());
    }

    @Nullable
    public static Bitmap getBitmapFromDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return null;
        }
        Drawable drawableMutate = constantState.newDrawable().mutate();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableMutate.getIntrinsicWidth(), drawableMutate.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableMutate.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableMutate.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Nullable
    public static byte[] getByteArrayFromDrawable(@Nullable Drawable drawable) {
        Bitmap bitmapFromDrawable;
        if (drawable == null || (bitmapFromDrawable = getBitmapFromDrawable(drawable)) == null) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapFromDrawable.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } finally {
            if (!(drawable instanceof BitmapDrawable)) {
                bitmapFromDrawable.recycle();
            }
        }
    }

    @Nullable
    public static Drawable getDrawableFromByteArray(@NonNull Context context, @Nullable byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
    }

    @Nullable
    public static Drawable getDrawableFromRes(@NonNull Context context, @DrawableRes int i2) {
        return getDrawableFromRes(context, i2, null);
    }

    @Nullable
    public static Drawable getDrawableFromRes(@NonNull Context context, @DrawableRes int i2, @Nullable @ColorInt Integer num) {
        Drawable drawable = ContextCompat.getDrawable(context, i2);
        if (drawable == null) {
            return null;
        }
        if (num == null) {
            return drawable;
        }
        drawable.setTint(num.intValue());
        return drawable;
    }

    @Deprecated
    public static Bitmap mergeBitmap(@NonNull Bitmap bitmap, @NonNull Bitmap bitmap2) {
        return mergeBitmap(bitmap, bitmap2, 10.0f, 10.0f);
    }

    public static Bitmap mergeBitmap(@NonNull Bitmap bitmap, @NonNull Bitmap bitmap2, float f2, float f3) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmap2, f2, f3, (Paint) null);
        return bitmapCreateBitmap;
    }

    public static Bitmap mergeBitmaps(@NonNull Bitmap bitmap, @NonNull Bitmap bitmap2) {
        return mergeBitmap(bitmap, bitmap2, 0.0f, 0.0f);
    }
}
