package com.amazon.rabbit.android.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.RLog;
import java.io.ByteArrayOutputStream;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BitmapUtils.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0012J&\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0012J&\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/android/util/BitmapUtils;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "rs", "Landroid/renderscript/RenderScript;", "yuvToRgbIntrinsic", "Landroid/renderscript/ScriptIntrinsicYuvToRGB;", "horizontallyFlip", "Landroid/graphics/Bitmap;", "originalBitmap", "applyDownsample", "", "transformation", "Landroid/graphics/Matrix;", "ratio", "", "transformBitmap", "encodeBitmapWithSizeLimit", "", "format", "Landroid/graphics/Bitmap$CompressFormat;", "sizeLimitBytes", "", "cropToCircularDrawable", "Landroidx/core/graphics/drawable/RoundedBitmapDrawable;", "resources", "Landroid/content/res/Resources;", "rotateBitmap", "rotationDegrees", "cropToAspectRatioAndRotate", "bitmap", "dWidth", "dHeight", "convertYuvToRGB", "data", MetricsConfigurationConstants.SIZE_KEY, "height", "width", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BitmapUtils {
    private static final int COMPRESSION_QUALITY_GRADIENT = 10;
    private static final int DEFAULT_ICON_SIZE_IN_DP = 64;
    private static final int DOWNSAMPLE_RATIO = 2;
    private static final int MAX_COMPRESSION_QUALITY = 100;
    private static final int MIN_COMPRESSION_QUALITY = 0;
    private final RenderScript rs;
    private final ScriptIntrinsicYuvToRGB yuvToRgbIntrinsic;
    public static final int $stable = 8;
    private static final String TAG = "BitmapUtils";

    @Inject
    public BitmapUtils(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RenderScript renderScriptCreate = RenderScript.create(context);
        Intrinsics.checkNotNullExpressionValue(renderScriptCreate, "create(...)");
        this.rs = renderScriptCreate;
        ScriptIntrinsicYuvToRGB scriptIntrinsicYuvToRGBCreate = ScriptIntrinsicYuvToRGB.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        Intrinsics.checkNotNullExpressionValue(scriptIntrinsicYuvToRGBCreate, "create(...)");
        this.yuvToRgbIntrinsic = scriptIntrinsicYuvToRGBCreate;
    }

    public final void applyDownsample(Matrix transformation, float ratio) {
        Intrinsics.checkNotNullParameter(transformation, "transformation");
        transformation.postScale(ratio, ratio);
    }

    public final Bitmap convertYuvToRGB(byte[] data, int size, int height, int width) {
        Intrinsics.checkNotNullParameter(data, "data");
        RenderScript renderScript = this.rs;
        Allocation allocationCreateTyped = Allocation.createTyped(this.rs, new Type.Builder(renderScript, Element.U8(renderScript)).setX(size).create(), 1);
        RenderScript renderScript2 = this.rs;
        Allocation allocationCreateTyped2 = Allocation.createTyped(this.rs, new Type.Builder(renderScript2, Element.RGBA_8888(renderScript2)).setX(width).setY(height).create(), 1);
        allocationCreateTyped.copyFrom(data);
        this.yuvToRgbIntrinsic.setInput(allocationCreateTyped);
        this.yuvToRgbIntrinsic.forEach(allocationCreateTyped2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        allocationCreateTyped2.copyTo(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public final Bitmap cropToAspectRatioAndRotate(Bitmap bitmap, float rotationDegrees, float dWidth, float dHeight) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f2 = dWidth > dHeight ? dHeight / dWidth : dWidth / dHeight;
        Matrix matrix = new Matrix();
        matrix.postRotate(rotationDegrees);
        if (width >= height) {
            int iRound = Math.round(height * f2);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (width - iRound) / 2, 0, iRound, height, matrix, false);
            Intrinsics.checkNotNull(bitmapCreateBitmap);
            return bitmapCreateBitmap;
        }
        int iRound2 = Math.round(width * f2);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, 0, (height - iRound2) / 2, width, iRound2, matrix, false);
        Intrinsics.checkNotNull(bitmapCreateBitmap2);
        return bitmapCreateBitmap2;
    }

    public final RoundedBitmapDrawable cropToCircularDrawable(Resources resources, Bitmap originalBitmap) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        int i2 = (int) ((resources.getDisplayMetrics().densityDpi / 160) * 64);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(originalBitmap, i2, i2, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(resources, bitmapCreateScaledBitmap);
        Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
        roundedBitmapDrawableCreate.setCircular(true);
        return roundedBitmapDrawableCreate;
    }

    public final byte[] encodeBitmapWithSizeLimit(Bitmap originalBitmap, Bitmap.CompressFormat format, int sizeLimitBytes) {
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        Intrinsics.checkNotNullParameter(format, "format");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Bitmap bitmap = originalBitmap;
        int i2 = 100;
        do {
            if (i2 < 0) {
                Matrix matrix = new Matrix();
                applyDownsample(matrix, 0.5f);
                Bitmap bitmapTransformBitmap = transformBitmap(bitmap, matrix);
                if (bitmap != originalBitmap) {
                    bitmap.recycle();
                }
                RLog.i(TAG, "Downsampling bitmap to reach size limit");
                bitmap = bitmapTransformBitmap;
                i2 = 100;
            }
            byteArrayOutputStream.reset();
            bitmap.compress(format, i2, byteArrayOutputStream);
            i2 -= 10;
        } while (byteArrayOutputStream.size() > sizeLimitBytes);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final Bitmap horizontallyFlip(Bitmap originalBitmap) {
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        Matrix matrix = new Matrix();
        matrix.postScale(-1.0f, 1.0f);
        return transformBitmap(originalBitmap, matrix);
    }

    public final Bitmap rotateBitmap(Bitmap originalBitmap, float rotationDegrees) {
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        Matrix matrix = new Matrix();
        matrix.postRotate(rotationDegrees);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(originalBitmap, 0, 0, originalBitmap.getWidth(), originalBitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final Bitmap transformBitmap(Bitmap originalBitmap, Matrix transformation) {
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        Intrinsics.checkNotNullParameter(transformation, "transformation");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(originalBitmap, 0, 0, originalBitmap.getWidth(), originalBitmap.getHeight(), transformation, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }
}
