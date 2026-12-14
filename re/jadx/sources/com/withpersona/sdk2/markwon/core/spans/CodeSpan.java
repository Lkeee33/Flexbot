package com.withpersona.sdk2.markwon.core.spans;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.markwon.core.MarkwonTheme;
import com.withpersona.sdk2.markwon.utils.ColorUtils;

/* JADX INFO: loaded from: classes19.dex */
public final class CodeSpan extends MetricAffectingSpan {
    public final MarkwonTheme theme;

    public CodeSpan(@NonNull MarkwonTheme markwonTheme) {
        this.theme = markwonTheme;
    }

    public final void apply(TextPaint textPaint) {
        this.theme.getClass();
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setTextSize(textPaint.getTextSize() * 0.87f);
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        apply(textPaint);
        this.theme.getClass();
        textPaint.bgColor = ColorUtils.applyAlpha(textPaint.getColor(), 25);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        apply(textPaint);
    }
}
