package com.withpersona.sdk2.commonmark.node;

import com.withpersona.sdk2.markwon.MarkwonVisitor;
import com.withpersona.sdk2.markwon.MarkwonVisitorImpl;

/* JADX INFO: loaded from: classes19.dex */
public class Link extends Node {
    public final String destination;
    public final String title;

    public Link() {
    }

    public Link(String str, String str2) {
        this.destination = str;
        this.title = str2;
    }

    @Override // com.withpersona.sdk2.commonmark.node.Node
    public final void accept(MarkwonVisitor markwonVisitor) {
        ((MarkwonVisitorImpl) markwonVisitor).visit(this);
    }

    @Override // com.withpersona.sdk2.commonmark.node.Node
    public final String toStringAttributes() {
        return "destination=" + this.destination + ", title=" + this.title;
    }
}
