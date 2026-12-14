package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ItemActivityhubRewardsDetailsHeaderUnlockedRewardBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView activityHubRewardsDetailsEarningPeriodText;

    @NonNull
    public final ImageView activityHubRewardsDetailsHeaderImage;

    @NonNull
    public final LinearLayout activityHubRewardsDetailsHeaderNextReward;

    @NonNull
    public final MarkdownTextView activityHubRewardsDetailsHeaderSubTitle;

    @NonNull
    public final MarkdownTextView activityHubRewardsDetailsHeaderUnlockText;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubRewardsDetailsHeaderUnlockedRewardBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3) {
        this.rootView = linearLayout;
        this.activityHubRewardsDetailsEarningPeriodText = markdownTextView;
        this.activityHubRewardsDetailsHeaderImage = imageView;
        this.activityHubRewardsDetailsHeaderNextReward = linearLayout2;
        this.activityHubRewardsDetailsHeaderSubTitle = markdownTextView2;
        this.activityHubRewardsDetailsHeaderUnlockText = markdownTextView3;
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderUnlockedRewardBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubRewardsDetails_EarningPeriodText;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.activityHubRewardsDetails_HeaderImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.activityHubRewardsDetails_HeaderNextReward;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout != null) {
                    i2 = R.id.activityHubRewardsDetails_HeaderSubTitle;
                    MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                    if (markdownTextView2 != null) {
                        i2 = R.id.activityHubRewardsDetails_HeaderUnlockText;
                        MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                        if (markdownTextView3 != null) {
                            return new ItemActivityhubRewardsDetailsHeaderUnlockedRewardBinding((LinearLayout) view, markdownTextView, imageView, linearLayout, markdownTextView2, markdownTextView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderUnlockedRewardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderUnlockedRewardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_rewards_details_header_unlocked_reward, viewGroup, false);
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
