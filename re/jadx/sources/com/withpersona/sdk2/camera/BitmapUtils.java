package com.withpersona.sdk2.camera;

import android.media.Image;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: BitmapUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/camera/BitmapUtils;", "", "<init>", "()V", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BitmapUtils {
    public static final BitmapUtils INSTANCE = new BitmapUtils();

    private BitmapUtils() {
    }

    public static void unpackPlane(Image.Plane plane, int i2, int i3, byte[] bArr, int i4, int i5) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int rowStride = ((plane.getRowStride() + buffer.limit()) - 1) / plane.getRowStride();
        if (rowStride == 0) {
            return;
        }
        int i6 = i2 / (i3 / rowStride);
        int rowStride2 = 0;
        for (int i7 = 0; i7 < rowStride; i7++) {
            int pixelStride = rowStride2;
            for (int i8 = 0; i8 < i6; i8++) {
                bArr[i4] = buffer.get(pixelStride);
                i4 += i5;
                pixelStride += plane.getPixelStride();
            }
            rowStride2 += plane.getRowStride();
        }
    }
}
