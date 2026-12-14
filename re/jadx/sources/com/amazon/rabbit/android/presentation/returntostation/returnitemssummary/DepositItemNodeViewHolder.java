package com.amazon.rabbit.android.presentation.returntostation.returnitemssummary;

import android.view.View;
import android.widget.TextView;
import com.amazon.rabbit.R;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnItemsSummaryTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes9.dex */
@Deprecated
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/returntostation/returnitemssummary/DepositItemNodeViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/presentation/returntostation/returnitemssummary/DepositItemRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "nameTextView", "Landroid/widget/TextView;", "countTextView", "doRender", "", "value", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class DepositItemNodeViewHolder extends RenderingViewHolder<DepositItemRow> {
    private final TextView countTextView;
    private final TextView nameTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepositItemNodeViewHolder(View view) {
        super(DepositItemRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.deposit_item_row_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.nameTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.deposit_item_row_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.countTextView = (TextView) viewFindViewById2;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(DepositItemRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.nameTextView.setText(value.getName());
        this.countTextView.setText(String.valueOf(value.getCount()));
    }
}
