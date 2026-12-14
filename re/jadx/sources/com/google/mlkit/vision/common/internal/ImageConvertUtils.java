package com.google.mlkit.vision.common.internal;

import a.Z$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes15.dex */
public class ImageConvertUtils {
    private static final ImageConvertUtils zza = new ImageConvertUtils();

    private ImageConvertUtils() {
    }

    @NonNull
    public static ByteBuffer bufferWithBackingArray(@NonNull ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return byteBuffer;
        }
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        return ByteBuffer.wrap(bArr);
    }

    @NonNull
    public static ByteBuffer convertToNv21Buffer(@NonNull InputImage inputImage) throws MlKitException {
        int i2 = inputImage.zzg;
        int i3 = 0;
        if (i2 != -1) {
            if (i2 == 17) {
                return (ByteBuffer) Preconditions.checkNotNull(inputImage.zzb);
            }
            if (i2 == 35) {
                return yuv420ThreePlanesToNV21((Image.Plane[]) Preconditions.checkNotNull(inputImage.getPlanes()), inputImage.zzd, inputImage.zze);
            }
            if (i2 == 842094169) {
                return yv12ToNv21Buffer((ByteBuffer) Preconditions.checkNotNull(inputImage.zzb), false);
            }
            throw new MlKitException("Unsupported image format", 13);
        }
        Bitmap bitmapCopy = (Bitmap) Preconditions.checkNotNull(inputImage.zza);
        if (bitmapCopy.getConfig() == Bitmap.Config.HARDWARE) {
            bitmapCopy = bitmapCopy.copy(Bitmap.Config.ARGB_8888, bitmapCopy.isMutable());
        }
        Bitmap bitmap = bitmapCopy;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i4 = width * height;
        int[] iArr = new int[i4];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int iCeil = (int) Math.ceil(((double) height) / 2.0d);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(((iCeil + iCeil) * ((int) Math.ceil(((double) width) / 2.0d))) + i4);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < height) {
            int i8 = i3;
            while (i8 < width) {
                int i9 = iArr[i7];
                int i10 = i9 >> 16;
                int i11 = i9 >> 8;
                int i12 = i9 & 255;
                int i13 = i6 + 1;
                int i14 = i10 & 255;
                int i15 = i11 & 255;
                byteBufferAllocateDirect.put(i6, (byte) Math.min(255, (Z$$ExternalSyntheticOutline0.m$1(i12, 25, (i15 * 129) + (i14 * 66), 128) >> 8) + 16));
                if (i5 % 2 == 0 && i7 % 2 == 0) {
                    int i16 = ((((i14 * 112) - (i15 * 94)) - (i12 * 18)) + 128) >> 8;
                    int i17 = (((((i14 * (-38)) - (i15 * 74)) + (i12 * 112)) + 128) >> 8) + 128;
                    int i18 = i4 + 1;
                    byteBufferAllocateDirect.put(i4, (byte) Math.min(255, i16 + 128));
                    i4 += 2;
                    byteBufferAllocateDirect.put(i18, (byte) Math.min(255, i17));
                }
                i7++;
                i8++;
                i6 = i13;
            }
            i5++;
            i3 = 0;
        }
        return byteBufferAllocateDirect;
    }

    @NonNull
    public static ImageConvertUtils getInstance() {
        return zza;
    }

    @NonNull
    public static Bitmap nv21ToBitmap(int i2, @NonNull ByteBuffer byteBuffer, int i3, int i4) throws MlKitException {
        byte[] bArrArray;
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            bArrArray = byteBuffer.array();
        } else {
            byteBuffer.rewind();
            int iLimit = byteBuffer.limit();
            byte[] bArr = new byte[iLimit];
            byteBuffer.get(bArr, 0, iLimit);
            bArrArray = bArr;
        }
        byte[] bArrZzb = zzb(bArrArray, i2, i3);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrZzb, 0, bArrZzb.length);
        return zza(bitmapDecodeByteArray, i4, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
    }

    @NonNull
    public static ByteBuffer yuv420ThreePlanesToNV21(@NonNull Image.Plane[] planeArr, int i2, int i3) {
        int i4 = i2 * i3;
        int i5 = i4 / 4;
        byte[] bArr = new byte[i5 + i5 + i4];
        ByteBuffer buffer = planeArr[1].getBuffer();
        ByteBuffer buffer2 = planeArr[2].getBuffer();
        int iPosition = buffer2.position();
        int iLimit = buffer.limit();
        buffer2.position(iPosition + 1);
        buffer.limit(iLimit - 1);
        int i6 = (i4 + i4) / 4;
        boolean z2 = buffer2.remaining() == i6 + (-2) && buffer2.compareTo(buffer) == 0;
        buffer2.position(iPosition);
        buffer.limit(iLimit);
        if (z2) {
            planeArr[0].getBuffer().get(bArr, 0, i4);
            ByteBuffer buffer3 = planeArr[1].getBuffer();
            planeArr[2].getBuffer().get(bArr, i4, 1);
            buffer3.get(bArr, i4 + 1, i6 - 1);
        } else {
            zzc(planeArr[0], i2, i3, bArr, 0, 1);
            zzc(planeArr[1], i2, i3, bArr, i4 + 1, 2);
            zzc(planeArr[2], i2, i3, bArr, i4, 2);
        }
        return ByteBuffer.wrap(bArr);
    }

    @NonNull
    public static Bitmap yv12ToBitmap(@NonNull ByteBuffer byteBuffer, int i2, int i3, int i4) throws MlKitException {
        byte[] bArrZzb = zzb(yv12ToNv21Buffer(byteBuffer, true).array(), i2, i3);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrZzb, 0, bArrZzb.length);
        return zza(bitmapDecodeByteArray, i4, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
    }

    @NonNull
    public static ByteBuffer yv12ToNv21Buffer(@NonNull ByteBuffer byteBuffer, boolean z2) {
        int i2;
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit / 6;
        ByteBuffer byteBufferAllocate = z2 ? ByteBuffer.allocate(iLimit) : ByteBuffer.allocateDirect(iLimit);
        int i4 = 0;
        while (true) {
            i2 = i3 * 4;
            if (i4 >= i2) {
                break;
            }
            byteBufferAllocate.put(i4, byteBuffer.get(i4));
            i4++;
        }
        for (int i5 = 0; i5 < i3 + i3; i5++) {
            byteBufferAllocate.put(i2 + i5, byteBuffer.get((i5 / 2) + ((i5 % 2) * i3) + i2));
        }
        return byteBufferAllocate;
    }

    @NonNull
    public static Bitmap zza(@NonNull Bitmap bitmap, int i2, int i3, int i4) {
        if (i2 == 0) {
            return Bitmap.createBitmap(bitmap, 0, 0, i3, i4);
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i2);
        return Bitmap.createBitmap(bitmap, 0, 0, i3, i4, matrix, true);
    }

    private static byte[] zzb(@NonNull byte[] bArr, int i2, int i3) throws MlKitException {
        YuvImage yuvImage = new YuvImage(bArr, 17, i2, i3, null);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                yuvImage.compressToJpeg(new Rect(0, 0, i2, i3), 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    } catch (Exception unused) {
                        throw th;
                    }
                }
            }
        } catch (IOException e2) {
            Log.w("ImageConvertUtils", "Error closing ByteArrayOutputStream");
            throw new MlKitException("Image conversion error from NV21 format", 13, e2);
        }
    }

    private static final void zzc(Image.Plane plane, int i2, int i3, byte[] bArr, int i4, int i5) {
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
