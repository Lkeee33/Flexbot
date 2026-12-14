package com.amazon.rabbit.android.accesspoints.business.lockers;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.widget.SuggestionsAdapter$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRCodeGenerator.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J \u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\rH\u0002J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0005H\u0007J\u001a\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u0016\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/lockers/QRCodeGenerator;", "", "<init>", "()V", "LEGACY_QR_SIZE_SCALE", "", "encodeAsBitmap", "Landroid/graphics/Bitmap;", "data", "", TypedValues.Custom.S_DIMENSION, "", "getPixels", "", "result", "Lcom/google/zxing/common/BitMatrix;", "createBitmap", "width", "height", "pixels", "scaledDimension", "baseSmallerDimension", "scale", "getQRCodeDimensions", "context", "Landroid/content/Context;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QRCodeGenerator {
    public static final QRCodeGenerator INSTANCE = new QRCodeGenerator();
    private static final float LEGACY_QR_SIZE_SCALE = 1.0f;

    private QRCodeGenerator() {
    }

    private final Bitmap createBitmap(int width, int height, int[] pixels) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setPixels(pixels, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    @JvmStatic
    public static final Bitmap encodeAsBitmap(String data) throws WriterException {
        Intrinsics.checkNotNullParameter(data, "data");
        return encodeAsBitmap(data, 0);
    }

    @JvmStatic
    public static final Bitmap encodeAsBitmap(String data, int dimension) throws WriterException {
        Intrinsics.checkNotNullParameter(data, "data");
        BitMatrix bitMatrixEncode = new MultiFormatWriter().encode(data, BarcodeFormat.QR_CODE, dimension, dimension, null);
        QRCodeGenerator qRCodeGenerator = INSTANCE;
        Intrinsics.checkNotNull(bitMatrixEncode);
        return qRCodeGenerator.createBitmap(bitMatrixEncode.width, bitMatrixEncode.height, qRCodeGenerator.getPixels(bitMatrixEncode));
    }

    private final int[] getPixels(BitMatrix result) {
        int i2 = result.width;
        int i3 = result.height;
        int[] iArr = new int[i2 * i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = result.width;
            int i6 = i4 * i5;
            for (int i7 = 0; i7 < i5; i7++) {
                iArr[i6 + i7] = result.get(i7, i4) ? -16777216 : -1;
            }
        }
        return iArr;
    }

    @JvmStatic
    public static final int getQRCodeDimensions(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getQRCodeDimensions$default(context, 0.0f, 2, null);
    }

    @JvmStatic
    public static final int getQRCodeDimensions(Context context, float scale) {
        Display defaultDisplay = ((WindowManager) SuggestionsAdapter$$ExternalSyntheticOutline0.m(context, "context", "window", "null cannot be cast to non-null type android.view.WindowManager")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return scaledDimension(Math.min(point.x, point.y), scale);
    }

    public static /* synthetic */ int getQRCodeDimensions$default(Context context, float f2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f2 = 1.0f;
        }
        return getQRCodeDimensions(context, f2);
    }

    @JvmStatic
    public static final int scaledDimension(int baseSmallerDimension, float scale) {
        return Math.round((baseSmallerDimension / 2) * scale);
    }
}
