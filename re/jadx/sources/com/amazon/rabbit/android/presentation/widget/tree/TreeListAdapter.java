package com.amazon.rabbit.android.presentation.widget.tree;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.business.visitors.GetVisibleNodesPreOrder;
import com.amazon.rabbit.android.business.visitors.SetItemStateForViewTypes;
import com.amazon.rabbit.android.business.visitors.SetVisibilityOfDescendants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes27.dex */
public class TreeListAdapter extends RecyclerView.Adapter<BindableViewHolder> {
    private OnAdapterItemClickListener mOnItemClickListener;
    private OnAdapterItemLongClickListener mOnItemLongClickListener;
    private RecyclerView mRecyclerView;
    protected ItemNode mRootNode;
    private StickyHeaderScrollListener mStickyHeaderScrollListener;
    protected List<ItemNode> mVisibleNodes = new ArrayList();
    private Set<ItemNode.ViewType> mHiddenViewTypes = new HashSet();

    public interface OnAdapterItemClickListener {
        void onAdapterItemClick(ItemNode itemNode);
    }

    public interface OnAdapterItemLongClickListener {
        boolean onAdapterItemLongClick(ItemNode itemNode);
    }

    public class StickyAdapterDataObserver extends RecyclerView.AdapterDataObserver {
        private StickyAdapterDataObserver() {
        }

