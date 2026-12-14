package com.scandit.datacapture.barcode.internal.module.find.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.FrameLayout;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.barcode.R$color;
import com.scandit.datacapture.barcode.internal.module.ui.animation.PulsingView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class m extends FrameLayout implements Animatable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy f5015f = LazyKt.lazy(C3034h.f5013a);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy f5016g = LazyKt.lazy(C3031e.f5008a);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f5017h = LazyKt.lazy(C3030d.f5006a);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lazy f5018i = LazyKt.lazy(C3029c.f4984a);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Lazy f5019j = LazyKt.lazy(C3032f.f5010a);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Lazy f5020k = LazyKt.lazy(C3033g.f5012a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f5021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f5022b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PulsingView f5023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(R$color.sc_barcode_find_dot_default, context.getTheme()));
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f5021a = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor(-1);
        this.f5022b = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(style);
        paint3.setColor(-1);
        setClickable(true);
        setFocusable(true);
        setElevation(((Number) f5019j.getValue()).floatValue());
        setClipChildren(false);
        int iIntValue = ((Number) f5020k.getValue()).intValue();
        int color = paint.getColor();
        int[] gradientColors = {com.scandit.datacapture.barcode.internal.module.extensions.a.a(color, 0), com.scandit.datacapture.barcode.internal.module.extensions.a.a(color, ErrorCode.TE_GET_TRANSPORTER_DETAILS)};
        Intrinsics.checkNotNullParameter(this, "container");
        Intrinsics.checkNotNullParameter(gradientColors, "gradientColors");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        PulsingView pulsingView = new PulsingView(context2, iIntValue, 0, gradientColors);
        addView(pulsingView, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIntValue, iIntValue);
        layoutParams.gravity = 17;
        pulsingView.setLayoutParams(layoutParams);
        this.f5023d = pulsingView;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        canvas.drawCircle(C3035i.b(), C3035i.b(), C3035i.b(), this.f5022b);
        canvas.drawCircle(C3035i.b(), C3035i.b(), C3035i.b() - ((Number) f5018i.getValue()).floatValue(), this.f5021a);
    }

    @Override // android.view.View
    public final int getMinimumHeight() {
        return C3035i.a();
    }

    @Override // android.view.View
    public final int getMinimumWidth() {
        return C3035i.a();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f5023d.f5493f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(C3035i.a(), 1073741824);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        setOutlineProvider(new C3028b(this, i2, i3));
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f5023d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f5023d.stop();
    }
}
