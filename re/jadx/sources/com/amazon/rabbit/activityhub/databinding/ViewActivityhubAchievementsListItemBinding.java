package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubAchievementsListItemBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView achievementsListItemCategory;

    @NonNull
    public final ImageView achievementsListItemImage;

    @NonNull
    public final MarkdownTextView achievementsListItemTitle;

    @NonNull
    public final ProgressBar achievementsListListItemProgressBar;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubAchievementsListItemBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull ImageView imageView, @NonNull MarkdownTextView markdownTextView2, @NonNull ProgressBar progressBar) {
        this.rootView = linearLayout;
        this.achievementsListItemCategory = markdownTextView;
        this.achievementsListItemImage = imageView;
        this.achievementsListItemTitle = markdownTextView2;
        this.achievementsListListItemProgressBar = progressBar;
    }

    @NonNull
    public static ViewActivityhubAchievementsListItemBinding bind(@NonNull View view) {
        int i2 = R.id.achievementsListItemCategory;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.achievementsListItemImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.achievementsListItemTitle;
                MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView2 != null) {
                    i2 = R.id.achievementsList_listItemProgressBar;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                    if (progressBar != null) {
                        return new ViewActivityhubAchievementsListItemBinding((LinearLayout) view, markdownTextView, imageView, markdownTextView2, progressBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubAchievementsListItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubAchievementsListItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_achievements_list_item, viewGroup, false);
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