        public /* synthetic */ StickyAdapterDataObserver(TreeListAdapter treeListAdapter, int i2) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            if (TreeListAdapter.this.mStickyHeaderScrollListener != null) {
                TreeListAdapter.this.mStickyHeaderScrollListener.updateOrClearHeader(true);
            }
        }
    }

    public interface StickyHeader {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreateViewHolder$0(BindableViewHolder bindableViewHolder, View view) {
        int adapterPosition = bindableViewHolder.getAdapterPosition();
        if (adapterPosition == -1) {
            return false;
        }
        OnAdapterItemLongClickListener onAdapterItemLongClickListener = this.mOnItemLongClickListener;
        return onAdapterItemLongClickListener != null ? onAdapterItemLongClickListener.onAdapterItemLongClick(this.mVisibleNodes.get(adapterPosition)) : onItemLongClicked(this.mVisibleNodes.get(adapterPosition));
    }

    public void enableStickyHeaders(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
        StickyHeaderScrollListener stickyHeaderScrollListener = new StickyHeaderScrollListener(this);
        this.mStickyHeaderScrollListener = stickyHeaderScrollListener;
        if (!stickyHeaderScrollListener.isAttachedToRecyclerView()) {
            this.mStickyHeaderScrollListener.attachToRecyclerView(recyclerView);
        }
        registerAdapterDataObserver(new StickyAdapterDataObserver(this, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mVisibleNodes.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i2) {
        return this.mVisibleNodes.get(i2).getItemId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        return this.mVisibleNodes.get(i2).getViewType().ordinal();
    }

    public int getPreviousHeaderIndex(@IntRange(from = 0) int i2) {
        if (i2 >= this.mVisibleNodes.size()) {
            return -1;
        }
        while (i2 >= 0) {
            if (this.mVisibleNodes.get(i2) instanceof StickyHeader) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public ViewGroup getStickySectionHeadersHolder() {
        return (ViewGroup) ((Activity) this.mRecyclerView.getContext()).findViewById(R.id.sticky_header_container);
    }

    public Set<ItemNode> getVisibleItemsWithViewTypeAndItemState(ItemNode.ViewType viewType, ItemNode.ItemState itemState) {
        HashSet hashSet = new HashSet();
        for (ItemNode itemNode : this.mVisibleNodes) {
            if (viewType == itemNode.viewType && itemState == itemNode.itemState) {
                hashSet.add(itemNode);
            }
        }
        return hashSet;
    }

    public boolean isViewTypeVisible(ItemNode.ViewType viewType) {
        return !this.mHiddenViewTypes.contains(viewType);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        StickyHeaderScrollListener stickyHeaderScrollListener = this.mStickyHeaderScrollListener;
        if (stickyHeaderScrollListener != null) {
            stickyHeaderScrollListener.attachToRecyclerView(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BindableViewHolder bindableViewHolder, int i2) {
        bindableViewHolder.bind(this.mVisibleNodes.get(i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BindableViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        final BindableViewHolder viewHolderForViewType = ItemViewHolderFactory.getViewHolderForViewType(viewGroup, ItemNode.ViewType.values()[i2]);
        viewHolderForViewType.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.presentation.widget.tree.TreeListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int adapterPosition = viewHolderForViewType.getAdapterPosition();
                if (adapterPosition != -1) {
                    if (TreeListAdapter.this.mOnItemClickListener != null) {
                        TreeListAdapter.this.mOnItemClickListener.onAdapterItemClick(TreeListAdapter.this.mVisibleNodes.get(adapterPosition));
                    } else {
                        TreeListAdapter treeListAdapter = TreeListAdapter.this;
                        treeListAdapter.onItemClicked(treeListAdapter.mVisibleNodes.get(adapterPosition));
                    }
                }
            }
        });
        viewHolderForViewType.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.amazon.rabbit.android.presentation.widget.tree.TreeListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f$0.lambda$onCreateViewHolder$0(viewHolderForViewType, view);
            }
        });
        return viewHolderForViewType;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        StickyHeaderScrollListener stickyHeaderScrollListener = this.mStickyHeaderScrollListener;
        if (stickyHeaderScrollListener != null) {
            stickyHeaderScrollListener.detachFromRecyclerView(this.mRecyclerView);
            this.mStickyHeaderScrollListener = null;
        }
        super.onDetachedFromRecyclerView(recyclerView);
    }

    public void onItemClicked(ItemNode itemNode) {
    }

    public boolean onItemLongClicked(ItemNode itemNode) {
        return false;
    }

    public void refreshViews() {
        List<ItemNode> listCollect = GetVisibleNodesPreOrder.collect(this.mRootNode);
        ArrayList arrayList = new ArrayList();
        ListIterator<ItemNode> listIterator = listCollect.listIterator();
        while (listIterator.hasNext()) {
            ItemNode next = listIterator.next();
            if (!this.mHiddenViewTypes.contains(next.getViewType())) {
                arrayList.add(next);
            }
        }
        this.mVisibleNodes = arrayList;
        notifyDataSetChanged();
    }

    public void setChildrenVisibility(ItemNode itemNode, boolean z2) {
        SetVisibilityOfDescendants.perform(itemNode, z2, false);
    }

    public void setData(@NonNull ItemNode itemNode) {
        if (itemNode == null) {
            throw new NullPointerException("rootNode is marked non-null but is null");
        }
        this.mRootNode = itemNode;
    }

    public void setImmediateChildrenVisibility(ItemNode itemNode, boolean z2) {
        SetVisibilityOfDescendants.perform(itemNode, z2, true);
    }

    public void setItemStateForViewType(ItemNode.ViewType viewType, ItemNode.ItemState itemState) {
        SetItemStateForViewTypes.perform(this.mRootNode, Collections.singleton(viewType), itemState);
    }

    public void setOnItemClickListener(OnAdapterItemClickListener onAdapterItemClickListener) {
        this.mOnItemClickListener = onAdapterItemClickListener;
    }

    public void setOnItemLongClickListener(OnAdapterItemLongClickListener onAdapterItemLongClickListener) {
        this.mOnItemLongClickListener = onAdapterItemLongClickListener;
    }

    public void setViewTypeVisibility(ItemNode.ViewType viewType, boolean z2) {
        if (z2) {
            this.mHiddenViewTypes.remove(viewType);
        } else {
            this.mHiddenViewTypes.add(viewType);
        }
    }

    public void toggleItemState(@NonNull ItemNode itemNode) {
        if (itemNode == null) {
            throw new NullPointerException("itemNode is marked non-null but is null");
        }
        itemNode.setItemState(itemNode.getItemState().next());
    }

    public void updateChildViews(ItemNode itemNode) {
        throw new UnsupportedOperationException();
    }
}
