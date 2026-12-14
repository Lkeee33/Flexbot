package com.withpersona.sdk2.commonmark.node;

import java.util.Iterator;

/* JADX INFO: loaded from: classes19.dex */
public class Nodes {

    public static class NodeIterable implements Iterable<Node> {
        public final Node end;
        public final Node first;

        public NodeIterable(Node node, Node node2) {
            this.first = node;
            this.end = node2;
        }

        @Override // java.lang.Iterable
        public final Iterator<Node> iterator() {
            return new NodeIterator(this.first, this.end);
        }
    }

    public static class NodeIterator implements Iterator<Node> {
        public final Node end;
        public Node node;

        public NodeIterator(Node node, Node node2) {
            this.node = node;
            this.end = node2;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Node node = this.node;
            return (node == null || node == this.end) ? false : true;
        }

        @Override // java.util.Iterator
        public final Node next() {
            Node node = this.node;
            this.node = node.next;
            return node;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    private Nodes() {
    }

    public static Iterable<Node> between(Node node, Node node2) {
        return new NodeIterable(node.next, node2);
    }
}
