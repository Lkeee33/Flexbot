package com.withpersona.sdk2.commonmark.node;

import com.withpersona.sdk2.markwon.MarkwonVisitor;
import com.withpersona.sdk2.markwon.MarkwonVisitorImpl;

/* JADX INFO: loaded from: classes19.dex */
public class BulletList extends ListBlock {
    public String marker;

    @Override // com.withpersona.sdk2.commonmark.node.Node
    public final void accept(MarkwonVisitor markwonVisitor) {
        ((MarkwonVisitorImpl) markwonVisitor).visit(this);
    }
}
