package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes15.dex */
@SuppressLint({"ViewConstructor"})
public final class SymbolView extends GroupView {
    public String mAlign;
    public int mMeetOrSlice;
    public float mMinX;
    public float mMinY;
    public float mVbHeight;
    public float mVbWidth;

    @Override // com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f2) {
        saveDefinition();
    }

    public final void drawSymbol(Canvas canvas, float f2, float f3, Paint paint, float f4) {
        if (this.mAlign != null) {
            float f5 = this.mMinX;
            float f6 = this.mScale;
            float f7 = this.mMinY;
            canvas.concat(ViewBox.getTransform(new RectF(f5 * f6, f7 * f6, (f5 + this.mVbWidth) * f6, (f7 + this.mVbHeight) * f6), new RectF(0.0f, 0.0f, f3, f4), this.mAlign, this.mMeetOrSlice));
            super.draw(canvas, paint, f2);
        }
    }
}
