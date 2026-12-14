package com.airbnb.lottie.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.utils.Logger;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes22.dex */
public final class ImageAssetManager {
    private static final Object bitmapHashLock = new Object();
    public final Context context;
    public final Map<String, LottieImageAsset> imageAssets;
    public final String imagesFolder;

    public ImageAssetManager(Drawable.Callback callback, String str, HashMap map) {
        this.imagesFolder = str;
        if (!TextUtils.isEmpty(str) && MetricSchema$$ExternalSyntheticOutline1.m(1, str) != '/') {
            this.imagesFolder = str.concat("/");
        }
        if (callback instanceof View) {
            this.context = ((View) callback).getContext();
            this.imageAssets = map;
        } else {
            Logger.warning("LottieDrawable must be inside of a view for images to work.");
            this.imageAssets = new HashMap();
            this.context = null;
        }
    }

    public final void putBitmap(String str, @Nullable Bitmap bitmap) {
        synchronized (bitmapHashLock) {
            this.imageAssets.get(str).bitmap = bitmap;
        }
    }
}
