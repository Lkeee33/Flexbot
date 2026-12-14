package com.amazon.rabbit.android.presentation.itinerary.row;

import android.content.Context;
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes9.dex */
public class ItinerarySearchScannableIdRow extends ItinerarySearchBaseRow {
    public ItinerarySearchScannableIdRow(Context context, String str, String str2, int i2) {
        super(context, str, str2, i2);
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItinerarySearchBaseRow
    public ItinerarySearchBaseRow.DisplayType getDisplayType() {
        return ItinerarySearchBaseRow.DisplayType.SHOW_ALL;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItinerarySearchBaseRow
    public int getIconResourceId() {
        return R.drawable.rds_box;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItinerarySearchBaseRow
    public int getTitleResourceId() {
        return R.string.itinerary_search_match_scannable_id_title;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItinerarySearchBaseRow, com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public int getViewType() {
        return ItineraryRowType.SCANNABLE_ID_SEARCH_MATCH.ordinal();
    }
}
