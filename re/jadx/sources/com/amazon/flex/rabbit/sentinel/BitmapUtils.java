package com.amazon.flex.rabbit.sentinel;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.amazon.rabbit.android.log.RLog;
import java.io.ByteArrayOutputStream;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes23.dex */
@Singleton
public class BitmapUtils {
    private static final int COMPRESSION_QUALITY_GRADIENT = 10;
    private static final int DOWNSAMPLE_RATIO = 2;
    private static final int MAX_COMPRESSION_QUALITY = 100;
    private static final int MIN_COMPRESSION_QUALITY = 0;
    private static final String TAG = "BitmapUtils";
    private final RenderScript rs;
    private final ScriptIntrinsicYuvToRGB yuvToRgbIntrinsic;

    @Inject
    public BitmapUtils(Context context) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        this.rs = renderScriptCreate;
        this.yuvToRgbIntrinsic = ScriptIntrinsicYuvToRGB.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
    }

    public void applyDownsample(Matrix matrix, float f2) {
        matrix.postScale(f2, f2);
    }

    public Bitmap convertYuvToRGB(byte[] bArr, int i2, int i3, int i4) {
        RenderScript renderScript = this.rs;
        Allocation allocationCreateTyped = Allocation.createTyped(this.rs, new Type.Builder(renderScript, Element.U8(renderScript)).setX(i2).create(), 1);
        RenderScript renderScript2 = this.rs;
        Allocation allocationCreateTyped2 = Allocation.createTyped(this.rs, new Type.Builder(renderScript2, Element.RGBA_8888(renderScript2)).setX(i4).setY(i3).create(), 1);
        allocationCreateTyped.copyFrom(bArr);
        this.yuvToRgbIntrinsic.setInput(allocationCreateTyped);
        this.yuvToRgbIntrinsic.forEach(allocationCreateTyped2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i3, Bitmap.Config.ARGB_8888);
        allocationCreateTyped2.copyTo(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public Bitmap cropToAspectRatioAndRotate(Bitmap bitmap, float f2, float f3, float f4) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f5 = f3 > f4 ? f4 / f3 : f3 / f4;
        Matrix matrix = new Matrix();
        matrix.postRotate(f2);
        if (width >= height) {
            int iRound = Math.round(height * f5);
            return Bitmap.createBitmap(bitmap, (width - iRound) / 2, 0, iRound, height, matrix, false);
        }
        int iRound2 = Math.round(width * f5);
        return Bitmap.createBitmap(bitmap, 0, (height - iRound2) / 2, width, iRound2, matrix, false);
    }

    public RoundedBitmapDrawable cropToCircularDrawable(Resources resources, Bitmap bitmap, int i2) {
        Matrix matrix = new Matrix();
        float f2 = i2;
        matrix.postScale(f2 / bitmap.getWidth(), f2 / bitmap.getHeight());
        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(resources, Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false));
        roundedBitmapDrawableCreate.setCircular(true);
        return roundedBitmapDrawableCreate;
    }

    public byte[] encodeBitmapWithSizeLimit(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Bitmap bitmap2 = bitmap;
        int i3 = 100;
        do {
            if (i3 < 0) {
                Matrix matrix = new Matrix();
                applyDownsample(matrix, 0.5f);
                Bitmap bitmapTransformBitmap = transformBitmap(bitmap2, matrix);
                if (bitmap2 != bitmap) {
                    bitmap2.recycle();
                }
                RLog.i(TAG, "Downsampling bitmap to reach size limit");
                bitmap2 = bitmapTransformBitmap;
                i3 = 100;
            }
            byteArrayOutputStream.reset();
            bitmap2.compress(compressFormat, i3, byteArrayOutputStream);
            i3 -= 10;
        } while (byteArrayOutputStream.size() > i2);
        return byteArrayOutputStream.toByteArray();
    }

    public Bitmap horizontallyFlip(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postScale(-1.0f, 1.0f);
        return transformBitmap(bitmap, matrix);
    }

    public Bitmap rotateBitmap(Bitmap bitmap, float f2) {
        Matrix matrix = new Matrix();
        matrix.postRotate(f2);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public Bitmap transformBitmap(Bitmap bitmap, Matrix matrix) {
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
    }
}
