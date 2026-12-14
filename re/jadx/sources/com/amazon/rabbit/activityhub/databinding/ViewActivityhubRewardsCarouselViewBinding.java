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
import com.amazon.rabbit.activityhub.rewards.details.InnerRecyclerView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubRewardsCarouselViewBinding implements ViewBinding {

    @NonNull
    public final InnerRecyclerView rewardsCarousel;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubRewardsCarouselViewBinding(@NonNull LinearLayout linearLayout, @NonNull InnerRecyclerView innerRecyclerView) {
        this.rootView = linearLayout;
        this.rewardsCarousel = innerRecyclerView;
    }

    @NonNull
    public static ViewActivityhubRewardsCarouselViewBinding bind(@NonNull View view) {
        int i2 = R.id.rewardsCarousel;
        InnerRecyclerView innerRecyclerView = (InnerRecyclerView) ViewBindings.findChildViewById(view, i2);
        if (innerRecyclerView != null) {
            return new ViewActivityhubRewardsCarouselViewBinding((LinearLayout) view, innerRecyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubRewardsCarouselViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubRewardsCarouselViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_rewards_carousel_view, viewGroup, false);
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
