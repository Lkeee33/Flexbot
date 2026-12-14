package com.scandit.datacapture.barcode.internal.module.count.ui.cluster;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.core.common.geometry.Point;
import com.scandit.datacapture.core.internal.sdk.extensions.DrawableExtensionsKt;
import io.fotoapparat.concurrent.CameraExecutor$cleanUpCancelledTasks$1;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class j extends View {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f4444h = LazyKt.lazy(C2993b.f4436a);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lazy f4445i = LazyKt.lazy(C2994c.f4437a);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Lazy f4446j = LazyKt.lazy(C2995d.f4438a);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f4447k = 1293030937;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f4448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bitmap f4450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f4451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f4452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CameraExecutor$cleanUpCancelledTasks$1 f4454g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4448a = CollectionsKt__CollectionsKt.emptyList();
        this.f4449b = new Paint();
        Drawable drawable = context.getDrawable(R$drawable.sc_ic_delete_clusters);
        if (drawable == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Intrinsics.checkNotNullExpressionValue(drawable, "requireNotNull(...)");
        Bitmap bitmap = DrawableExtensionsKt.toBitmap(drawable);
        float fFloatValue = ((Number) f4445i.getValue()).floatValue();
        float fFloatValue2 = ((Number) f4446j.getValue()).floatValue();
        int i2 = f4447k;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Paint paint = new Paint();
        paint.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
        paint.setColor(i2);
        float f2 = 2;
        float f3 = fFloatValue * f2;
        int iAbs = (int) ((Math.abs(0.0f) * f2) + bitmap.getWidth() + f3);
        int iAbs2 = (int) ((Math.abs(fFloatValue2) * f2) + bitmap.getHeight() + f3);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iAbs, iAbs2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        canvas.drawCircle(iAbs / 2.0f, iAbs2 / 2.0f, Math.min(bitmap.getWidth(), bitmap.getHeight()) / 2.0f, paint);
        canvas.drawBitmap(bitmap, (iAbs - bitmap.getWidth()) / 2.0f, (iAbs2 - bitmap.getHeight()) / 2.0f, (Paint) null);
        bitmap.recycle();
        this.f4450c = bitmapCreateBitmap;
        this.f4451d = new i(this);
        this.f4452e = LazyKt.lazy(new g(context, this));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setImportantForAccessibility(2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        for (D d2 : this.f4448a) {
            if (this.f4453f && d2.f4430a != null) {
                Point point = d2.f4433d;
                float x2 = point.getX();
                Bitmap bitmap = this.f4450c;
                canvas.drawBitmap(bitmap, x2 - (bitmap.getWidth() / 2), point.getY() - (bitmap.getHeight() / 2), this.f4449b);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return ((GestureDetector) this.f4452e.getValue()).onTouchEvent(event);
    }
}
