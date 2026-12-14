package com.amazon.rabbit.android.presentation.itinerary.row;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rabbit.android.presentation.itinerary.summary.RowType;
import com.amazon.rabbit.android.presentation.view.StopSummaryChartData;
import com.amazon.rabbit.android.presentation.view.SummaryDetailRowIcon;

/* JADX INFO: loaded from: classes9.dex */
public class SummaryRow extends SummaryDetailRow {
    private final Integer iconResId;
    private final StopSummaryChartData mColorData;
    private final boolean mHasDetail;

    public static class ViewHolder extends SummaryDetailRow.ViewHolder {
        View detailIcon;
        SummaryDetailRowIcon summaryDetailRowIcon;
        ImageView summaryRowIcon;

        public ViewHolder(View view) {
            super(view);
            this.detailIcon = view.findViewById(R.id.detail_icon);
            this.summaryDetailRowIcon = (SummaryDetailRowIcon) view.findViewById(R.id.summary_detail_row_icon);
            this.summaryRowIcon = (ImageView) view.findViewById(R.id.summary_row_icon);
        }
    }

    public SummaryRow(@NonNull String str, String str2, boolean z2, StopSummaryChartData stopSummaryChartData, Integer num) {
        super(str, str2);
        this.mHasDetail = z2;
        this.mColorData = stopSummaryChartData;
        this.iconResId = num;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.SummaryDetailRow, com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public void bindData(AbstractSummaryRow.ViewHolder viewHolder) {
        super.bindData(viewHolder);
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        Integer num = this.iconResId;
        if (num != null) {
            viewHolder2.summaryRowIcon.setImageResource(num.intValue());
            viewHolder2.summaryRowIcon.setVisibility(0);
        } else {
            viewHolder2.summaryRowIcon.setVisibility(4);
        }
        if (this.mHasDetail) {
            viewHolder2.detailIcon.setVisibility(0);
        } else {
            viewHolder2.detailIcon.setVisibility(4);
        }
        if (this.mColorData == null) {
            viewHolder2.summaryDetailRowIcon.setVisibility(8);
        } else {
            viewHolder2.summaryDetailRowIcon.setVisibility(0);
            viewHolder2.summaryDetailRowIcon.setData(this.mColorData);
        }
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.SummaryDetailRow, com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public AbstractSummaryRow.ViewHolder createViewHolder(View view) {
        return new ViewHolder(view);
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.SummaryDetailRow, com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public int getLayoutId() {
        return R.layout.row_itinerary_summary;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.SummaryDetailRow, com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow, com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public int getViewType() {
        return RowType.SUMMARY_ROW.ordinal();
    }
}
