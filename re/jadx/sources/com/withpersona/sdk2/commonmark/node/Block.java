package com.withpersona.sdk2.commonmark.node;

/* JADX INFO: loaded from: classes19.dex */
public abstract class Block extends Node {
    @Override // com.withpersona.sdk2.commonmark.node.Node
    public final Node getParent() {
        return (Block) this.parent;
    }

    @Override // com.withpersona.sdk2.commonmark.node.Node
    public final void setParent(Node node) {
        if (!(node instanceof Block)) {
            throw new IllegalArgumentException("Parent of block must also be block (can not be inline)");
        }
        this.parent = node;
    }
}
