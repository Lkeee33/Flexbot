package com.withpersona.sdk2.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.markwon.core.MarkwonTheme;
import com.withpersona.sdk2.markwon.utils.ColorUtils;

/* JADX INFO: loaded from: classes19.dex */
public final class BlockQuoteSpan implements LeadingMarginSpan {
    public final MarkwonTheme theme;
    public final Rect rect = ObjectsPool.rect();
    public final Paint paint = ObjectsPool.paint();

    public BlockQuoteSpan(@NonNull MarkwonTheme markwonTheme) {
        this.theme = markwonTheme;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z2, Layout layout) {
        MarkwonTheme markwonTheme = this.theme;
        int i9 = markwonTheme.blockQuoteWidth;
        if (i9 == 0) {
            i9 = (int) ((markwonTheme.blockMargin * 0.25f) + 0.5f);
        }
        Paint paint2 = this.paint;
        paint2.set(paint);
        int iApplyAlpha = ColorUtils.applyAlpha(paint2.getColor(), 25);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(iApplyAlpha);
        int i10 = i3 * i9;
        int i11 = i2 + i10;
        int i12 = i10 + i11;
        int iMin = Math.min(i11, i12);
        int iMax = Math.max(i11, i12);
        Rect rect = this.rect;
        rect.set(iMin, i4, iMax, i6);
        canvas.drawRect(rect, paint2);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z2) {
        return this.theme.blockMargin;
    }
}
