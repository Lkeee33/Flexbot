package com.amazon.rabbit.returns.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.returns.R;
import com.amazon.rabbit.returns.business.revy.adolselection.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes17.dex */
public final class ViewAdolLocationsShimmerBinding implements ViewBinding {

    @NonNull
    public final ShimmerFrameLayout adolLocationsShimmer;

    @NonNull
    private final ShimmerFrameLayout rootView;

    private ViewAdolLocationsShimmerBinding(@NonNull ShimmerFrameLayout shimmerFrameLayout, @NonNull ShimmerFrameLayout shimmerFrameLayout2) {
        this.rootView = shimmerFrameLayout;
        this.adolLocationsShimmer = shimmerFrameLayout2;
    }

    @NonNull
    public static ViewAdolLocationsShimmerBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view;
        return new ViewAdolLocationsShimmerBinding(shimmerFrameLayout, shimmerFrameLayout);
    }

    @NonNull
    public static ViewAdolLocationsShimmerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAdolLocationsShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_adol_locations_shimmer, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ShimmerFrameLayout getRoot() {
        return this.rootView;
    }
}
