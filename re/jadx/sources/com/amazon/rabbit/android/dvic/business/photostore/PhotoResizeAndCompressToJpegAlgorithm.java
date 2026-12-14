package com.amazon.rabbit.android.dvic.business.photostore;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoResizeAndCompressToJpegAlgorithm.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoResizeAndCompressToJpegAlgorithm;", "Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoPreProcessingAlgorithm;", "<init>", "()V", "photoAndThumbnail", "Lkotlin/Pair;", "", "bitmap", "Landroid/graphics/Bitmap;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoResizeAndCompressToJpegAlgorithm implements PhotoPreProcessingAlgorithm {
    public static final int $stable = 0;

    @Override // com.amazon.rabbit.android.dvic.business.photostore.PhotoPreProcessingAlgorithm
    public Pair<byte[], byte[]> photoAndThumbnail(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new PhotoData(bitmap).asResizedPhotoAndThumbnail();
    }
}
