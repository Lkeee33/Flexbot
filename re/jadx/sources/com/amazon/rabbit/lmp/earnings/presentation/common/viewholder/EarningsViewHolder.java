package com.amazon.rabbit.lmp.earnings.presentation.common.viewholder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.viewholder.EarningsViewHolderData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EarningsViewHolder.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b \u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/viewholder/EarningsViewHolder;", "DataModel", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsViewHolderData;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "bind", "", "data", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsViewHolderData;)V", "onBind", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EarningsViewHolder<DataModel extends EarningsViewHolderData> extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarningsViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract void bind(DataModel data);

    public final void onBind(EarningsViewHolderData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        bind(data);
    }
}
