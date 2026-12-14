package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes15.dex */
@SuppressLint({"ViewConstructor"})
public final class FeCompositeView extends FilterPrimitiveView {
    public String mIn1;
    public String mIn2;
    public float mK1;
    public float mK2;
    public float mK3;
    public float mK4;
    public FilterProperties$FeCompositeOperator mOperator;

    /* JADX INFO: renamed from: com.horcrux.svg.FeCompositeView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$FilterProperties$FeCompositeOperator;

        static {
            int[] iArr = new int[FilterProperties$FeCompositeOperator.values().length];
            $SwitchMap$com$horcrux$svg$FilterProperties$FeCompositeOperator = iArr;
            try {
                iArr[FilterProperties$FeCompositeOperator.OVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$FilterProperties$FeCompositeOperator[FilterProperties$FeCompositeOperator.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$horcrux$svg$FilterProperties$FeCompositeOperator[FilterProperties$FeCompositeOperator.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$horcrux$svg$FilterProperties$FeCompositeOperator[FilterProperties$FeCompositeOperator.ATOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$horcrux$svg$FilterProperties$FeCompositeOperator[FilterProperties$FeCompositeOperator.XOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$horcrux$svg$FilterProperties$FeCompositeOperator[FilterProperties$FeCompositeOperator.ARITHMETIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // com.horcrux.svg.FilterPrimitiveView
    public final Bitmap applyFilter(HashMap<String, Bitmap> map, Bitmap bitmap) {
        Bitmap source = FilterPrimitiveView.getSource(map, bitmap, this.mIn1);
        Bitmap source2 = FilterPrimitiveView.getSource(map, bitmap, this.mIn2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source.getWidth(), source.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        canvas.drawBitmap(source, 0.0f, 0.0f, paint);
        switch (AnonymousClass1.$SwitchMap$com$horcrux$svg$FilterProperties$FeCompositeOperator[this.mOperator.ordinal()]) {
            case 1:
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                break;
            case 2:
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                break;
            case 3:
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                break;
            case 4:
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
                break;
            case 5:
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
                break;
            case 6:
                int width = bitmapCreateBitmap.getWidth() * bitmapCreateBitmap.getHeight();
                int[] iArr = new int[width];
                bitmapCreateBitmap.getPixels(iArr, 0, bitmapCreateBitmap.getWidth(), 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                int width2 = bitmapCreateBitmap.getWidth();
                int width3 = bitmapCreateBitmap.getWidth();
                int height = bitmapCreateBitmap.getHeight();
                int[] iArr2 = new int[width];
                source2.getPixels(iArr2, 0, width2, 0, 0, width3, height);
                int i2 = 0;
                while (i2 < width) {
                    int i3 = iArr[i2];
                    int i4 = iArr2[i2];
                    int i5 = width;
                    int[] iArr3 = iArr2;
                    float f2 = this.mK1;
                    float f3 = (i3 >> 16) & 255;
                    float f4 = (i4 >> 16) & 255;
                    float f5 = f2 * f3 * f4;
                    float f6 = this.mK2;
                    float f7 = (f3 * f6) + f5;
                    float f8 = this.mK3;
                    float f9 = (f4 * f8) + f7;
                    float f10 = this.mK4;
                    float f11 = (i3 >> 8) & 255;
                    float f12 = (i4 >> 8) & 255;
                    int i6 = (int) ((f12 * f8) + (f11 * f6) + (f2 * f11 * f12) + f10);
                    float f13 = i3 & 255;
                    float f14 = i4 & 255;
                    float f15 = i3 >>> 24;
                    float f16 = i4 >>> 24;
                    int iMin = Math.min(255, Math.max(0, (int) (f9 + f10)));
                    int iMin2 = Math.min(255, Math.max(0, i6));
                    iArr[i2] = (iMin2 << 8) | (Math.min(255, Math.max(0, (int) (((f8 * f16) + ((f15 * f6) + ((f2 * f15) * f16))) + f10))) << 24) | (iMin << 16) | Math.min(255, Math.max(0, (int) ((f14 * f8) + (f13 * f6) + (f2 * f13 * f14) + f10)));
                    i2++;
                    width = i5;
                    iArr2 = iArr3;
                }
                int width4 = bitmapCreateBitmap.getWidth();
                int width5 = bitmapCreateBitmap.getWidth();
                bitmapCreateBitmap = bitmapCreateBitmap;
                bitmapCreateBitmap.setPixels(iArr, 0, width4, 0, 0, width5, bitmapCreateBitmap.getHeight());
                break;
        }
        if (this.mOperator != FilterProperties$FeCompositeOperator.ARITHMETIC) {
            canvas.drawBitmap(source2, 0.0f, 0.0f, paint);
        }
        return bitmapCreateBitmap;
    }
}
