package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.box.MeridianBox;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubPerformanceInsightContainerBoxBinding implements ViewBinding {

    @NonNull
    public final MeridianBox performanceInsightCard;

    @NonNull
    public final ViewActivityhubPerformanceInsightContentBinding performanceInsightCardContent;

    @NonNull
    private final MeridianBox rootView;

    private ViewActivityhubPerformanceInsightContainerBoxBinding(@NonNull MeridianBox meridianBox, @NonNull MeridianBox meridianBox2, @NonNull ViewActivityhubPerformanceInsightContentBinding viewActivityhubPerformanceInsightContentBinding) {
        this.rootView = meridianBox;
        this.performanceInsightCard = meridianBox2;
        this.performanceInsightCardContent = viewActivityhubPerformanceInsightContentBinding;
    }

    @NonNull
    public static ViewActivityhubPerformanceInsightContainerBoxBinding bind(@NonNull View view) {
        MeridianBox meridianBox = (MeridianBox) view;
        int i2 = R.id.performanceInsightCardContent;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            return new ViewActivityhubPerformanceInsightContainerBoxBinding(meridianBox, meridianBox, ViewActivityhubPerformanceInsightContentBinding.bind(viewFindChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubPerformanceInsightContainerBoxBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubPerformanceInsightContainerBoxBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_performance_insight_container_box, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianBox getRoot() {
        return this.rootView;
    }
}
