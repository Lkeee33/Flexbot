package com.amazon.rabbit.android.presentation.widget.tree;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.rabbit.android.data.ptrs.model.TRandItems;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.data.tree.PackageTreeFactory;
import com.amazon.rabbit.android.lasthundredyards.models.legacy.StopDetailType;
import com.amazon.rabbit.android.presentation.stopdetail.StopDetailUtils;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes27.dex */
public class TreeListUtils {
    @Inject
    public TreeListUtils() {
    }

    public boolean createNonscannablePackageTree(@NonNull Context context, @NonNull TreeListAdapter treeListAdapter, @NonNull StopDetailType stopDetailType, @NonNull Substop substop, @NonNull List<TRandItems> list, @Nullable String str) {
        if (list.isEmpty()) {
            return false;
        }
        for (TRandItems tRandItems : list) {
            if (tRandItems.getTrType() != null && tRandItems.getTrType().isPlaceHolder()) {
                return false;
            }
        }
        ItemNode itemNodeCreateRootNode = ItemNode.createRootNode();
        PackageTreeFactory.addItemsToTree(context, list, itemNodeCreateRootNode);
        treeListAdapter.setData(itemNodeCreateRootNode);
        return true;
    }

    public boolean createScannablePackageTreeWithLimit(@NonNull Context context, @NonNull TreeListAdapter treeListAdapter, @NonNull StopDetailType stopDetailType, @NonNull Substop substop, @NonNull List<TransportRequest> list, int i2, @Nullable String str) {
        if (list.isEmpty()) {
            return false;
        }
        for (TransportRequest transportRequest : list) {
            if (transportRequest.getTrType() != null && transportRequest.getTrType().isPlaceHolder()) {
                return false;
            }
        }
        ItemNode itemNodeCreateRootNode = ItemNode.createRootNode();
        PackageTreeFactory.addPackagesToTreeWithLimit(context, StopDetailUtils.filterTrsByStopDetailType(list, substop, stopDetailType), i2, str, itemNodeCreateRootNode);
        treeListAdapter.setData(itemNodeCreateRootNode);
        return true;
    }
}
