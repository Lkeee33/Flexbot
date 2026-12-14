package com.amazon.rabbit.android.onroad.core.presentation.renderablelistrendering;

import android.view.ViewGroup;
import com.amazon.treeadapter.RenderingViewHolder;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewHolderProvider.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/presentation/renderablelistrendering/ViewHolderProvider;", "", "getViewHolderFromViewType", "Lcom/amazon/treeadapter/RenderingViewHolder;", "viewType", "", "parentView", "Landroid/view/ViewGroup;", "getViewHolderFromTreeNodeValue", "value", "Lcom/amazon/treeadapter/TreeNodeValue;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ViewHolderProvider {
    RenderingViewHolder<?> getViewHolderFromTreeNodeValue(TreeNodeValue value, ViewGroup parentView);

    RenderingViewHolder<?> getViewHolderFromViewType(int viewType, ViewGroup parentView);
}
