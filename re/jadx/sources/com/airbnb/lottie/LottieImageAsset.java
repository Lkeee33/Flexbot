package com.airbnb.lottie;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes22.dex */
public final class LottieImageAsset {

    @Nullable
    public Bitmap bitmap;
    public final String fileName;
    public final int height;
    public final int width;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LottieImageAsset(int i2, int i3, String str, String str2) {
        this.width = i2;
        this.height = i3;
        this.fileName = str2;
    }
}
