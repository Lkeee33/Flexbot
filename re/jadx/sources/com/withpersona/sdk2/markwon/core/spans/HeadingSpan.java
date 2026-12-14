package com.withpersona.sdk2.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.markwon.core.MarkwonTheme;
import com.withpersona.sdk2.markwon.utils.ColorUtils;
import com.withpersona.sdk2.markwon.utils.LeadingMarginUtils;

/* JADX INFO: loaded from: classes19.dex */
public final class HeadingSpan extends MetricAffectingSpan implements LeadingMarginSpan {
    public final int level;
    public final MarkwonTheme theme;
    public final Rect rect = ObjectsPool.rect();
    public final Paint paint = ObjectsPool.paint();

    public HeadingSpan(@NonNull MarkwonTheme markwonTheme, @IntRange(from = 1, to = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) int i2) {
        this.theme = markwonTheme;
        this.level = i2;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z2, Layout layout) {
        int width;
        int i9 = this.level;
        if ((i9 == 1 || i9 == 2) && LeadingMarginUtils.selfEnd(i8, charSequence, this)) {
            Paint paint2 = this.paint;
            paint2.set(paint);
            MarkwonTheme markwonTheme = this.theme;
            markwonTheme.getClass();
            paint2.setColor(ColorUtils.applyAlpha(paint2.getColor(), 75));
            paint2.setStyle(Paint.Style.FILL);
            int i10 = markwonTheme.headingBreakHeight;
            if (i10 >= 0) {
                paint2.setStrokeWidth(i10);
            }
            float strokeWidth = paint2.getStrokeWidth();
            if (strokeWidth > 0.0f) {
                int i11 = (int) ((i6 - strokeWidth) + 0.5f);
                if (i3 > 0) {
                    width = canvas.getWidth();
                } else {
                    width = i2;
                    i2 -= canvas.getWidth();
                }
                Rect rect = this.rect;
                rect.set(i2, i11, width, i6);
                canvas.drawRect(rect, paint2);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z2) {
        return 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        this.theme.applyHeadingTextStyle(textPaint, this.level);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        this.theme.applyHeadingTextStyle(textPaint, this.level);
    }
}
