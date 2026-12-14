package com.amazon.rabbit.incidentreport.util;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BitmapUtils.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/incidentreport/util/BitmapUtils;", "", "<init>", "()V", "DEFAULT_PHOTO_MAXIMUM_DIMENSION", "", "DEFAULT_JPEG_COMPRESSION_QUALITY", "resizeBitmap", "Landroid/graphics/Bitmap;", "bitmap", "maxDimension", "compressToJpeg", "", "quality", "RabbitIncidentReport-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BitmapUtils {
    public static final int $stable = 0;
    public static final int DEFAULT_JPEG_COMPRESSION_QUALITY = 75;
    public static final int DEFAULT_PHOTO_MAXIMUM_DIMENSION = 1280;
    public static final BitmapUtils INSTANCE = new BitmapUtils();

    private BitmapUtils() {
    }

    public final byte[] compressToJpeg(Bitmap bitmap, int quality) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap resizeBitmap(Bitmap bitmap, int maxDimension) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int iMax = Math.max(bitmap.getWidth(), bitmap.getHeight());
        if (iMax <= maxDimension || iMax <= 0) {
            return bitmap;
        }
        int iMin = (Math.min(bitmap.getWidth(), bitmap.getHeight()) * maxDimension) / iMax;
        Pair pair = bitmap.getWidth() > bitmap.getHeight() ? TuplesKt.to(Integer.valueOf(maxDimension), Integer.valueOf(iMin)) : TuplesKt.to(Integer.valueOf(iMin), Integer.valueOf(maxDimension));
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, ((Number) pair.first).intValue(), ((Number) pair.second).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }
}
