package com.withpersona.sdk2.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.markwon.core.MarkwonTheme;
import com.withpersona.sdk2.markwon.utils.ColorUtils;

/* JADX INFO: loaded from: classes19.dex */
public final class CodeBlockSpan extends MetricAffectingSpan implements LeadingMarginSpan {
    public final MarkwonTheme theme;
    public final Rect rect = ObjectsPool.rect();
    public final Paint paint = ObjectsPool.paint();

    public CodeBlockSpan(@NonNull MarkwonTheme markwonTheme) {
        this.theme = markwonTheme;
    }

    public final void apply(TextPaint textPaint) {
        this.theme.getClass();
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setTextSize(textPaint.getTextSize() * 0.87f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z2, Layout layout) {
        int width;
        Paint.Style style = Paint.Style.FILL;
        Paint paint2 = this.paint;
        paint2.setStyle(style);
        this.theme.getClass();
        paint2.setColor(ColorUtils.applyAlpha(paint.getColor(), 25));
        if (i3 > 0) {
            width = canvas.getWidth();
        } else {
            i2 -= canvas.getWidth();
            width = i2;
        }
        Rect rect = this.rect;
        rect.set(i2, i4, width, i6);
        canvas.drawRect(rect, paint2);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z2) {
        return this.theme.codeBlockMargin;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        apply(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        apply(textPaint);
    }
}
