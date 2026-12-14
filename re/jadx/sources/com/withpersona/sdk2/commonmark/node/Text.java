package com.withpersona.sdk2.commonmark.node;

import com.withpersona.sdk2.markwon.MarkwonVisitor;
import com.withpersona.sdk2.markwon.MarkwonVisitorImpl;

/* JADX INFO: loaded from: classes19.dex */
public class Text extends Node {
    public String literal;

    public Text() {
    }

    public Text(String str) {
        this.literal = str;
    }

    @Override // com.withpersona.sdk2.commonmark.node.Node
    public final void accept(MarkwonVisitor markwonVisitor) {
        ((MarkwonVisitorImpl) markwonVisitor).visit(this);
    }

    @Override // com.withpersona.sdk2.commonmark.node.Node
    public final String toStringAttributes() {
        return "literal=" + this.literal;
    }
}
