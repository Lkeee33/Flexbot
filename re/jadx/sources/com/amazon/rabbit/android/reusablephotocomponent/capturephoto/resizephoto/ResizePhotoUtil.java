package com.amazon.rabbit.android.reusablephotocomponent.capturephoto.resizephoto;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: ResizePhotoUtil.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/resizephoto/ResizePhotoUtil;", "", "<init>", "()V", "Companion", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ResizePhotoUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ResizePhotoUtil.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/resizephoto/ResizePhotoUtil$Companion;", "", "<init>", "()V", "resizeBitmap", "Landroid/graphics/Bitmap;", "bitmap", "targetWidth", "", "targetHeight", "getScaleFactor", "", "bitmapHeight", "bitmapWidth", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public final double getScaleFactor(int bitmapHeight, int bitmapWidth, int targetHeight, int targetWidth) {
            return RangesKt___RangesKt.coerceAtMost(((double) targetHeight) / ((double) bitmapHeight), ((double) targetWidth) / ((double) bitmapWidth));
        }

        public final Bitmap resizeBitmap(Bitmap bitmap, int targetWidth, int targetHeight) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            int height = bitmap.getHeight();
            int width = bitmap.getWidth();
            double scaleFactor = getScaleFactor(height, width, targetHeight, targetWidth);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (((double) width) * scaleFactor), (int) (((double) height) * scaleFactor), false);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            return bitmapCreateScaledBitmap;
        }
    }
}
