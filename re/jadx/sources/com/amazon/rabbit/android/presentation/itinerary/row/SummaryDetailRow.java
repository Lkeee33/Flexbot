package com.amazon.rabbit.android.presentation.itinerary.row;

import android.view.View;
import androidx.annotation.NonNull;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rabbit.android.presentation.itinerary.summary.RowType;

/* JADX INFO: loaded from: classes9.dex */
public class SummaryDetailRow extends AbstractSummaryRow {
    private final String mCount;
    private final String mTitle;

    public static class ViewHolder extends AbstractSummaryRow.ViewHolder {
        MeridianText entryCount;
        MeridianText entryName;

        public ViewHolder(View view) {
            super(view);
            this.entryName = (MeridianText) view.findViewById(R.id.entry_text);
            this.entryCount = (MeridianText) view.findViewById(R.id.entry_number);
        }
    }

    public SummaryDetailRow(@NonNull String str, String str2) {
        this.mTitle = str;
        this.mCount = str2;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public void bindData(AbstractSummaryRow.ViewHolder viewHolder) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.entryName.setText(this.mTitle);
        viewHolder2.entryCount.setText(this.mCount);
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public AbstractSummaryRow.ViewHolder createViewHolder(View view) {
        return new ViewHolder(view);
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public int getLayoutId() {
        return R.layout.row_itinerary_summary_detail;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow, com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public int getViewType() {
        return RowType.DETAIL_ROW.ordinal();
    }
}
