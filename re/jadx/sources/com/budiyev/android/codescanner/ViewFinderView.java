package com.budiyev.android.codescanner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewFinderView extends View {
    public int mFrameCornersRadius;
    public int mFrameCornersSize;
    public final Paint mFramePaint;
    public float mFrameRatioHeight;
    public float mFrameRatioWidth;
    public Rect mFrameRect;
    public float mFrameSize;
    public final Paint mMaskPaint;
    public final Path mPath;

    public ViewFinderView(@NonNull Context context) {
        super(context);
        this.mFrameCornersSize = 0;
        this.mFrameCornersRadius = 0;
        this.mFrameRatioWidth = 1.0f;
        this.mFrameRatioHeight = 1.0f;
        this.mFrameSize = 0.75f;
        Paint paint = new Paint(1);
        this.mMaskPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.mFramePaint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        this.mPath = path;
    }

    public final void invalidateFrameRect(int i2, int i3) {
        int iRound;
        int iRound2;
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        float f2 = i2;
        float f3 = i3;
        float f4 = f2 / f3;
        float f5 = this.mFrameRatioWidth / this.mFrameRatioHeight;
        if (f4 <= f5) {
            iRound2 = Math.round(f2 * this.mFrameSize);
            iRound = Math.round(iRound2 / f5);
        } else {
            iRound = Math.round(f3 * this.mFrameSize);
            iRound2 = Math.round(iRound * f5);
        }
        int i4 = (i2 - iRound2) / 2;
        int i5 = (i3 - iRound) / 2;
        this.mFrameRect = new Rect(i4, i5, iRound2 + i4, iRound + i5);
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        Rect rect = this.mFrameRect;
        if (rect == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float f2 = rect.mTop;
        float f3 = rect.mLeft;
        float f4 = rect.mRight;
        float f5 = rect.mBottom;
        float f6 = this.mFrameCornersSize;
        float f7 = this.mFrameCornersRadius;
        Paint paint = this.mFramePaint;
        Paint paint2 = this.mMaskPaint;
        Path path = this.mPath;
        if (f7 <= 0.0f) {
            path.reset();
            path.moveTo(f3, f2);
            path.lineTo(f4, f2);
            path.lineTo(f4, f5);
            path.lineTo(f3, f5);
            path.lineTo(f3, f2);
            path.moveTo(0.0f, 0.0f);
            float f8 = width;
            path.lineTo(f8, 0.0f);
            float f9 = height;
            path.lineTo(f8, f9);
            path.lineTo(0.0f, f9);
            path.lineTo(0.0f, 0.0f);
            canvas.drawPath(path, paint2);
            path.reset();
            float f10 = f2 + f6;
            path.moveTo(f3, f10);
            path.lineTo(f3, f2);
            float f11 = f3 + f6;
            path.lineTo(f11, f2);
            float f12 = f4 - f6;
            path.moveTo(f12, f2);
            path.lineTo(f4, f2);
            path.lineTo(f4, f10);
            float f13 = f5 - f6;
            path.moveTo(f4, f13);
            path.lineTo(f4, f5);
            path.lineTo(f12, f5);
            path.moveTo(f11, f5);
            path.lineTo(f3, f5);
            path.lineTo(f3, f13);
            canvas.drawPath(path, paint);
            return;
        }
        float fMin = Math.min(f7, Math.max(f6 - 1.0f, 0.0f));
        path.reset();
        float f14 = f2 + fMin;
        path.moveTo(f3, f14);
        float f15 = f3 + fMin;
        path.quadTo(f3, f2, f15, f2);
        float f16 = f4 - fMin;
        path.lineTo(f16, f2);
        path.quadTo(f4, f2, f4, f14);
        float f17 = f5 - fMin;
        path.lineTo(f4, f17);
        path.quadTo(f4, f5, f16, f5);
        path.lineTo(f15, f5);
        path.quadTo(f3, f5, f3, f17);
        path.lineTo(f3, f14);
        path.moveTo(0.0f, 0.0f);
        float f18 = width;
        path.lineTo(f18, 0.0f);
        float f19 = height;
        path.lineTo(f18, f19);
        path.lineTo(0.0f, f19);
        path.lineTo(0.0f, 0.0f);
        canvas.drawPath(path, paint2);
        path.reset();
        float f20 = f2 + f6;
        path.moveTo(f3, f20);
        path.lineTo(f3, f14);
        path.quadTo(f3, f2, f15, f2);
        float f21 = f3 + f6;
        path.lineTo(f21, f2);
        float f22 = f4 - f6;
        path.moveTo(f22, f2);
        path.lineTo(f16, f2);
        path.quadTo(f4, f2, f4, f14);
        path.lineTo(f4, f20);
        float f23 = f5 - f6;
        path.moveTo(f4, f23);
        path.lineTo(f4, f17);
        path.quadTo(f4, f5, f16, f5);
        path.lineTo(f22, f5);
        path.moveTo(f21, f5);
        path.lineTo(f15, f5);
        path.quadTo(f3, f5, f3, f17);
        path.lineTo(f3, f23);
        canvas.drawPath(path, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        invalidateFrameRect(i4 - i2, i5 - i3);
    }
}
