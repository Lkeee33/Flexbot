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
public final class ViewActivityhubAchievementsWidgetZeroBinding implements ViewBinding {

    @NonNull
    public final LinearLayout achievementWidgetZero;

    @NonNull
    public final MarkdownTextView activityHubAchievementWidgetZeroText;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubAchievementsWidgetZeroBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull MarkdownTextView markdownTextView) {
        this.rootView = linearLayout;
        this.achievementWidgetZero = linearLayout2;
        this.activityHubAchievementWidgetZeroText = markdownTextView;
    }

    @NonNull
    public static ViewActivityhubAchievementsWidgetZeroBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.activityHubAchievementWidget_ZeroText;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            return new ViewActivityhubAchievementsWidgetZeroBinding(linearLayout, linearLayout, markdownTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubAchievementsWidgetZeroBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubAchievementsWidgetZeroBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_achievements_widget_zero, viewGroup, false);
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
