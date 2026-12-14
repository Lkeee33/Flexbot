package qrcode.render.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BitmapGraphics.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class BitmapGraphics implements AndroidDrawingInterface {
    public final Canvas canvas;
    public final Bitmap image;
    public final LinkedHashMap paintCache;

    public BitmapGraphics(int i2, int i3) {
        Bitmap image = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullParameter(image, "image");
        this.image = image;
        this.canvas = new Canvas(image);
        this.paintCache = new LinkedHashMap();
    }

    public static /* synthetic */ Paint paintFromCache$default(BitmapGraphics bitmapGraphics, int i2, Paint.Style style, double d2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paintFromCache");
        }
        if ((i3 & 2) != 0) {
            style = Paint.Style.FILL;
        }
        if ((i3 & 4) != 0) {
            d2 = 0.0d;
        }
        return bitmapGraphics.paintFromCache(i2, style, d2);
    }

    public final Paint paintFromCache(int i2, Paint.Style paintStyle, double d2) {
        Intrinsics.checkNotNullParameter(paintStyle, "paintStyle");
        Integer numValueOf = Integer.valueOf(i2);
        LinkedHashMap linkedHashMap = this.paintCache;
        Object obj = linkedHashMap.get(numValueOf);
        Object obj2 = obj;
        if (obj == null) {
            Paint paint = new Paint();
            paint.setColor(i2);
            linkedHashMap.put(numValueOf, paint);
            obj2 = paint;
        }
        Paint paint2 = (Paint) obj2;
        if (paint2.getStyle() != paintStyle) {
            paint2.setStyle(paintStyle);
        }
        paint2.setStrokeWidth((float) d2);
        return paint2;
    }
}
