package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.standingsV3.details.overview.StandingOverviewWidgetV3;

/* JADX INFO: loaded from: classes26.dex */
public final class WidgetActivityhubStandingV3DetailsHeaderBinding implements ViewBinding {

    @NonNull
    public final StandingOverviewWidgetV3 activityHubStandingsV3Overview;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final LinearLayout standingDetailsV3Layout;

    private WidgetActivityhubStandingV3DetailsHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull StandingOverviewWidgetV3 standingOverviewWidgetV3, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.activityHubStandingsV3Overview = standingOverviewWidgetV3;
        this.standingDetailsV3Layout = linearLayout2;
    }

    @NonNull
    public static WidgetActivityhubStandingV3DetailsHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubStandingsV3Overview;
        StandingOverviewWidgetV3 standingOverviewWidgetV3 = (StandingOverviewWidgetV3) ViewBindings.findChildViewById(view, i2);
        if (standingOverviewWidgetV3 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new WidgetActivityhubStandingV3DetailsHeaderBinding(linearLayout, standingOverviewWidgetV3, linearLayout);
    }

    @NonNull
    public static WidgetActivityhubStandingV3DetailsHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static WidgetActivityhubStandingV3DetailsHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.widget_activityhub_standing_v3_details_header, viewGroup, false);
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
