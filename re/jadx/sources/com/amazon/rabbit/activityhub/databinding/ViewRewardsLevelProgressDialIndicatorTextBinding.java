package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewRewardsLevelProgressDialIndicatorTextBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView rewardsDialLevelPointsText;

    @NonNull
    public final TextView rewardsDialLevelText;

    @NonNull
    private final LinearLayout rootView;

    private ViewRewardsLevelProgressDialIndicatorTextBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.rewardsDialLevelPointsText = markdownTextView;
        this.rewardsDialLevelText = textView;
    }

    @NonNull
    public static ViewRewardsLevelProgressDialIndicatorTextBinding bind(@NonNull View view) {
        int i2 = R.id.rewards_dial_level_points_text;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.rewards_dial_level_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                return new ViewRewardsLevelProgressDialIndicatorTextBinding((LinearLayout) view, markdownTextView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewRewardsLevelProgressDialIndicatorTextBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewRewardsLevelProgressDialIndicatorTextBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_rewards_level_progress_dial_indicator_text, viewGroup, false);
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
