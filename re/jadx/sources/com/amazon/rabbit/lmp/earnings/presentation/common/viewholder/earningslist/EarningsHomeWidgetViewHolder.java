package com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.earningslist;

import android.view.View;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.viewholder.EarningsHomeWidgetViewHolderData;
import com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.EarningsViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EarningsListViewHolder.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/viewholder/earningslist/EarningsHomeWidgetViewHolder;", "DataModel", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsHomeWidgetViewHolderData;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/viewholder/EarningsViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EarningsHomeWidgetViewHolder<DataModel extends EarningsHomeWidgetViewHolderData> extends EarningsViewHolder<DataModel> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarningsHomeWidgetViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
