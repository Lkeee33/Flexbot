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
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ItemActivityhubRewardsDetailsHeaderNoRewardsBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView activityHubRewardDetailsNoRewardsTitle;

    @NonNull
    public final MarkdownTextView activityHubRewardsDetailsNoRewardsText;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubRewardsDetailsHeaderNoRewardsBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2) {
        this.rootView = linearLayout;
        this.activityHubRewardDetailsNoRewardsTitle = markdownTextView;
        this.activityHubRewardsDetailsNoRewardsText = markdownTextView2;
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderNoRewardsBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubRewardDetails_NoRewards_Title;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.activityHubRewardsDetails_NoRewards_Text;
            MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView2 != null) {
                return new ItemActivityhubRewardsDetailsHeaderNoRewardsBinding((LinearLayout) view, markdownTextView, markdownTextView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderNoRewardsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderNoRewardsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_rewards_details_header_no_rewards, viewGroup, false);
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
