package com.amazon.kirchhoff.graph;

import com.amazon.kirchhoff.nodes.DataNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NodePath.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/amazon/kirchhoff/graph/NodePath;", "", "<init>", "()V", "startNode", "Lcom/amazon/kirchhoff/graph/NodePath$Node;", "getStartNode", "()Lcom/amazon/kirchhoff/graph/NodePath$Node;", "setStartNode", "(Lcom/amazon/kirchhoff/graph/NodePath$Node;)V", "elements", "", "Lcom/amazon/kirchhoff/nodes/DataNode;", "getElements", "()Ljava/util/List;", "findElements", "", "node", "", "Node", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NodePath {
    private Node startNode;

    /* JADX INFO: compiled from: NodePath.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/kirchhoff/graph/NodePath$Node;", "", "graphNode", "Lcom/amazon/kirchhoff/nodes/DataNode;", "consumers", "Ljava/util/Stack;", "<init>", "(Lcom/amazon/kirchhoff/nodes/DataNode;Ljava/util/Stack;)V", "getGraphNode", "()Lcom/amazon/kirchhoff/nodes/DataNode;", "getConsumers", "()Ljava/util/Stack;", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Node {
        private final Stack<Node> consumers;
        private final DataNode graphNode;

        public Node(DataNode graphNode, Stack<Node> consumers) {
            Intrinsics.checkNotNullParameter(graphNode, "graphNode");
            Intrinsics.checkNotNullParameter(consumers, "consumers");
            this.graphNode = graphNode;
            this.consumers = consumers;
        }

        public /* synthetic */ Node(DataNode dataNode, Stack stack, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(dataNode, (i2 & 2) != 0 ? new Stack() : stack);
        }

        public final Stack<Node> getConsumers() {
            return this.consumers;
        }

        public final DataNode getGraphNode() {
            return this.graphNode;
        }
    }

    private final void findElements(Node node, Set<Node> elements) {
        Iterator<Node> it = node.getConsumers().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Node next = it.next();
            if (elements.contains(next)) {
                return;
            }
            Intrinsics.checkNotNull(next);
            elements.add(next);
            findElements(next, elements);
        }
    }

    public final List<DataNode> getElements() {
        Node node = this.startNode;
        if (node == null) {
            return null;
        }
        Set<Node> setMutableSetOf = SetsKt__SetsKt.mutableSetOf(node);
        findElements(node, setMutableSetOf);
        Set<Node> set = setMutableSetOf;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((Node) it.next()).getGraphNode());
        }
        return arrayList;
    }

    public final Node getStartNode() {
        return this.startNode;
    }

    public final void setStartNode(Node node) {
        this.startNode = node;
    }
}
