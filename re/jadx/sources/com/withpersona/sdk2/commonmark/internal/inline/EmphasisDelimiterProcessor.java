package com.withpersona.sdk2.commonmark.internal.inline;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda3;
import com.withpersona.sdk2.commonmark.internal.Delimiter;
import com.withpersona.sdk2.commonmark.node.Emphasis;
import com.withpersona.sdk2.commonmark.node.Node;
import com.withpersona.sdk2.commonmark.node.Nodes;
import com.withpersona.sdk2.commonmark.node.SourceSpan;
import com.withpersona.sdk2.commonmark.node.SourceSpans;
import com.withpersona.sdk2.commonmark.node.StrongEmphasis;
import com.withpersona.sdk2.commonmark.node.Text;
import com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes19.dex */
public abstract class EmphasisDelimiterProcessor implements DelimiterProcessor {
    public final char delimiterChar;

    public EmphasisDelimiterProcessor(char c2) {
        this.delimiterChar = c2;
    }

    @Override // com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor
    public final char getClosingCharacter() {
        return this.delimiterChar;
    }

    @Override // com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor
    public final int getMinLength() {
        return 1;
    }

    @Override // com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor
    public final char getOpeningCharacter() {
        return this.delimiterChar;
    }

    @Override // com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor
    public final int process(Delimiter delimiter, Delimiter delimiter2) {
        Node emphasis;
        ArrayList arrayList = delimiter2.characters;
        boolean z2 = delimiter.canClose;
        ArrayList arrayList2 = delimiter.characters;
        if (z2 || delimiter2.canOpen) {
            int i2 = delimiter2.originalLength;
            if (i2 % 3 != 0 && (delimiter.originalLength + i2) % 3 == 0) {
                return 0;
            }
        }
        int size = arrayList2.size();
        char c2 = this.delimiterChar;
        int i3 = 2;
        if (size < 2 || arrayList.size() < 2) {
            String.valueOf(c2);
            emphasis = new Emphasis();
            i3 = 1;
        } else {
            String.valueOf(c2);
            emphasis = new StrongEmphasis();
        }
        SourceSpans sourceSpansEmpty = SourceSpans.empty();
        if (i3 > arrayList2.size()) {
            throw new IllegalArgumentException("length must be between 1 and " + arrayList2.size() + ", was " + i3);
        }
        List listSubList = arrayList2.subList(arrayList2.size() - i3, arrayList2.size());
        sourceSpansEmpty.getClass();
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            ArrayList arrayList3 = ((Node) it.next()).sourceSpans;
            sourceSpansEmpty.addAll(arrayList3 != null ? Collections.unmodifiableList(arrayList3) : Collections.EMPTY_LIST);
        }
        Text text = (Text) Transition$$ExternalSyntheticLambda3.m(1, arrayList2);
        for (Node node : Nodes.between(text, (Text) arrayList.get(0))) {
            emphasis.appendChild(node);
            ArrayList arrayList4 = node.sourceSpans;
            sourceSpansEmpty.addAll(arrayList4 != null ? Collections.unmodifiableList(arrayList4) : Collections.EMPTY_LIST);
        }
        if (i3 > arrayList.size()) {
            throw new IllegalArgumentException("length must be between 1 and " + arrayList.size() + ", was " + i3);
        }
        Iterator it2 = arrayList.subList(0, i3).iterator();
        while (it2.hasNext()) {
            ArrayList arrayList5 = ((Node) it2.next()).sourceSpans;
            sourceSpansEmpty.addAll(arrayList5 != null ? Collections.unmodifiableList(arrayList5) : Collections.EMPTY_LIST);
        }
        List<SourceSpan> list = sourceSpansEmpty.sourceSpans;
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        emphasis.setSourceSpans(list);
        text.getClass();
        emphasis.unlink();
        Node node2 = text.next;
        emphasis.next = node2;
        if (node2 != null) {
            node2.prev = emphasis;
        }
        emphasis.prev = text;
        text.next = emphasis;
        Node node3 = text.parent;
        emphasis.parent = node3;
        if (emphasis.next == null) {
            node3.lastChild = emphasis;
        }
        return i3;
    }
}
