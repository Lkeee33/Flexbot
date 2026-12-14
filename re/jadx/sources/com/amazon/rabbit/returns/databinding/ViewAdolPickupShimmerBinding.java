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
public final class ViewAdolPickupShimmerBinding implements ViewBinding {

    @NonNull
    public final ShimmerFrameLayout adolPickupShimmer;

    @NonNull
    private final ShimmerFrameLayout rootView;

    private ViewAdolPickupShimmerBinding(@NonNull ShimmerFrameLayout shimmerFrameLayout, @NonNull ShimmerFrameLayout shimmerFrameLayout2) {
        this.rootView = shimmerFrameLayout;
        this.adolPickupShimmer = shimmerFrameLayout2;
    }

    @NonNull
    public static ViewAdolPickupShimmerBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view;
        return new ViewAdolPickupShimmerBinding(shimmerFrameLayout, shimmerFrameLayout);
    }

    @NonNull
    public static ViewAdolPickupShimmerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAdolPickupShimmerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_adol_pickup_shimmer, viewGroup, false);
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
