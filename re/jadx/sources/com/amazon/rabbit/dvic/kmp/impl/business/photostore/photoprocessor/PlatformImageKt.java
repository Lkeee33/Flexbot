package com.amazon.rabbit.dvic.kmp.impl.business.photostore.photoprocessor;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformImage.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001a\u0010\u0002\u001a\u00060\u0001j\u0002`\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005\"\u0019\u0010\u0007\u001a\u00020\b*\u00060\u0001j\u0002`\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u0019\u0010\u000b\u001a\u00020\u0005*\u00060\u0001j\u0002`\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\r*\n\u0010\u0000\"\u00020\u00012\u00020\u0001¨\u0006\u000e"}, d2 = {"PlatformImage", "Landroid/graphics/Bitmap;", "createPlatformImage", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/PlatformImage;", "width", "", "height", TypedValues.Custom.S_DIMENSION, "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/ImageDimension;", "getDimension", "(Landroid/graphics/Bitmap;)Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/ImageDimension;", "byteCount", "getByteCount", "(Landroid/graphics/Bitmap;)I", "dvic-impl.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PlatformImageKt {
    public static final Bitmap createPlatformImage(int i2, int i3) {
        return Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
    }

    public static final int getByteCount(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        return bitmap.getByteCount();
    }

    public static final ImageDimension getDimension(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        return new ImageDimension(bitmap.getWidth(), bitmap.getHeight());
    }
}
