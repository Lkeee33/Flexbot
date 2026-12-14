package com.withpersona.sdk2.commonmark.node;

import com.withpersona.sdk2.markwon.MarkwonVisitor;
import com.withpersona.sdk2.markwon.MarkwonVisitorImpl;

/* JADX INFO: loaded from: classes19.dex */
public class Image extends Node {
    public String destination;
    public String title;

    @Override // com.withpersona.sdk2.commonmark.node.Node
    public final void accept(MarkwonVisitor markwonVisitor) {
        ((MarkwonVisitorImpl) markwonVisitor).visit(this);
    }

    @Override // com.withpersona.sdk2.commonmark.node.Node
    public final String toStringAttributes() {
        return "destination=" + this.destination + ", title=" + this.title;
    }
}
