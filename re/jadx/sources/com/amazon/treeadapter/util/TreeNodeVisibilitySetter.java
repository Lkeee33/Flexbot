package com.amazon.treeadapter.util;

import com.amazon.treeadapter.TreeNode;
import com.amazon.treeadapter.TreeNodeValue;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreeNodeVisibilitySetter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000bJ*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/treeadapter/util/TreeNodeVisibilitySetter;", "", "<init>", "()V", "setVisibility", "", "node", "Lcom/amazon/treeadapter/TreeNode;", "isVisible", "", "valueClass", "Ljava/lang/Class;", "Lcom/amazon/treeadapter/TreeNodeValue;", "matcher", "Lkotlin/Function1;", "TreeAdapter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TreeNodeVisibilitySetter {
    public static final TreeNodeVisibilitySetter INSTANCE = new TreeNodeVisibilitySetter();

    private TreeNodeVisibilitySetter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setVisibility$lambda$0(Class cls, TreeNode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TreeNodeValue value = it.getValue();
        return Intrinsics.areEqual(value != null ? value.getClass() : null, cls);
    }

    public final void setVisibility(TreeNode node, boolean isVisible, Class<? extends TreeNodeValue> valueClass) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(valueClass, "valueClass");
        setVisibility(node, isVisible, new TreeNodeVisibilitySetter$$ExternalSyntheticLambda0(valueClass, 0));
    }

    public final void setVisibility(TreeNode node, boolean isVisible, Function1<? super TreeNode, Boolean> matcher) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        if (matcher.invoke(node).booleanValue()) {
            node.setVisible(isVisible);
        }
        Iterator<T> it = node.getChildren().iterator();
        while (it.hasNext()) {
            INSTANCE.setVisibility((TreeNode) it.next(), isVisible, matcher);
        }
    }
}
