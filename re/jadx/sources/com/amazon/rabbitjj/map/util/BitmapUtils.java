package com.amazon.rabbitjj.map.util;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BitmapUtils.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\"\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbitjj/map/util/BitmapUtils;", "", "<init>", "()V", "TAG", "", "toBytes", "", "bitmap", "Landroid/graphics/Bitmap;", "format", "Landroid/graphics/Bitmap$CompressFormat;", "quality", "", "toCompressedMask", "threshold", "level", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BitmapUtils {
    public static final BitmapUtils INSTANCE = new BitmapUtils();
    private static final String TAG = "BitmapUtils";

    private BitmapUtils() {
    }

    public static /* synthetic */ byte[] toBytes$default(BitmapUtils bitmapUtils, Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            compressFormat = Bitmap.CompressFormat.WEBP_LOSSY;
        }
        if ((i3 & 4) != 0) {
            i2 = 60;
        }
        return bitmapUtils.toBytes(bitmap, compressFormat, i2);
    }

    public static /* synthetic */ byte[] toCompressedMask$default(BitmapUtils bitmapUtils, Bitmap bitmap, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 30;
        }
        if ((i4 & 4) != 0) {
            i3 = -1;
        }
        return bitmapUtils.toCompressedMask(bitmap, i2, i3);
    }

    public final byte[] toBytes(Bitmap bitmap, Bitmap.CompressFormat format, int quality) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(format, "format");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(format, quality, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            return byteArray;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    public final byte[] toCompressedMask(Bitmap bitmap, int threshold, int level) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i3 = (i2 + 7) >>> 3;
        byte[] bArr = new byte[i3];
        int i4 = i2 >>> 3;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            int i7 = ((iArr[i6] >>> 8) & 255) > threshold ? 128 : 0;
            if (((iArr[i6 + 1] >>> 8) & 255) > threshold) {
                i7 |= 64;
            }
            if (((iArr[i6 + 2] >>> 8) & 255) > threshold) {
                i7 |= 32;
            }
            if (((iArr[i6 + 3] >>> 8) & 255) > threshold) {
                i7 |= 16;
            }
            if (((iArr[i6 + 4] >>> 8) & 255) > threshold) {
                i7 |= 8;
            }
            if (((iArr[i6 + 5] >>> 8) & 255) > threshold) {
                i7 |= 4;
            }
            if (((iArr[i6 + 6] >>> 8) & 255) > threshold) {
                i7 |= 2;
            }
            if (((iArr[i6 + 7] >>> 8) & 255) > threshold) {
                i7 |= 1;
            }
            bArr[i5] = (byte) i7;
            i6 += 8;
            i5++;
        }
        if (i6 < i2) {
            int i8 = 7;
            int i9 = 0;
            while (i6 < i2) {
                if (((iArr[i6] >>> 8) & 255) > threshold) {
                    i9 |= 1 << i8;
                }
                i8--;
                i6++;
            }
            bArr[i5] = (byte) i9;
        }
        Deflater deflater = new Deflater(level);
        try {
            deflater.setInput(bArr);
            deflater.finish();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i3 / 2);
            byte[] bArr2 = new byte[4096];
            while (!deflater.finished()) {
                byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
            }
            byteArrayOutputStream.size();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        } finally {
            deflater.end();
        }
    }
}
