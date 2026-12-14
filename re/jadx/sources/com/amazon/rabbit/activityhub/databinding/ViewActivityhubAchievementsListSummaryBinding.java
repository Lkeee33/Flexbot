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
public final class ViewActivityhubAchievementsListSummaryBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView achievementWidgetCountLabel;

    @NonNull
    public final MarkdownTextView achievementsFAQButton;

    @NonNull
    public final MarkdownTextView activityHubAchievementWidgetTitle;

    @NonNull
    public final LinearLayout activityhubAchievementsList;

    @NonNull
    public final ViewActivityhubLifetimeComplimentGridBinding lifetimeComplimentGrid;

    @NonNull
    public final View objectiveSeperator;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubAchievementsListSummaryBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3, @NonNull LinearLayout linearLayout2, @NonNull ViewActivityhubLifetimeComplimentGridBinding viewActivityhubLifetimeComplimentGridBinding, @NonNull View view) {
        this.rootView = linearLayout;
        this.achievementWidgetCountLabel = markdownTextView;
        this.achievementsFAQButton = markdownTextView2;
        this.activityHubAchievementWidgetTitle = markdownTextView3;
        this.activityhubAchievementsList = linearLayout2;
        this.lifetimeComplimentGrid = viewActivityhubLifetimeComplimentGridBinding;
        this.objectiveSeperator = view;
    }

    @NonNull
    public static ViewActivityhubAchievementsListSummaryBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.achievementWidgetCountLabel;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.achievements_FAQButton;
            MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView2 != null) {
                i2 = R.id.activityHubAchievementWidget_title;
                MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView3 != null) {
                    i2 = R.id.activityhub_achievements_list;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                    if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.lifetimeComplimentGrid))) != null) {
                        ViewActivityhubLifetimeComplimentGridBinding viewActivityhubLifetimeComplimentGridBindingBind = ViewActivityhubLifetimeComplimentGridBinding.bind(viewFindChildViewById);
                        i2 = R.id.objectiveSeperator;
                        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
                        if (viewFindChildViewById2 != null) {
                            return new ViewActivityhubAchievementsListSummaryBinding((LinearLayout) view, markdownTextView, markdownTextView2, markdownTextView3, linearLayout, viewActivityhubLifetimeComplimentGridBindingBind, viewFindChildViewById2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubAchievementsListSummaryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubAchievementsListSummaryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_achievements_list_summary, viewGroup, false);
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
