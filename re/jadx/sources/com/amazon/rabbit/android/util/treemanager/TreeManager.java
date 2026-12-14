package com.amazon.rabbit.android.util.treemanager;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.treeadapter.TreeNode;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreeManager.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u001c\u0010\f\u001a\u0004\u0018\u00010\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000eJ\u001a\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0006\u0010\u0011\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/util/treemanager/TreeManager;", "", "<init>", "()V", "root", "Lcom/amazon/treeadapter/TreeNode;", MetricsConfigurationConstants.SIZE_KEY, "", "add", "node", "remove", "removeNode", "getTargetNode", "isTargetNode", "Lkotlin/Function1;", "", "contains", "getSize", "getRootNode", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TreeManager {
    public static final int $stable = 8;
    private TreeNode root = new TreeNode(null, false, false, null, 15, null);
    private int size;

    public final TreeNode add(TreeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        TreeNode treeNode = this.root;
        treeNode.addChild(node);
        this.size++;
        return treeNode;
    }

    public final boolean contains(Function1<? super TreeNode, Boolean> isTargetNode) {
        Intrinsics.checkNotNullParameter(isTargetNode, "isTargetNode");
        return getTargetNode(isTargetNode) != null;
    }

    /* JADX INFO: renamed from: getRootNode, reason: from getter */
    public final TreeNode getRoot() {
        return this.root;
    }

    public final int getSize() {
        return this.size;
    }

    public final TreeNode getTargetNode(Function1<? super TreeNode, Boolean> isTargetNode) {
        Intrinsics.checkNotNullParameter(isTargetNode, "isTargetNode");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(this.root);
        while (!arrayDeque.isEmpty()) {
            TreeNode treeNode = (TreeNode) arrayDeque.poll();
            Intrinsics.checkNotNull(treeNode);
            if (isTargetNode.invoke(treeNode).booleanValue()) {
                return treeNode;
            }
            arrayDeque.addAll(treeNode.getChildren());
        }
        return null;
    }

    public final TreeNode remove(TreeNode removeNode) {
        if (removeNode != null) {
            this.root.removeChild(removeNode);
            this.size--;
        }
        return this.root;
    }
}
