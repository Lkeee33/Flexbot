package com.withpersona.sdk2.commonmark.parser;

import com.withpersona.sdk2.commonmark.node.SourceSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes19.dex */
public class SourceLines {
    public final ArrayList lines = new ArrayList();

    public static SourceLines empty() {
        return new SourceLines();
    }

    public static SourceLines of(SourceLine sourceLine) {
        SourceLines sourceLines = new SourceLines();
        sourceLines.lines.add(sourceLine);
        return sourceLines;
    }

    public static SourceLines of(List<SourceLine> list) {
        SourceLines sourceLines = new SourceLines();
        sourceLines.lines.addAll(list);
        return sourceLines;
    }

    public final String getContent() {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.lines;
            if (i2 >= arrayList.size()) {
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append('\n');
            }
            sb.append(((SourceLine) arrayList.get(i2)).content);
            i2++;
        }
    }

    public final ArrayList getSourceSpans() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.lines.iterator();
        while (it.hasNext()) {
            SourceSpan sourceSpan = ((SourceLine) it.next()).sourceSpan;
            if (sourceSpan != null) {
                arrayList.add(sourceSpan);
            }
        }
        return arrayList;
    }
}
