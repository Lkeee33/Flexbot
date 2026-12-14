package com.amazon.rabbit.android.map.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.loader.MeridianLoader;
import com.amazon.rabbit.android.map.R;

/* JADX INFO: loaded from: classes28.dex */
public final class RouteLoadingIndicatorBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout loadingOverlay;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final MeridianLoader routeLoadingProgress;

    private RouteLoadingIndicatorBinding(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull MeridianLoader meridianLoader) {
        this.rootView = relativeLayout;
        this.loadingOverlay = relativeLayout2;
        this.routeLoadingProgress = meridianLoader;
    }

    @NonNull
    public static RouteLoadingIndicatorBinding bind(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i2 = R.id.route_loading_progress;
        MeridianLoader meridianLoader = (MeridianLoader) ViewBindings.findChildViewById(view, i2);
        if (meridianLoader != null) {
            return new RouteLoadingIndicatorBinding(relativeLayout, relativeLayout, meridianLoader);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RouteLoadingIndicatorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RouteLoadingIndicatorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.route_loading_indicator, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
