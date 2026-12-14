package com.amazon.treeadapter;

import android.view.ViewGroup;
import kotlin.Metadata;

/* JADX INFO: compiled from: TreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/treeadapter/TreeAdapterDelegate;", "", "getViewType", "", "value", "Lcom/amazon/treeadapter/TreeNodeValue;", "createViewHolder", "Lcom/amazon/treeadapter/RenderingViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "TreeAdapter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TreeAdapterDelegate {
    RenderingViewHolder<?> createViewHolder(ViewGroup parent, int viewType);

    int getViewType(TreeNodeValue value);
}
