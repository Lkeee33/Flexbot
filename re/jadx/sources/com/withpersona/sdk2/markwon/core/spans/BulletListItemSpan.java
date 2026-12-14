package com.withpersona.sdk2.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.markwon.core.MarkwonTheme;
import com.withpersona.sdk2.markwon.utils.LeadingMarginUtils;

/* JADX INFO: loaded from: classes19.dex */
public final class BulletListItemSpan implements LeadingMarginSpan {
    private static final boolean IS_NOUGAT = false;
    public final int level;
    public final MarkwonTheme theme;
    public final Paint paint = ObjectsPool.paint();
    public final RectF circle = ObjectsPool.rectF();
    public final Rect rectangle = ObjectsPool.rect();

    public BulletListItemSpan(@NonNull MarkwonTheme markwonTheme, @IntRange(from = 0) int i2) {
        this.theme = markwonTheme;
        this.level = i2;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z2, Layout layout) {
        int iMin;
        int iMax;
        RectF rectF = this.circle;
        Rect rect = this.rectangle;
        if (z2 && LeadingMarginUtils.selfStart(i7, charSequence, this)) {
            Paint paint2 = this.paint;
            paint2.set(paint);
            MarkwonTheme markwonTheme = this.theme;
            markwonTheme.getClass();
            int i9 = markwonTheme.blockMargin;
            paint2.setColor(paint2.getColor());
            int i10 = markwonTheme.bulletListItemStrokeWidth;
            if (i10 != 0) {
                paint2.setStrokeWidth(i10);
            }
            int iSave = canvas.save();
            try {
                int iMin2 = Math.min(i9, (int) ((paint2.descent() - paint2.ascent()) + 0.5f)) / 2;
                int i11 = (i9 - iMin2) / 2;
                boolean z3 = IS_NOUGAT;
                int i12 = this.level;
                if (z3) {
                    int width = i3 < 0 ? i2 - (layout.getWidth() - (i9 * i12)) : (i9 * i12) - i2;
                    int i13 = (i11 * i3) + i2;
                    int i14 = (i3 * iMin2) + i13;
                    int i15 = i3 * width;
                    iMin = Math.min(i13, i14) + i15;
                    iMax = Math.max(i13, i14) + i15;
                } else {
                    if (i3 <= 0) {
                        i2 -= i9;
                    }
                    iMin = i2 + i11;
                    iMax = iMin + iMin2;
                }
                int iDescent = (i5 + ((int) (((paint2.descent() + paint2.ascent()) / 2.0f) + 0.5f))) - (iMin2 / 2);
                int i16 = iMin2 + iDescent;
                if (i12 == 0 || i12 == 1) {
                    rectF.set(iMin, iDescent, iMax, i16);
                    paint2.setStyle(i12 == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                    canvas.drawOval(rectF, paint2);
                } else {
                    rect.set(iMin, iDescent, iMax, i16);
                    paint2.setStyle(Paint.Style.FILL);
                    canvas.drawRect(rect, paint2);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z2) {
        return this.theme.blockMargin;
    }
}
