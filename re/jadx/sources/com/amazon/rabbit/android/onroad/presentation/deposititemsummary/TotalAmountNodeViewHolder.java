package com.amazon.rabbit.android.onroad.presentation.deposititemsummary;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.rabbit.android.shared.data.currency.RabbitCurrencyFormat;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositItemSummaryTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/TotalAmountNodeViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/TotalAmountRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "resources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "currencyFormat", "Lcom/amazon/rabbit/android/shared/data/currency/RabbitCurrencyFormat;", "totalAmountTextView", "Landroid/widget/TextView;", "doRender", "", "value", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class TotalAmountNodeViewHolder extends RenderingViewHolder<TotalAmountRow> {
    private final RabbitCurrencyFormat currencyFormat;
    private final Resources resources;
    private final TextView totalAmountTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TotalAmountNodeViewHolder(View view) {
        super(TotalAmountRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.resources = view.getResources();
        this.currencyFormat = new RabbitCurrencyFormat();
        View viewFindViewById = view.findViewById(R.id.deposit_item_total_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.totalAmountTextView = (TextView) viewFindViewById;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(TotalAmountRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.totalAmountTextView.setText(this.resources.getString(R.string.deposit_item_total_amount, this.currencyFormat.format(value.getAmount())));
    }
}
