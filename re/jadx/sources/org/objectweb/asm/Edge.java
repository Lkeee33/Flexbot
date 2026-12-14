package org.objectweb.asm;

/* JADX INFO: loaded from: classes21.dex */
public final class Edge {
    static final int EXCEPTION = Integer.MAX_VALUE;
    static final int JUMP = 0;
    public final int info;
    public Edge nextEdge;
    public final Label successor;

    public Edge(int i2, Label label, Edge edge) {
        this.info = i2;
        this.successor = label;
        this.nextEdge = edge;
    }
}
