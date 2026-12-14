package com.withpersona.sdk2.commonmark.parser;

import com.withpersona.sdk2.commonmark.node.SourceSpan;
import java.util.Objects;

/* JADX INFO: loaded from: classes19.dex */
public final class SourceLine {
    public final CharSequence content;
    public final SourceSpan sourceSpan;

    public SourceLine(CharSequence charSequence, SourceSpan sourceSpan) {
        Objects.requireNonNull(charSequence, "content must not be null");
        this.content = charSequence;
        this.sourceSpan = sourceSpan;
    }

    public static SourceLine of(CharSequence charSequence, SourceSpan sourceSpan) {
        return new SourceLine(charSequence, sourceSpan);
    }

    public final SourceLine substring(int i2, int i3) {
        int i4;
        CharSequence charSequenceSubSequence = this.content.subSequence(i2, i3);
        SourceSpan sourceSpan = this.sourceSpan;
        return of(charSequenceSubSequence, (sourceSpan == null || (i4 = i3 - i2) == 0) ? null : SourceSpan.of(sourceSpan.lineIndex, sourceSpan.columnIndex + i2, sourceSpan.inputIndex + i2, i4));
    }
}
