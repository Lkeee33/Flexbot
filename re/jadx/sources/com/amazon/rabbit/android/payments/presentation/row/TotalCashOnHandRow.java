package com.amazon.rabbit.android.payments.presentation.row;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.payments.sdk.R;
import com.amazon.rabbit.payments.common.currency.RabbitCurrencyFormat;

/* JADX INFO: loaded from: classes9.dex */
public class TotalCashOnHandRow implements PaymentRow {
    private final Money mMoney;

    public static class ViewHolder {
        TextView mAmountText;
        public final View view;

        public ViewHolder(View view) {
            this.view = view;
            this.mAmountText = (TextView) view.findViewById(R.id.itinerary_cod_total_amount);
        }
    }

    public TotalCashOnHandRow(Money money) {
        this.mMoney = money;
    }

    private void bindData(ViewHolder viewHolder) {
        viewHolder.mAmountText.setText(new RabbitCurrencyFormat().format(this.mMoney));
    }

    @Override // com.amazon.rabbit.android.payments.presentation.row.PaymentRow
    public View getView(LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder = view == null ? new ViewHolder(layoutInflater.inflate(R.layout.row_itinerary_total_cash, viewGroup, false)) : new ViewHolder(view);
        bindData(viewHolder);
        return viewHolder.view;
    }

    @Override // com.amazon.rabbit.android.payments.presentation.row.PaymentRow
    public int getViewType() {
        return PaymentRowType.TOTAL_CASH_ON_HAND.ordinal();
    }
}
