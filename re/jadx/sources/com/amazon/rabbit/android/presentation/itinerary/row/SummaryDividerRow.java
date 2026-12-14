package com.amazon.rabbit.android.presentation.itinerary.row;

import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rabbit.android.presentation.itinerary.summary.RowType;

/* JADX INFO: loaded from: classes9.dex */
public class SummaryDividerRow extends AbstractSummaryRow {
    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public void bindData(AbstractSummaryRow.ViewHolder viewHolder) {
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public int getLayoutId() {
        return R.layout.row_itinerary_summary_divider;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow, com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public int getViewType() {
        return RowType.DIVIDER.ordinal();
    }
}
