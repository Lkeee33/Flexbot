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

/* JADX INFO: loaded from: classes26.dex */
public final class ItemActivityhubRewardsDetailsHeaderBinding implements ViewBinding {

    @NonNull
    public final ItemActivityhubRewardsDetailsHeaderNoRewardsBinding activityHubRewardsDetailsHeaderNoRewards;

    @NonNull
    public final ItemActivityhubRewardsDetailsHeaderUnlockedRewardBinding activityHubRewardsDetailsHeaderUnlockedRewards;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubRewardsDetailsHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull ItemActivityhubRewardsDetailsHeaderNoRewardsBinding itemActivityhubRewardsDetailsHeaderNoRewardsBinding, @NonNull ItemActivityhubRewardsDetailsHeaderUnlockedRewardBinding itemActivityhubRewardsDetailsHeaderUnlockedRewardBinding) {
        this.rootView = linearLayout;
        this.activityHubRewardsDetailsHeaderNoRewards = itemActivityhubRewardsDetailsHeaderNoRewardsBinding;
        this.activityHubRewardsDetailsHeaderUnlockedRewards = itemActivityhubRewardsDetailsHeaderUnlockedRewardBinding;
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubRewardsDetails_HeaderNoRewards;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            ItemActivityhubRewardsDetailsHeaderNoRewardsBinding itemActivityhubRewardsDetailsHeaderNoRewardsBindingBind = ItemActivityhubRewardsDetailsHeaderNoRewardsBinding.bind(viewFindChildViewById);
            int i3 = R.id.activityHubRewardsDetails_HeaderUnlockedRewards;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById2 != null) {
                return new ItemActivityhubRewardsDetailsHeaderBinding((LinearLayout) view, itemActivityhubRewardsDetailsHeaderNoRewardsBindingBind, ItemActivityhubRewardsDetailsHeaderUnlockedRewardBinding.bind(viewFindChildViewById2));
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_rewards_details_header, viewGroup, false);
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
