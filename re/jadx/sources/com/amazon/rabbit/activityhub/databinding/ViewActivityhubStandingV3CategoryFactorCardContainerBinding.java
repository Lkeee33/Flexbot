package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rds.pillbadge.RDSPillBadge;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubStandingV3CategoryFactorCardContainerBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout activityHubStandingsFactorContainer;

    @NonNull
    public final RDSPillBadge activityHubStandingsFactorHeaderBadge;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final LinearLayout standingDetailsV2Layout;

    private ViewActivityhubStandingV3CategoryFactorCardContainerBinding(@NonNull LinearLayout linearLayout, @NonNull RelativeLayout relativeLayout, @NonNull RDSPillBadge rDSPillBadge, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.activityHubStandingsFactorContainer = relativeLayout;
        this.activityHubStandingsFactorHeaderBadge = rDSPillBadge;
        this.standingDetailsV2Layout = linearLayout2;
    }

    @NonNull
    public static ViewActivityhubStandingV3CategoryFactorCardContainerBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubStandingsFactorContainer;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
        if (relativeLayout != null) {
            i2 = R.id.activityHubStandingsFactorHeaderBadge;
            RDSPillBadge rDSPillBadge = (RDSPillBadge) ViewBindings.findChildViewById(view, i2);
            if (rDSPillBadge != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new ViewActivityhubStandingV3CategoryFactorCardContainerBinding(linearLayout, relativeLayout, rDSPillBadge, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubStandingV3CategoryFactorCardContainerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubStandingV3CategoryFactorCardContainerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_standing_v3_category_factor_card_container, viewGroup, false);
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
