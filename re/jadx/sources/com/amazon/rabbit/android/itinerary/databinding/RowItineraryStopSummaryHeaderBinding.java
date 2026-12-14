package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rabbit.android.presentation.view.StopSummaryChart;

/* JADX INFO: loaded from: classes6.dex */
public final class RowItineraryStopSummaryHeaderBinding implements ViewBinding {

    @NonNull
    public final MeridianText groupStopsCount;

    @NonNull
    public final StopSummaryChart itineraryStopSummaryHeaderChart;

    @NonNull
    public final MeridianText itineraryStopSummaryHeaderText;

    @NonNull
    private final LinearLayout rootView;

    private RowItineraryStopSummaryHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull StopSummaryChart stopSummaryChart, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.groupStopsCount = meridianText;
        this.itineraryStopSummaryHeaderChart = stopSummaryChart;
        this.itineraryStopSummaryHeaderText = meridianText2;
    }

    @NonNull
    public static RowItineraryStopSummaryHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.group_stops_count;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.itinerary_stop_summary_header_chart;
            StopSummaryChart stopSummaryChart = (StopSummaryChart) ViewBindings.findChildViewById(view, i2);
            if (stopSummaryChart != null) {
                i2 = R.id.itinerary_stop_summary_header_text;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    return new RowItineraryStopSummaryHeaderBinding((LinearLayout) view, meridianText, stopSummaryChart, meridianText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowItineraryStopSummaryHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowItineraryStopSummaryHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_itinerary_stop_summary_header, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
