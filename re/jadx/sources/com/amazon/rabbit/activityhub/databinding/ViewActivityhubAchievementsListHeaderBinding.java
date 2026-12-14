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
public final class ViewActivityhubAchievementsListHeaderBinding implements ViewBinding {

    @NonNull
    public final LinearLayout achievementsListAchievementGroupCollapse;

    @NonNull
    public final ViewActivityhubAchievementsListItemBinding achievementsListAchievementGroupPreviewFirst;

    @NonNull
    public final LinearLayout achievementsListAchievementGroupPreviewItems;

    @NonNull
    public final ViewActivityhubAchievementsListItemBinding achievementsListAchievementGroupPreviewSecond;

    @NonNull
    public final MarkdownTextView achievementsListAchievementGroupTitle;

    @NonNull
    public final LinearLayout achievementsListAchievementGroupViewAll;

    @NonNull
    public final MarkdownTextView activityHubAchievementsListCollapse;

    @NonNull
    public final MarkdownTextView activityHubAchievementsListViewAll;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubAchievementsListHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ViewActivityhubAchievementsListItemBinding viewActivityhubAchievementsListItemBinding, @NonNull LinearLayout linearLayout3, @NonNull ViewActivityhubAchievementsListItemBinding viewActivityhubAchievementsListItemBinding2, @NonNull MarkdownTextView markdownTextView, @NonNull LinearLayout linearLayout4, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3) {
        this.rootView = linearLayout;
        this.achievementsListAchievementGroupCollapse = linearLayout2;
        this.achievementsListAchievementGroupPreviewFirst = viewActivityhubAchievementsListItemBinding;
        this.achievementsListAchievementGroupPreviewItems = linearLayout3;
        this.achievementsListAchievementGroupPreviewSecond = viewActivityhubAchievementsListItemBinding2;
        this.achievementsListAchievementGroupTitle = markdownTextView;
        this.achievementsListAchievementGroupViewAll = linearLayout4;
        this.activityHubAchievementsListCollapse = markdownTextView2;
        this.activityHubAchievementsListViewAll = markdownTextView3;
    }

    @NonNull
    public static ViewActivityhubAchievementsListHeaderBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i2 = R.id.achievementsList_achievementGroupCollapse;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.achievementsList_achievementGroupPreviewFirst))) != null) {
            ViewActivityhubAchievementsListItemBinding viewActivityhubAchievementsListItemBindingBind = ViewActivityhubAchievementsListItemBinding.bind(viewFindChildViewById);
            i2 = R.id.achievementsList_achievementGroupPreviewItems;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i2 = R.id.achievementsList_achievementGroupPreviewSecond))) != null) {
                ViewActivityhubAchievementsListItemBinding viewActivityhubAchievementsListItemBindingBind2 = ViewActivityhubAchievementsListItemBinding.bind(viewFindChildViewById2);
                i2 = R.id.achievementsList_achievementGroupTitle;
                MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView != null) {
                    i2 = R.id.achievementsList_achievementGroupViewAll;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                    if (linearLayout3 != null) {
                        i2 = R.id.activityHubAchievementsList_collapse;
                        MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                        if (markdownTextView2 != null) {
                            i2 = R.id.activityHubAchievementsList_viewAll;
                            MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                            if (markdownTextView3 != null) {
                                return new ViewActivityhubAchievementsListHeaderBinding((LinearLayout) view, linearLayout, viewActivityhubAchievementsListItemBindingBind, linearLayout2, viewActivityhubAchievementsListItemBindingBind2, markdownTextView, linearLayout3, markdownTextView2, markdownTextView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubAchievementsListHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubAchievementsListHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_achievements_list_header, viewGroup, false);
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
