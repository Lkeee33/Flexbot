package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes27.dex */
public class Viewfinder extends View {
    private final Context mContext;
    private Rect mFramingRect;
    private final Paint mPaint;

    public Viewfinder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        this.mPaint = new Paint(1);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Rect rect = this.mFramingRect;
        if (rect == null) {
            return;
        }
        this.mPaint.setColor(getResources().getColor(R.color.viewfinder_primary));
        this.mPaint.setAlpha(100);
        float f2 = this.mContext.getResources().getDisplayMetrics().density;
        int i2 = rect.left;
        float f3 = i2 / f2;
        int i3 = rect.right;
        float f4 = i3 / f2;
        int i4 = rect.top;
        float f5 = i4 / f2;
        int i5 = rect.bottom;
        float f6 = i5 / f2;
        float f7 = (i2 + i3) / (2.0f * f2);
        float f8 = (f7 - 45.0f) * f2;
        float f9 = (f7 - 20.0f) * f2;
        float f10 = i4 - 2;
        float f11 = i4 + 2;
        float f12 = i5 - 2;
        float f13 = i5 + 2;
        float f14 = i2 - 4;
        float f15 = i3 + 4;
        float f16 = (f3 + 10.0f) * f2;
        float f17 = (f4 - 53.0f) * f2;
        float f18 = (f3 + 53.0f) * f2;
        float f19 = (f4 - 10.0f) * f2;
        float f20 = (f5 + 10.0f) * f2;
        float f21 = (f5 + 22.0f) * f2;
        float f22 = (f6 - 22.0f) * f2;
        float f23 = (f6 - 10.0f) * f2;
        canvas.drawRect(f16, f10, f18, f11, this.mPaint);
        canvas.drawRect(f17, f10, f19, f11, this.mPaint);
        canvas.drawRect(f16, f12, f18, f13, this.mPaint);
        canvas.drawRect(f17, f12, f19, f13, this.mPaint);
        canvas.drawRect(f14, f20, rect.left, f21, this.mPaint);
        canvas.drawRect(rect.right, f20, f15, f21, this.mPaint);
        canvas.drawRect(f14, f22, rect.left, f23, this.mPaint);
        canvas.drawRect(rect.right, f22, f15, f23, this.mPaint);
        int i6 = rect.bottom;
        canvas.drawRect(f8, i6 + 1, f9, i6 + 20, this.mPaint);
        int i7 = rect.bottom;
        canvas.drawRect(f8, i7 - 10, f9, i7 - 1, this.mPaint);
        int i8 = rect.bottom;
        canvas.drawRect(f8, i8 - 32, f9, i8 - 12, this.mPaint);
        int i9 = rect.bottom;
        canvas.drawRect(f8, i9 - 51, f9, i9 - 36, this.mPaint);
        int i10 = rect.bottom;
        canvas.drawRect(f8, i10 - 62, f9, i10 - 53, this.mPaint);
        int i11 = rect.bottom;
        canvas.drawRect(f8, i11 - 70, f9, i11 - 64, this.mPaint);
        this.mPaint.setTextSize(40.0f);
        canvas.drawText(getResources().getString(R.string.camera_viewfinder_helper).toUpperCase(), f7 * f2, rect.bottom, this.mPaint);
    }

    public void setFramingRect(Rect rect) {
        this.mFramingRect = rect;
    }
}
