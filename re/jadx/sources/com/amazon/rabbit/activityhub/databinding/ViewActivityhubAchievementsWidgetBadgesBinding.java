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
public final class ViewActivityhubAchievementsWidgetBadgesBinding implements ViewBinding {

    @NonNull
    public final LinearLayout achievementWidgetAchievementBadges;

    @NonNull
    public final ImageView achievementWidgetAchievementImage1;

    @NonNull
    public final ImageView achievementWidgetAchievementImage2;

    @NonNull
    public final ImageView achievementWidgetAchievementImage3;

    @NonNull
    public final MarkdownTextView achievementWidgetAchievementText1;

    @NonNull
    public final MarkdownTextView achievementWidgetAchievementText2;

    @NonNull
    public final MarkdownTextView achievementWidgetAchievementText3;

    @NonNull
    public final LinearLayout achievementWidgetFirstAchievementHolder;

    @NonNull
    public final LinearLayout achievementWidgetSecondAchievementHolder;

    @NonNull
    public final LinearLayout achievementWidgetThirdAchievementHolder;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubAchievementsWidgetBadgesBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5) {
        this.rootView = linearLayout;
        this.achievementWidgetAchievementBadges = linearLayout2;
        this.achievementWidgetAchievementImage1 = imageView;
        this.achievementWidgetAchievementImage2 = imageView2;
        this.achievementWidgetAchievementImage3 = imageView3;
        this.achievementWidgetAchievementText1 = markdownTextView;
        this.achievementWidgetAchievementText2 = markdownTextView2;
        this.achievementWidgetAchievementText3 = markdownTextView3;
        this.achievementWidgetFirstAchievementHolder = linearLayout3;
        this.achievementWidgetSecondAchievementHolder = linearLayout4;
        this.achievementWidgetThirdAchievementHolder = linearLayout5;
    }

    @NonNull
    public static ViewActivityhubAchievementsWidgetBadgesBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.achievementWidgetAchievementImage1;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.achievementWidgetAchievementImage2;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView2 != null) {
                i2 = R.id.achievementWidgetAchievementImage3;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView3 != null) {
                    i2 = R.id.achievementWidgetAchievementText1;
                    MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                    if (markdownTextView != null) {
                        i2 = R.id.achievementWidgetAchievementText2;
                        MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                        if (markdownTextView2 != null) {
                            i2 = R.id.achievementWidgetAchievementText3;
                            MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                            if (markdownTextView3 != null) {
                                i2 = R.id.achievementWidgetFirstAchievementHolder;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                if (linearLayout2 != null) {
                                    i2 = R.id.achievementWidgetSecondAchievementHolder;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                    if (linearLayout3 != null) {
                                        i2 = R.id.achievementWidgetThirdAchievementHolder;
                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                        if (linearLayout4 != null) {
                                            return new ViewActivityhubAchievementsWidgetBadgesBinding(linearLayout, linearLayout, imageView, imageView2, imageView3, markdownTextView, markdownTextView2, markdownTextView3, linearLayout2, linearLayout3, linearLayout4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubAchievementsWidgetBadgesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubAchievementsWidgetBadgesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_achievements_widget_badges, viewGroup, false);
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
