package com.withpersona.sdk2.commonmark.node;

import com.withpersona.sdk2.markwon.MarkwonVisitor;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
public abstract class Node {
    public Node parent = null;
    public Node firstChild = null;
    public Node lastChild = null;
    public Node prev = null;
    public Node next = null;
    public ArrayList sourceSpans = null;

    public abstract void accept(MarkwonVisitor markwonVisitor);

    public void appendChild(Node node) {
        node.unlink();
        node.setParent(this);
        Node node2 = this.lastChild;
        if (node2 != null) {
            node2.next = node;
            node.prev = node2;
        } else {
            this.firstChild = node;
        }
        this.lastChild = node;
    }

    public Node getParent() {
        return this.parent;
    }

    public void setParent(Node node) {
        this.parent = node;
    }

    public final void setSourceSpans(List<SourceSpan> list) {
        if (list.isEmpty()) {
            this.sourceSpans = null;
        } else {
            this.sourceSpans = new ArrayList(list);
        }
    }

    public final String toString() {
        return getClass().getSimpleName() + VectorFormat.DEFAULT_PREFIX + toStringAttributes() + VectorFormat.DEFAULT_SUFFIX;
    }

    public String toStringAttributes() {
        return "";
    }

    public final void unlink() {
        Node node = this.prev;
        if (node != null) {
            node.next = this.next;
        } else {
            Node node2 = this.parent;
            if (node2 != null) {
                node2.firstChild = this.next;
            }
        }
        Node node3 = this.next;
        if (node3 != null) {
            node3.prev = node;
        } else {
            Node node4 = this.parent;
            if (node4 != null) {
                node4.lastChild = node;
            }
        }
        this.parent = null;
        this.next = null;
        this.prev = null;
    }
}
