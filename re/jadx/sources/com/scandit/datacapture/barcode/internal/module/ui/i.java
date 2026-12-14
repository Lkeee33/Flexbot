package com.scandit.datacapture.barcode.internal.module.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class i extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Outline f5515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f5516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f5517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f5518d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f5515a = outline;
        this.f5516b = new Path();
        View view = new View(context);
        this.f5517c = view;
        addView(view);
        view.setOutlineProvider(new h(this));
        setClipChildren(false);
        setClipToPadding(false);
        view.setClipToOutline(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            canvas.clipOutPath(this.f5516b);
            super.dispatchDraw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final float getElevation() {
        return this.f5517c.getElevation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        this.f5517c.layout(i2, i3, i4, i5);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.f5517c.measure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f2 = this.f5518d;
        Path path = this.f5516b;
        path.rewind();
        path.addRoundRect(getLeft(), getTop(), measuredWidth, measuredHeight, f2, f2, Path.Direction.CW);
        this.f5515a.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
    }

    @Override // android.view.View
    public final void setElevation(float f2) {
        View view = this.f5517c;
        view.setElevation(f2);
        view.clearAnimation();
    }
}
