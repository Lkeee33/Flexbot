package org.maplibre.android.text;

import a.G$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes21.dex */
@Keep
public class LocalGlyphRasterizer {
    private static final float BASELINE_X = 10.0f;
    private static final int BITMAP_SIZE = 60;
    private static final int RASTER_BUFFER = 6;
    private static final int TEXTURE_SCALE = 2;
    private static final int TEXT_SIZE = 48;
    private static final float TOP_ADJUSTMENT = 26.5f;
    private final Bitmap bitmap;

    @NonNull
    private final Canvas canvas;
    private float glyphTop;

    @NonNull
    private final Paint paint;

    @NonNull
    private final Rect textBounds;

    @NonNull
    private final Map<String, Typeface> typefaceCache;

    public LocalGlyphRasterizer() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(60, 60, Bitmap.Config.ARGB_8888);
        this.bitmap = bitmapCreateBitmap;
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        paint.setTextSize(48.0f);
        Canvas canvas = new Canvas();
        this.canvas = canvas;
        canvas.setBitmap(bitmapCreateBitmap);
        this.textBounds = new Rect();
        this.typefaceCache = new HashMap();
    }

    private int measureGlyphTop(String str) {
        this.paint.getTextBounds(str, 0, str.length(), this.textBounds);
        return Math.max(0, -this.textBounds.top);
    }

    private void setTypeface(String str, boolean z2) {
        String strM = G$$ExternalSyntheticOutline0.m(new StringBuilder(), z2 ? "bold:" : "regular:", str);
        Typeface typefaceCreate = this.typefaceCache.get(strM);
        if (typefaceCreate == null) {
            typefaceCreate = Typeface.create(str, z2 ? 1 : 0);
            this.typefaceCache.put(strM, typefaceCreate);
        }
        this.paint.setTypeface(typefaceCreate);
    }

    @WorkerThread
    public Bitmap drawGlyphBitmap(String str, boolean z2, char c2) {
        setTypeface(str, z2);
        String strValueOf = String.valueOf(c2);
        int iMeasureGlyphTop = measureGlyphTop(strValueOf);
        this.glyphTop = (iMeasureGlyphTop / 2.0f) - TOP_ADJUSTMENT;
        this.canvas.drawColor(-1);
        this.canvas.drawText(strValueOf, 10.0f, iMeasureGlyphTop + 6, this.paint);
        return this.bitmap;
    }

    @WorkerThread
    public float getLastGlyphTop() {
        return this.glyphTop;
    }
}
