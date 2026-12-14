package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.card.MeridianCard;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubPerformanceInsightContainerCardBinding implements ViewBinding {

    @NonNull
    public final MeridianCard performanceInsightCard;

    @NonNull
    public final ViewActivityhubPerformanceInsightContentBinding performanceInsightCardContent;

    @NonNull
    private final MeridianCard rootView;

    private ViewActivityhubPerformanceInsightContainerCardBinding(@NonNull MeridianCard meridianCard, @NonNull MeridianCard meridianCard2, @NonNull ViewActivityhubPerformanceInsightContentBinding viewActivityhubPerformanceInsightContentBinding) {
        this.rootView = meridianCard;
        this.performanceInsightCard = meridianCard2;
        this.performanceInsightCardContent = viewActivityhubPerformanceInsightContentBinding;
    }

    @NonNull
    public static ViewActivityhubPerformanceInsightContainerCardBinding bind(@NonNull View view) {
        MeridianCard meridianCard = (MeridianCard) view;
        int i2 = R.id.performanceInsightCardContent;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            return new ViewActivityhubPerformanceInsightContainerCardBinding(meridianCard, meridianCard, ViewActivityhubPerformanceInsightContentBinding.bind(viewFindChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubPerformanceInsightContainerCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubPerformanceInsightContainerCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_performance_insight_container_card, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianCard getRoot() {
        return this.rootView;
    }
}
