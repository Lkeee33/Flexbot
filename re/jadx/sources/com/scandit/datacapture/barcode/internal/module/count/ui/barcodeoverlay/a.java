package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeoverlay;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.H;
import com.scandit.datacapture.core.ui.style.Brush;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f4415b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        this.f4414a = paint;
        this.f4415b = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        for (H h2 : this.f4415b) {
            Brush brush = h2.f4296b;
            int i2 = brush != null ? brush.f7557a : 0;
            if (i2 != 0) {
                Paint paint = this.f4414a;
                paint.setColor(i2);
                canvas.drawPath(h2.f4295a, paint);
            }
        }
    }
}
