package com.withpersona.sdk2.markwon.core;

import androidx.annotation.NonNull;
import com.withpersona.sdk2.commonmark.node.Node;
import com.withpersona.sdk2.markwon.MarkwonVisitor;
import com.withpersona.sdk2.markwon.MarkwonVisitorImpl;

/* JADX INFO: loaded from: classes19.dex */
public class SimpleBlockNodeVisitor implements MarkwonVisitor.NodeVisitor<Node> {
    @Override // com.withpersona.sdk2.markwon.MarkwonVisitor.NodeVisitor
    public final void visit(@NonNull MarkwonVisitorImpl markwonVisitorImpl, @NonNull Node node) {
        markwonVisitorImpl.ensureNewLine();
        int length = markwonVisitorImpl.length();
        markwonVisitorImpl.visitChildren(node);
        markwonVisitorImpl.setSpansForNodeOptional(node, length);
        markwonVisitorImpl.blockEnd(node);
    }
}
