package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class PerformanceInsightModalsViewPagerBinding implements ViewBinding {

    @NonNull
    public final ViewPager2 performanceInsightModalsViewPager;

    @NonNull
    private final ViewPager2 rootView;

    private PerformanceInsightModalsViewPagerBinding(@NonNull ViewPager2 viewPager2, @NonNull ViewPager2 viewPager3) {
        this.rootView = viewPager2;
        this.performanceInsightModalsViewPager = viewPager3;
    }

    @NonNull
    public static PerformanceInsightModalsViewPagerBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ViewPager2 viewPager2 = (ViewPager2) view;
        return new PerformanceInsightModalsViewPagerBinding(viewPager2, viewPager2);
    }

    @NonNull
    public static PerformanceInsightModalsViewPagerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PerformanceInsightModalsViewPagerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.performance_insight_modals_view_pager, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ViewPager2 getRoot() {
        return this.rootView;
    }
}
