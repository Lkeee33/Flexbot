package com.scandit.datacapture.barcode.internal.module.count.ui.cluster;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class p extends View {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f4460h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f4461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f4463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f4464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f4465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w f4467g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4461a = CollectionsKt__CollectionsKt.emptyList();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.f4462b = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(PixelExtensionsKt.pxFromDp(1.0f, context));
        this.f4463c = paint2;
        this.f4464d = new o(this);
        this.f4465e = LazyKt.lazy(new m(context, this));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setImportantForAccessibility(2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        for (D d2 : this.f4461a) {
            int i2 = d2.f4432c;
            if (i2 != 0) {
                Path path = d2.f4434e;
                Paint paint = this.f4462b;
                paint.setColor(i2);
                Unit unit = Unit.INSTANCE;
                canvas.drawPath(path, paint);
                canvas.drawPath(path, this.f4463c);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return ((GestureDetector) this.f4465e.getValue()).onTouchEvent(event);
    }
}
