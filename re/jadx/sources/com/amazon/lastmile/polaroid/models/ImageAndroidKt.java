package com.amazon.lastmile.polaroid.models;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageAndroid.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"asBitmap", "Landroid/graphics/Bitmap;", "Lcom/amazon/lastmile/polaroid/models/Image;", "polaroid-shared-public.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ImageAndroidKt {
    public static final Bitmap asBitmap(Image image) {
        Intrinsics.checkNotNullParameter(image, "<this>");
        return ((ImageAndroid) image).getBitmap();
    }
}
