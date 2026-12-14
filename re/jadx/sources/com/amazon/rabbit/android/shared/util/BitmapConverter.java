package com.amazon.rabbit.android.shared.util;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.amazon.rabbit.android.log.RLog;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes11.dex */
public final class BitmapConverter {
    private static final int BITMAP_QUALITY = 80;
    public static final Bitmap.CompressFormat DEFAULT_BITMAP_COMPRESS_FORMAT = Bitmap.CompressFormat.JPEG;
    private static final float RADIUS = 2.0f;
    private static final float SCALE_FACTOR = 8.0f;
    public static final String TAG = "BitmapConverter";
    private static Bitmap mOverlay;

    private BitmapConverter() {
    }

    public static Bitmap convertBase64ToImage(String str) {
        if (TextUtils.isEmpty(str)) {
            RLog.i(TAG, "Empty or null string image data was passed, unable to convert image");
            return null;
        }
        try {
            byte[] bArrDecode = android.util.Base64.decode(str, 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (IllegalArgumentException e2) {
            RLog.e(TAG, "String data input conversion to bytes failed. data: %s, length: %d, cause: %s", str, Integer.valueOf(str.length()), e2.getMessage());
            return null;
        }
    }

    public static String convertImageToBase64(Bitmap bitmap) {
        return convertImageToBase64(bitmap, DEFAULT_BITMAP_COMPRESS_FORMAT);
    }

    public static String convertImageToBase64(Bitmap bitmap, Bitmap.CompressFormat compressFormat) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, 80, byteArrayOutputStream);
        return Base64.encode(byteArrayOutputStream.toByteArray());
    }

    public static byte[] encodeBitmapToByteArray(@NonNull Resources resources, @DrawableRes int i2) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmapDecodeResource != null) {
            bitmapDecodeResource.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            bitmapDecodeResource.recycle();
        }
        return byteArrayOutputStream.toByteArray();
    }
}
