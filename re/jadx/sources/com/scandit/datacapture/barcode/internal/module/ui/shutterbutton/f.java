package com.scandit.datacapture.barcode.internal.module.ui.shutterbutton;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.FrameLayout;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.barcode.internal.module.extensions.a;
import com.scandit.datacapture.barcode.internal.module.ui.animation.PulsingView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class f extends FrameLayout implements Animatable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Lazy f5589b = LazyKt.lazy(e.f5588a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PulsingView f5590a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setForeground(context.getDrawable(R$drawable.sc_button_shutter_play_pause));
        setClipChildren(false);
        int iIntValue = ((Number) f5589b.getValue()).intValue();
        int intrinsicWidth = getForeground().getIntrinsicWidth();
        Intrinsics.checkNotNullParameter(this, "container");
        int[] gradientColors = {a.a(-1, 0), a.a(-1, 0), -1};
        Intrinsics.checkNotNullParameter(this, "container");
        Intrinsics.checkNotNullParameter(gradientColors, "gradientColors");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        PulsingView pulsingView = new PulsingView(context2, iIntValue, intrinsicWidth, gradientColors);
        addView(pulsingView, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIntValue, iIntValue);
        layoutParams.gravity = 17;
        pulsingView.setLayoutParams(layoutParams);
        this.f5590a = pulsingView;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f5590a.f5493f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getForeground().getIntrinsicWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getForeground().getIntrinsicHeight(), 1073741824));
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f5590a.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f5590a.stop();
    }
}
