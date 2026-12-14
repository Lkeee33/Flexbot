package com.amazon.rabbit.android.presentation.itinerary.row;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes9.dex */
public interface ItineraryRow {

    public static class ContinueRow implements ItineraryRow {
        @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
        public View getView(LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
            return view == null ? layoutInflater.inflate(R.layout.row_itinerary_continue, viewGroup, false) : view;
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
        public int getViewType() {
            return ItineraryRowType.CONTINUE.ordinal();
        }
    }

    public static class SearchBoxRow implements ItineraryRow {

        @Nullable
        private final View headerCardView;

        public SearchBoxRow() {
            this(null);
        }

        public SearchBoxRow(@Nullable View view) {
            this.headerCardView = view;
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
        public View getView(LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
            if (this.headerCardView == null) {
                return layoutInflater.inflate(R.layout.row_itinerary_search_box, viewGroup, false);
            }
            View viewInflate = layoutInflater.inflate(R.layout.row_itinerary_search_box, viewGroup, false);
            LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            linearLayout.addView(viewInflate);
            ViewGroup viewGroup2 = this.headerCardView.getParent() instanceof ViewGroup ? (ViewGroup) this.headerCardView.getParent() : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.headerCardView);
            }
            linearLayout.addView(this.headerCardView);
            return linearLayout;
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
        public int getViewType() {
            return ItineraryRowType.SEARCH_BOX_PADDING.ordinal();
        }
    }

    public static class SearchDividerRow implements ItineraryRow {
        @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
        public View getView(LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
            return view == null ? layoutInflater.inflate(R.layout.row_itinerary_search_divider, viewGroup, false) : view;
        }

        @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
        public int getViewType() {
            return ItineraryRowType.SEARCH_DIVIDER.ordinal();
        }
    }

    View getView(LayoutInflater layoutInflater, View view, ViewGroup viewGroup);

    int getViewType();
}
