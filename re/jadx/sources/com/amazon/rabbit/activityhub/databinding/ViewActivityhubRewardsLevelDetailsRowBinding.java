package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubRewardsLevelDetailsRowBinding implements ViewBinding {

    @NonNull
    public final ImageView activityHubRewardsLevelDetailsRewardsRowIcon;

    @NonNull
    public final MarkdownTextView activityHubRewardsLevelDetailsRewardsRowLink;

    @NonNull
    public final MarkdownTextView activityHubRewardsLevelDetailsRewardsRowText;

    @NonNull
    private final View rootView;

    private ViewActivityhubRewardsLevelDetailsRowBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2) {
        this.rootView = view;
        this.activityHubRewardsLevelDetailsRewardsRowIcon = imageView;
        this.activityHubRewardsLevelDetailsRewardsRowLink = markdownTextView;
        this.activityHubRewardsLevelDetailsRewardsRowText = markdownTextView2;
    }

    @NonNull
    public static ViewActivityhubRewardsLevelDetailsRowBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubRewardsLevelDetailsRewardsRowIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.activityHubRewardsLevelDetailsRewardsRowLink;
            MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView != null) {
                i2 = R.id.activityHubRewardsLevelDetailsRewardsRowText;
                MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView2 != null) {
                    return new ViewActivityhubRewardsLevelDetailsRowBinding(view, imageView, markdownTextView, markdownTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubRewardsLevelDetailsRowBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_activityhub_rewards_level_details_row, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
