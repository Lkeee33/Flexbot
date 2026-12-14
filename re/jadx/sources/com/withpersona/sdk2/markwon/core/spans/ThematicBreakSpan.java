package com.withpersona.sdk2.markwon.core.spans;

import a.Z$$ExternalSyntheticOutline0;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.markwon.core.MarkwonTheme;
import com.withpersona.sdk2.markwon.utils.ColorUtils;

/* JADX INFO: loaded from: classes19.dex */
public final class ThematicBreakSpan implements LeadingMarginSpan {
    public final MarkwonTheme theme;
    public final Rect rect = ObjectsPool.rect();
    public final Paint paint = ObjectsPool.paint();

    public ThematicBreakSpan(@NonNull MarkwonTheme markwonTheme) {
        this.theme = markwonTheme;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z2, Layout layout) {
        int width;
        int iM = Z$$ExternalSyntheticOutline0.m(i6, i4, 2, i4);
        Paint paint2 = this.paint;
        paint2.set(paint);
        MarkwonTheme markwonTheme = this.theme;
        markwonTheme.getClass();
        paint2.setColor(ColorUtils.applyAlpha(paint2.getColor(), 25));
        paint2.setStyle(Paint.Style.FILL);
        int i9 = markwonTheme.thematicBreakHeight;
        if (i9 >= 0) {
            paint2.setStrokeWidth(i9);
        }
        int strokeWidth = (int) ((((int) (paint2.getStrokeWidth() + 0.5f)) / 2.0f) + 0.5f);
        if (i3 > 0) {
            width = canvas.getWidth();
        } else {
            width = i2;
            i2 -= canvas.getWidth();
        }
        Rect rect = this.rect;
        rect.set(i2, iM - strokeWidth, width, iM + strokeWidth);
        canvas.drawRect(rect, paint2);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z2) {
        return 0;
    }
}
