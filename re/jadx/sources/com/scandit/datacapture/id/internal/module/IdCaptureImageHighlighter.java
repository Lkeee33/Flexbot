package com.scandit.datacapture.id.internal.module;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.core.internal.sdk.extensions.BitmapExtensionsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdCaptureImageHighlighter.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/IdCaptureImageHighlighter;", "Lcom/scandit/datacapture/id/internal/module/NativeIdCaptureImageHighlighter;", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IdCaptureImageHighlighter extends NativeIdCaptureImageHighlighter {
    @Override // com.scandit.datacapture.id.internal.module.NativeIdCaptureImageHighlighter
    public final byte[] highlight(byte[] imageData, ArrayList<Quadrilateral> quads) {
        Intrinsics.checkNotNullParameter(imageData, "imageData");
        Intrinsics.checkNotNullParameter(quads, "quads");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(imageData, 0, imageData.length);
        if (bitmapDecodeByteArray == null) {
            return new byte[0];
        }
        Bitmap bitmapCopy = bitmapDecodeByteArray.copy(Bitmap.Config.ARGB_8888, true);
        if (bitmapCopy == null) {
            return new byte[0];
        }
        Canvas canvas = new Canvas(bitmapCopy);
        Path path = new Path();
        Paint paint = new Paint();
        paint.setColor(Color.argb(76, 0, 0, 0));
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setFilterBitmap(true);
        path.addRect(0.0f, 0.0f, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), Path.Direction.CW);
        for (Quadrilateral quadrilateral : quads) {
            path.addRect(quadrilateral.getTopLeft().getX(), quadrilateral.getTopLeft().getY(), quadrilateral.getBottomRight().getX(), quadrilateral.getBottomRight().getY(), Path.Direction.CCW);
        }
        path.setFillType(Path.FillType.EVEN_ODD);
        canvas.drawPath(path, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Color.argb(255, 255, 0, 0));
        paint.setStrokeWidth(3.0f);
        for (Quadrilateral quadrilateral2 : quads) {
            canvas.drawRect(quadrilateral2.getTopLeft().getX(), quadrilateral2.getTopLeft().getY(), quadrilateral2.getBottomRight().getX(), quadrilateral2.getBottomRight().getY(), paint);
        }
        return BitmapExtensionsKt.toJpeg(bitmapCopy);
    }
}
