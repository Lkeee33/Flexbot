package com.amazon.rabbit.android.presentation.itinerary.row;

import android.view.View;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rabbit.android.presentation.itinerary.summary.RowType;

/* JADX INFO: loaded from: classes9.dex */
public class SummaryHeaderRow extends AbstractSummaryRow {
    private final String mHeaderText;

    public static class ViewHolder extends AbstractSummaryRow.ViewHolder {
        MeridianText headerText;

        public ViewHolder(View view) {
            super(view);
            this.headerText = (MeridianText) view.findViewById(R.id.itinerary_summary_header_text);
        }
    }

    public SummaryHeaderRow(String str) {
        this.mHeaderText = str;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public void bindData(AbstractSummaryRow.ViewHolder viewHolder) {
        ((ViewHolder) viewHolder).headerText.setText(this.mHeaderText);
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public AbstractSummaryRow.ViewHolder createViewHolder(View view) {
        return new ViewHolder(view);
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public int getLayoutId() {
        return R.layout.row_itinerary_summary_header;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow, com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public int getViewType() {
        return RowType.HEADER.ordinal();
    }
}
