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
import com.amazon.rabbit.activityhub.rewards.details.history.view.RewardsDetailsHistoryHeaderView;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubRewardsDetailsHistoryHeaderItemBinding implements ViewBinding {

    @NonNull
    public final RewardsDetailsHistoryHeaderView activityHubRewardsDetailsHistoryHeader;

    @NonNull
    public final MarkdownTextView rewardsDetailsHistoryLastUpdatedText;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubRewardsDetailsHistoryHeaderItemBinding(@NonNull LinearLayout linearLayout, @NonNull RewardsDetailsHistoryHeaderView rewardsDetailsHistoryHeaderView, @NonNull MarkdownTextView markdownTextView) {
        this.rootView = linearLayout;
        this.activityHubRewardsDetailsHistoryHeader = rewardsDetailsHistoryHeaderView;
        this.rewardsDetailsHistoryLastUpdatedText = markdownTextView;
    }

    @NonNull
    public static ViewActivityhubRewardsDetailsHistoryHeaderItemBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubRewardsDetailsHistory_Header;
        RewardsDetailsHistoryHeaderView rewardsDetailsHistoryHeaderView = (RewardsDetailsHistoryHeaderView) ViewBindings.findChildViewById(view, i2);
        if (rewardsDetailsHistoryHeaderView != null) {
            i2 = R.id.rewardsDetailsHistoryLastUpdatedText;
            MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView != null) {
                return new ViewActivityhubRewardsDetailsHistoryHeaderItemBinding((LinearLayout) view, rewardsDetailsHistoryHeaderView, markdownTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubRewardsDetailsHistoryHeaderItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubRewardsDetailsHistoryHeaderItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_rewards_details_history_header_item, viewGroup, false);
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
