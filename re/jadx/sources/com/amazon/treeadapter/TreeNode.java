package com.amazon.treeadapter;

import a.J$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreeNode.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0000J\u0014\u0010\u001d\u001a\u00020\u001b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u001eJ\u001f\u0010\u001d\u001a\u00020\u001b2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u001f\"\u00020\u0000¢\u0006\u0002\u0010 J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u0000J\u000e\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0000J\u000e\u0010$\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"J\u0014\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010'\u001a\u00020\"H\u0096\u0080\u0004J\n\u0010(\u001a\u00020)H\u0096\u0080\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000f\"\u0004\b\u0012\u0010\u0011R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/amazon/treeadapter/TreeNode;", "", "value", "Lcom/amazon/treeadapter/TreeNodeValue;", "isVisible", "", "isExpanded", "children", "", "<init>", "(Lcom/amazon/treeadapter/TreeNodeValue;ZZLjava/util/List;)V", "getValue", "()Lcom/amazon/treeadapter/TreeNodeValue;", "setValue", "(Lcom/amazon/treeadapter/TreeNodeValue;)V", "()Z", "setVisible", "(Z)V", "setExpanded", "parent", "getParent", "()Lcom/amazon/treeadapter/TreeNode;", "getChildren", "()Ljava/util/List;", "mutableChildren", "", "addChild", "", "child", "addChildren", "", "", "([Lcom/amazon/treeadapter/TreeNode;)V", "index", "", "removeChild", "removeChildAt", "equals", "other", "hashCode", "toString", "", "TreeAdapter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TreeNode {
    private boolean isExpanded;
    private boolean isVisible;
    private final List<TreeNode> mutableChildren;
    private TreeNode parent;
    private TreeNodeValue value;

    public TreeNode() {
        this(null, false, false, null, 15, null);
    }

    public TreeNode(TreeNodeValue treeNodeValue, boolean z2, boolean z3, List<TreeNode> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        this.value = treeNodeValue;
        this.isVisible = z2;
        this.isExpanded = z3;
        this.mutableChildren = new ArrayList();
        addChildren(children);
    }

    public /* synthetic */ TreeNode(TreeNodeValue treeNodeValue, boolean z2, boolean z3, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : treeNodeValue, (i2 & 2) != 0 ? true : z2, (i2 & 4) != 0 ? true : z3, (i2 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    public final void addChild(int index, TreeNode child) {
        Intrinsics.checkNotNullParameter(child, "child");
        child.parent = this;
        this.mutableChildren.add(index, child);
    }

    public final void addChild(TreeNode child) {
        Intrinsics.checkNotNullParameter(child, "child");
        child.parent = this;
        this.mutableChildren.add(child);
    }

    public final void addChildren(Iterable<TreeNode> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        Iterator<TreeNode> it = children.iterator();
        while (it.hasNext()) {
            addChild(it.next());
        }
    }

    public final void addChildren(TreeNode... children) {
        Intrinsics.checkNotNullParameter(children, "children");
        addChildren(ArraysKt___ArraysKt.asIterable(children));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(TreeNode.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.treeadapter.TreeNode");
        TreeNode treeNode = (TreeNode) other;
        return Intrinsics.areEqual(this.value, treeNode.value) && this.isVisible == treeNode.isVisible && Intrinsics.areEqual(this.mutableChildren, treeNode.mutableChildren);
    }

    public final List<TreeNode> getChildren() {
        return this.mutableChildren;
    }

    public final TreeNode getParent() {
        return this.parent;
    }

    public final TreeNodeValue getValue() {
        return this.value;
    }

    public int hashCode() {
        TreeNodeValue treeNodeValue = this.value;
        return this.mutableChildren.hashCode() + J$$ExternalSyntheticOutline0.m((treeNodeValue != null ? treeNodeValue.hashCode() : 0) * 31, 31, this.isVisible);
    }

    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    /* JADX INFO: renamed from: isVisible, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    public final void removeChild(TreeNode child) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.mutableChildren.remove(child);
        child.parent = null;
    }

    public final void removeChildAt(int index) {
        this.mutableChildren.remove(index).parent = null;
    }

    public final void setExpanded(boolean z2) {
        this.isExpanded = z2;
    }

    public final void setValue(TreeNodeValue treeNodeValue) {
        this.value = treeNodeValue;
    }

    public final void setVisible(boolean z2) {
        this.isVisible = z2;
    }

    public String toString() {
        TreeNodeValue treeNodeValue = this.value;
        boolean z2 = this.isVisible;
        int size = getChildren().size();
        StringBuilder sb = new StringBuilder("TreeNode(value=");
        sb.append(treeNodeValue);
        sb.append(", isVisible=");
        sb.append(z2);
        sb.append(", childCount=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, size, sb);
    }
}
