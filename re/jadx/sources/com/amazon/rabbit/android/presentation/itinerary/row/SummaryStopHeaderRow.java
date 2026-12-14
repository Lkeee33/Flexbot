package com.amazon.rabbit.android.presentation.itinerary.row;

import android.content.res.Resources;
import android.view.View;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rabbit.android.presentation.itinerary.summary.RowType;
import com.amazon.rabbit.android.presentation.view.StopSummaryChart;
import com.amazon.rabbit.android.presentation.view.StopSummaryChartData;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class SummaryStopHeaderRow extends AbstractSummaryRow {
    private final List<StopSummaryChartData> mChartDataList;
    private final int mGroupStopCount;
    private final String mHeaderText;

    public static class ViewHolder extends AbstractSummaryRow.ViewHolder {
        MeridianText groupStops;
        MeridianText headerText;
        private Resources mResources;
        StopSummaryChart stopSummaryChart;

        public ViewHolder(View view) {
            super(view);
            this.mResources = view.getResources();
            this.headerText = (MeridianText) view.findViewById(R.id.itinerary_stop_summary_header_text);
            this.stopSummaryChart = (StopSummaryChart) view.findViewById(R.id.itinerary_stop_summary_header_chart);
            this.groupStops = (MeridianText) view.findViewById(R.id.group_stops_count);
        }
    }

    public SummaryStopHeaderRow(String str, int i2, List<StopSummaryChartData> list) {
        this.mHeaderText = str;
        this.mGroupStopCount = i2;
        this.mChartDataList = list;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public void bindData(AbstractSummaryRow.ViewHolder viewHolder) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.headerText.setText(this.mHeaderText);
        List<StopSummaryChartData> list = this.mChartDataList;
        if (list == null || list.isEmpty()) {
            viewHolder2.stopSummaryChart.setVisibility(8);
        } else {
            viewHolder2.stopSummaryChart.setVisibility(0);
            viewHolder2.stopSummaryChart.setData(this.mChartDataList);
        }
        if (this.mGroupStopCount <= 0) {
            viewHolder2.groupStops.setVisibility(8);
            return;
        }
        int i2 = R.plurals.itinerary_summary_multi_location_stops_count;
        Resources resources = viewHolder2.mResources;
        int i3 = this.mGroupStopCount;
        viewHolder2.groupStops.setText(resources.getQuantityString(i2, i3, Integer.valueOf(i3)));
        viewHolder2.groupStops.setVisibility(0);
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public AbstractSummaryRow.ViewHolder createViewHolder(View view) {
        return new ViewHolder(view);
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public int getLayoutId() {
        return R.layout.row_itinerary_stop_summary_header;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow, com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public int getViewType() {
        return RowType.STOP_HEADER.ordinal();
    }
}
