package com.amazon.rabbit.android.onroad.presentation.deposititemsummary;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.rabbit.android.shared.data.currency.RabbitCurrencyFormat;
import com.amazon.treeadapter.RenderingViewHolder;
import java.math.BigDecimal;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositItemSummaryTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0014R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/DepositItemNodeViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/DepositItemRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "resources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "currencyFormat", "Lcom/amazon/rabbit/android/shared/data/currency/RabbitCurrencyFormat;", "nameTextView", "Landroid/widget/TextView;", "countTextView", "amountBreakDownTextView", "amountTextView", "doRender", "", "value", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class DepositItemNodeViewHolder extends RenderingViewHolder<DepositItemRow> {
    private final TextView amountBreakDownTextView;
    private final TextView amountTextView;
    private final TextView countTextView;
    private final RabbitCurrencyFormat currencyFormat;
    private final TextView nameTextView;
    private final Resources resources;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepositItemNodeViewHolder(View view) {
        super(DepositItemRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.resources = view.getResources();
        this.currencyFormat = new RabbitCurrencyFormat();
        View viewFindViewById = view.findViewById(R.id.deposit_item_row_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.nameTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.deposit_item_row_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.countTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.deposit_item_row_amountbreakdown);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.amountBreakDownTextView = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.deposit_item_row_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.amountTextView = (TextView) viewFindViewById4;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(DepositItemRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.nameTextView.setText(value.getName());
        this.countTextView.setText(String.valueOf(value.getCount()));
        this.amountBreakDownTextView.setText(this.resources.getString(R.string.deposit_item_amount_breakdown, this.currencyFormat.format(value.getPrice()), String.valueOf(value.getCount())));
        this.amountTextView.setText(this.currencyFormat.format(new Money(value.getPrice().amount.multiply(new BigDecimal(value.getCount())), value.getPrice().currency)));
    }
}
