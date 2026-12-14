package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ItemActivityhubRewardsDetailsProgressTrackerStepBinding implements ViewBinding {

    @NonNull
    public final View activityhubRewardsDetailsProgressBar;

    @NonNull
    public final View activityhubRewardsDetailsProgressBarRest;

    @NonNull
    public final LinearLayout activityhubRewardsDetailsProgressDots;

    @NonNull
    public final RelativeLayout activityhubRewardsDetailsProgressDotsArea;

    @NonNull
    public final ImageView meridianIcon;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubRewardsDetailsProgressTrackerStepBinding(@NonNull LinearLayout linearLayout, @NonNull View view, @NonNull View view2, @NonNull LinearLayout linearLayout2, @NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView) {
        this.rootView = linearLayout;
        this.activityhubRewardsDetailsProgressBar = view;
        this.activityhubRewardsDetailsProgressBarRest = view2;
        this.activityhubRewardsDetailsProgressDots = linearLayout2;
        this.activityhubRewardsDetailsProgressDotsArea = relativeLayout;
        this.meridianIcon = imageView;
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsProgressTrackerStepBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.activityhub_rewards_details_progress_bar;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.activityhub_rewards_details_progress_bar_rest))) != null) {
            i2 = R.id.activityhub_rewards_details_progress_dots;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.activityhub_rewards_details_progress_dots_area;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                if (relativeLayout != null) {
                    i2 = R.id.meridian_icon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null) {
                        return new ItemActivityhubRewardsDetailsProgressTrackerStepBinding((LinearLayout) view, viewFindChildViewById2, viewFindChildViewById, linearLayout, relativeLayout, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsProgressTrackerStepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsProgressTrackerStepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_rewards_details_progress_tracker_step, viewGroup, false);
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
