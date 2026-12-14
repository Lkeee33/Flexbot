package com.amazon.rabbit.android.presentation.scan.barcode;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.widget.tree.ItemNode;
import com.amazon.rabbit.android.presentation.widget.tree.QRCodeItem;
import com.amazon.rabbit.android.presentation.widget.tree.TreeListAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockersQRCodeListAdapter.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/barcode/LockersQRCodeListAdapter;", "Lcom/amazon/rabbit/android/presentation/widget/tree/TreeListAdapter;", "<init>", "()V", "markQRCodeAsScanned", "", "partNumList", "", "", "isRootNull", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LockersQRCodeListAdapter extends TreeListAdapter {
    public static final int $stable = 8;

    public final boolean isRootNull() {
        return this.mRootNode == null;
    }

    public final void markQRCodeAsScanned(List<Integer> partNumList) {
        Intrinsics.checkNotNullParameter(partNumList, "partNumList");
        for (ItemNode itemNode : this.mRootNode.getChildren()) {
            if (itemNode instanceof QRCodeItem) {
                QRCodeItem qRCodeItem = (QRCodeItem) itemNode;
                if (partNumList.contains(Integer.valueOf(qRCodeItem.getPartNum()))) {
                    qRCodeItem.setScanned(true);
                }
            }
        }
    }
}
