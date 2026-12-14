package com.amazon.rabbit.android.presentation.returntostation.returnitemssummary;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rds.list.item.RDSCustomListItem;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReturnItemsSummaryTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/returntostation/returnitemssummary/NodeRowValue;", "Lcom/amazon/treeadapter/TreeNodeValue;", "<init>", "()V", "createCustomView", "Lcom/amazon/rds/list/item/RDSCustomListItem;", "context", "Landroid/content/Context;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NodeRowValue implements TreeNodeValue {
    public static final int $stable = 0;

    public abstract RDSCustomListItem createCustomView(Context context);
}
