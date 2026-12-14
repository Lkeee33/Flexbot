package com.withpersona.sdk2.commonmark.node;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes19.dex */
public class SourceSpans {
    public ArrayList sourceSpans;

    public static SourceSpans empty() {
        return new SourceSpans();
    }

    public final void addAll(List<SourceSpan> list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.sourceSpans == null) {
            this.sourceSpans = new ArrayList();
        }
        if (this.sourceSpans.isEmpty()) {
            this.sourceSpans.addAll(list);
            return;
        }
        int size = this.sourceSpans.size() - 1;
        SourceSpan sourceSpan = (SourceSpan) this.sourceSpans.get(size);
        SourceSpan sourceSpan2 = list.get(0);
        int i2 = sourceSpan.inputIndex;
        int i3 = sourceSpan.length;
        if (i2 + i3 != sourceSpan2.inputIndex) {
            this.sourceSpans.addAll(list);
        } else {
            this.sourceSpans.set(size, SourceSpan.of(sourceSpan.lineIndex, sourceSpan.columnIndex, i2, i3 + sourceSpan2.length));
            this.sourceSpans.addAll(list.subList(1, list.size()));
        }
    }
}
