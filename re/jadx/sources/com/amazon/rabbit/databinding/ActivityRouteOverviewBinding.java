package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rds.buttonlayout.RDSButtonLayout;

/* JADX INFO: loaded from: classes26.dex */
public final class ActivityRouteOverviewBinding implements ViewBinding {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final RDSButtonLayout routeOverviewButtonLayout;

    private ActivityRouteOverviewBinding(@NonNull FrameLayout frameLayout, @NonNull RDSButtonLayout rDSButtonLayout) {
        this.rootView = frameLayout;
        this.routeOverviewButtonLayout = rDSButtonLayout;
    }

    @NonNull
    public static ActivityRouteOverviewBinding bind(@NonNull View view) {
        int i2 = R.id.route_overview_button_layout;
        RDSButtonLayout rDSButtonLayout = (RDSButtonLayout) ViewBindings.findChildViewById(view, i2);
        if (rDSButtonLayout != null) {
            return new ActivityRouteOverviewBinding((FrameLayout) view, rDSButtonLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ActivityRouteOverviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityRouteOverviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_route_overview, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
