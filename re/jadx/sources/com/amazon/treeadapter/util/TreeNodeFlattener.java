package com.amazon.treeadapter.util;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import com.amazon.treeadapter.TreeNodeValue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreeNodeFlattener.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ)\u0010\u0004\u001a\u0002H\t\"\u000e\b\u0000\u0010\t*\b\u0012\u0004\u0012\u00020\u00060\n*\u00020\b2\u0006\u0010\u000b\u001a\u0002H\tH\u0002¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u0007\u001a\u00020\bJ)\u0010\r\u001a\u0002H\t\"\u000e\b\u0000\u0010\t*\b\u0012\u0004\u0012\u00020\u000e0\n*\u00020\b2\u0006\u0010\u000b\u001a\u0002H\tH\u0002¢\u0006\u0002\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/amazon/treeadapter/util/TreeNodeFlattener;", "", "<init>", "()V", "flattenVisible", "", "Lcom/amazon/treeadapter/TreeNodeValue;", "node", "Lcom/amazon/treeadapter/TreeNode;", "C", "", "destination", "(Lcom/amazon/treeadapter/TreeNode;Ljava/util/Collection;)Ljava/util/Collection;", "flattenVisibleWithNodes", "Lcom/amazon/treeadapter/util/TreeNodeFlattener$FlattenedNode;", "FlattenedNode", "TreeAdapter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TreeNodeFlattener {
    public static final TreeNodeFlattener INSTANCE = new TreeNodeFlattener();

    /* JADX INFO: compiled from: TreeNodeFlattener.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/treeadapter/util/TreeNodeFlattener$FlattenedNode;", "", "value", "Lcom/amazon/treeadapter/TreeNodeValue;", "node", "Lcom/amazon/treeadapter/TreeNode;", "<init>", "(Lcom/amazon/treeadapter/TreeNodeValue;Lcom/amazon/treeadapter/TreeNode;)V", "getValue", "()Lcom/amazon/treeadapter/TreeNodeValue;", "getNode", "()Lcom/amazon/treeadapter/TreeNode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "TreeAdapter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FlattenedNode {
        private final TreeNode node;
        private final TreeNodeValue value;

        public FlattenedNode(TreeNodeValue value, TreeNode node) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(node, "node");
            this.value = value;
            this.node = node;
        }

        public static /* synthetic */ FlattenedNode copy$default(FlattenedNode flattenedNode, TreeNodeValue treeNodeValue, TreeNode treeNode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNodeValue = flattenedNode.value;
            }
            if ((i2 & 2) != 0) {
                treeNode = flattenedNode.node;
            }
            return flattenedNode.copy(treeNodeValue, treeNode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TreeNodeValue getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TreeNode getNode() {
            return this.node;
        }

        public final FlattenedNode copy(TreeNodeValue value, TreeNode node) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(node, "node");
            return new FlattenedNode(value, node);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlattenedNode)) {
                return false;
            }
            FlattenedNode flattenedNode = (FlattenedNode) other;
            return Intrinsics.areEqual(this.value, flattenedNode.value) && Intrinsics.areEqual(this.node, flattenedNode.node);
        }

        public final TreeNode getNode() {
            return this.node;
        }

        public final TreeNodeValue getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.node.hashCode() + (this.value.hashCode() * 31);
        }

        public String toString() {
            return "FlattenedNode(value=" + this.value + ", node=" + this.node + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private TreeNodeFlattener() {
    }

    private final <C extends Collection<TreeNodeValue>> C flattenVisible(TreeNode treeNode, C c2) {
        TreeNodeValue value;
        if (treeNode.getIsVisible() && (value = treeNode.getValue()) != null) {
            c2.add(value);
        }
        if (treeNode.getIsExpanded()) {
            Iterator<T> it = treeNode.getChildren().iterator();
            while (it.hasNext()) {
                INSTANCE.flattenVisible((TreeNode) it.next(), c2);
            }
        }
        return c2;
    }

    private final <C extends Collection<FlattenedNode>> C flattenVisibleWithNodes(TreeNode treeNode, C c2) {
        TreeNodeValue value;
        if (treeNode.getIsVisible() && (value = treeNode.getValue()) != null) {
            c2.add(new FlattenedNode(value, treeNode));
        }
        if (treeNode.getIsExpanded()) {
            Iterator<T> it = treeNode.getChildren().iterator();
            while (it.hasNext()) {
                INSTANCE.flattenVisibleWithNodes((TreeNode) it.next(), c2);
            }
        }
        return c2;
    }

    public final List<TreeNodeValue> flattenVisible(TreeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return (List) flattenVisible(node, new ArrayList());
    }

    public final List<FlattenedNode> flattenVisibleWithNodes(TreeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return (List) flattenVisibleWithNodes(node, new ArrayList());
    }
}
