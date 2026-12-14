package com.amazon.rabbit.android.presentation.widget.tree;

import kotlin.Metadata;

/* JADX INFO: compiled from: ItemNodeVisitor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNodeVisitor;", "", "visit", "", "packageItem", "Lcom/amazon/rabbit/android/presentation/widget/tree/PackageItem;", "trGroupItem", "Lcom/amazon/rabbit/android/presentation/widget/tree/TRGroupItem;", "containerItem", "Lcom/amazon/rabbit/android/presentation/widget/tree/ContainerItem;", "scanItem", "Lcom/amazon/rabbit/android/presentation/widget/tree/ScanItem;", "itemNode", "Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNode;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ItemNodeVisitor {
    void visit(ContainerItem containerItem);

    void visit(ItemNode itemNode);

    void visit(PackageItem packageItem);

    void visit(ScanItem scanItem);

    void visit(TRGroupItem trGroupItem);
}
