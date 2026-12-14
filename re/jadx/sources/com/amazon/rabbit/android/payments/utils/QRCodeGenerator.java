package com.amazon.rabbit.android.payments.utils;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes9.dex */
public final class QRCodeGenerator {
    private QRCodeGenerator() {
    }

    private static Bitmap createBitmap(int i2, int i3, int[] iArr) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, i2, 0, 0, i2, i3);
        return bitmapCreateBitmap;
    }

    public static Bitmap encodeAsBitmap(@NonNull String str) throws WriterException {
        return encodeAsBitmap(str, 0);
    }

    public static Bitmap encodeAsBitmap(@NonNull String str, int i2) throws WriterException {
        BitMatrix bitMatrixEncode = new MultiFormatWriter().encode(str, BarcodeFormat.QR_CODE, i2, i2, null);
        return createBitmap(bitMatrixEncode.width, bitMatrixEncode.height, getPixels(bitMatrixEncode));
    }

    private static int[] getPixels(BitMatrix bitMatrix) {
        int i2 = bitMatrix.width;
        int i3 = bitMatrix.width;
        int i4 = bitMatrix.height;
        int[] iArr = new int[i2 * i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i5 * i3;
            for (int i7 = 0; i7 < i3; i7++) {
                iArr[i6 + i7] = bitMatrix.get(i7, i5) ? -16777216 : -1;
            }
        }
        return iArr;
    }
}
