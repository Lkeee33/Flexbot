package com.amazon.rabbit.android.shared.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.widget.SuggestionsAdapter$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRCodeGenerator.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J \u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\fH\u0002J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/shared/util/QRCodeGenerator;", "", "<init>", "()V", "DIMENS_RATIO", "", "encodeAsBitmap", "Landroid/graphics/Bitmap;", "data", "", TypedValues.Custom.S_DIMENSION, "getPixels", "", "result", "Lcom/google/zxing/common/BitMatrix;", "createBitmap", "width", "height", "pixels", "getQRCodeDimensions", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QRCodeGenerator {
    public static final int $stable = 0;
    public static final int DIMENS_RATIO = 2;
    public static final QRCodeGenerator INSTANCE = new QRCodeGenerator();

    private QRCodeGenerator() {
    }

    private final Bitmap createBitmap(int width, int height, int[] pixels) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setPixels(pixels, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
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

    public final Bitmap encodeAsBitmap(String data) throws WriterException {
        Intrinsics.checkNotNullParameter(data, "data");
        return encodeAsBitmap(data, 0);
    }

    public final Bitmap encodeAsBitmap(String data, int dimension) throws WriterException {
        Intrinsics.checkNotNullParameter(data, "data");
        BitMatrix bitMatrixEncode = new MultiFormatWriter().encode(data, BarcodeFormat.QR_CODE, dimension, dimension, null);
        Intrinsics.checkNotNull(bitMatrixEncode);
        return createBitmap(bitMatrixEncode.width, bitMatrixEncode.height, getPixels(bitMatrixEncode));
    }

    public final int getQRCodeDimensions(Context context) {
        Display defaultDisplay = ((WindowManager) SuggestionsAdapter$$ExternalSyntheticOutline0.m(context, "context", "window", "null cannot be cast to non-null type android.view.WindowManager")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i2 = point.x;
        int i3 = point.y;
        if (i2 >= i3) {
            i2 = i3;
        }
        return i2 / 2;
    }
}
