package org.maplibre.android.location;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import org.maplibre.android.utils.BitmapUtils;

/* JADX INFO: loaded from: classes21.dex */
public final class LayerBitmapProvider {
    public final Context context;

    public LayerBitmapProvider(Context context) {
        this.context = context;
    }

    public final Bitmap generateBitmap(@DrawableRes int i2, @ColorInt Integer num) {
        return BitmapUtils.getBitmapFromDrawable(BitmapUtils.getDrawableFromRes(this.context, i2, num));
    }
}
