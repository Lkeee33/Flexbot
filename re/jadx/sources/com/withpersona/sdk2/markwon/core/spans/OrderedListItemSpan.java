package com.withpersona.sdk2.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.markwon.core.MarkwonTheme;
import com.withpersona.sdk2.markwon.utils.LeadingMarginUtils;

/* JADX INFO: loaded from: classes19.dex */
public final class OrderedListItemSpan implements LeadingMarginSpan {
    public int margin;
    public final String number;
    public final Paint paint = ObjectsPool.paint();
    public final MarkwonTheme theme;

    public OrderedListItemSpan(@NonNull MarkwonTheme markwonTheme, @NonNull String str) {
        this.theme = markwonTheme;
        this.number = str;
    }

    public static void measure(@NonNull TextView textView, @NonNull CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            OrderedListItemSpan[] orderedListItemSpanArr = (OrderedListItemSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), OrderedListItemSpan.class);
            if (orderedListItemSpanArr != null) {
                TextPaint paint = textView.getPaint();
                for (OrderedListItemSpan orderedListItemSpan : orderedListItemSpanArr) {
                    orderedListItemSpan.margin = (int) (paint.measureText(orderedListItemSpan.number) + 0.5f);
                }
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z2, Layout layout) {
        int i9;
        if (z2 && LeadingMarginUtils.selfStart(i7, charSequence, this)) {
            Paint paint2 = this.paint;
            paint2.set(paint);
            MarkwonTheme markwonTheme = this.theme;
            markwonTheme.getClass();
            paint2.setColor(paint2.getColor());
            int i10 = markwonTheme.bulletListItemStrokeWidth;
            if (i10 != 0) {
                paint2.setStrokeWidth(i10);
            }
            String str = this.number;
            int iMeasureText = (int) (paint2.measureText(str) + 0.5f);
            int i11 = markwonTheme.blockMargin;
            if (iMeasureText > i11) {
                this.margin = iMeasureText;
                i11 = iMeasureText;
            } else {
                this.margin = 0;
            }
            if (i3 > 0) {
                i9 = ((i11 * i3) + i2) - iMeasureText;
            } else {
                i9 = (i11 - iMeasureText) + (i3 * i11) + i2;
            }
            canvas.drawText(str, i9, i5, paint2);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z2) {
        return Math.max(this.margin, this.theme.blockMargin);
    }
}
