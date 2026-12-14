package com.amazon.treeadapter;

import androidx.recyclerview.widget.DiffUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreeAdapter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/treeadapter/TreeNodeValueDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "oldValues", "", "Lcom/amazon/treeadapter/TreeNodeValue;", "newValues", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getOldListSize", "", "getNewListSize", "areItemsTheSame", "", "oldPosition", "newPosition", "areContentsTheSame", "TreeAdapter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class TreeNodeValueDiffCallback extends DiffUtil.Callback {
    private final List<TreeNodeValue> newValues;
    private final List<TreeNodeValue> oldValues;

    /* JADX WARN: Multi-variable type inference failed */
    public TreeNodeValueDiffCallback(List<? extends TreeNodeValue> oldValues, List<? extends TreeNodeValue> newValues) {
        Intrinsics.checkNotNullParameter(oldValues, "oldValues");
        Intrinsics.checkNotNullParameter(newValues, "newValues");
        this.oldValues = oldValues;
        this.newValues = newValues;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int oldPosition, int newPosition) {
        return Intrinsics.areEqual(this.oldValues.get(oldPosition), this.newValues.get(newPosition));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int oldPosition, int newPosition) {
        return this.oldValues.get(oldPosition).isSameItemAs(this.newValues.get(newPosition));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.newValues.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.oldValues.size();
    }
}
