package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubPromotionsWidgetBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView activityHubPromotionsWidgetDetailsText;

    @NonNull
    public final MarkdownTextView activityHubPromotionsWidgetLastUpdatedDateText;

    @NonNull
    public final LinearLayout activityHubPromotionsWidgetLayout;

    @NonNull
    public final ProgressBar activityHubPromotionsWidgetProgressBar;

    @NonNull
    public final MarkdownTextView activityHubPromotionsWidgetPromotionPeriodText;

    @NonNull
    public final MarkdownTextView activityHubPromotionsWidgetRewardAmountText;

    @NonNull
    public final MarkdownTextView activityHubPromotionsWidgetTitleText;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubPromotionsWidgetBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2, @NonNull LinearLayout linearLayout2, @NonNull ProgressBar progressBar, @NonNull MarkdownTextView markdownTextView3, @NonNull MarkdownTextView markdownTextView4, @NonNull MarkdownTextView markdownTextView5) {
        this.rootView = linearLayout;
        this.activityHubPromotionsWidgetDetailsText = markdownTextView;
        this.activityHubPromotionsWidgetLastUpdatedDateText = markdownTextView2;
        this.activityHubPromotionsWidgetLayout = linearLayout2;
        this.activityHubPromotionsWidgetProgressBar = progressBar;
        this.activityHubPromotionsWidgetPromotionPeriodText = markdownTextView3;
        this.activityHubPromotionsWidgetRewardAmountText = markdownTextView4;
        this.activityHubPromotionsWidgetTitleText = markdownTextView5;
    }

    @NonNull
    public static ViewActivityhubPromotionsWidgetBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubPromotionsWidgetDetailsText;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.activityHubPromotionsWidgetLastUpdatedDateText;
            MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i2 = R.id.activityHubPromotionsWidgetProgressBar;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                if (progressBar != null) {
                    i2 = R.id.activityHubPromotionsWidgetPromotionPeriodText;
                    MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                    if (markdownTextView3 != null) {
                        i2 = R.id.activityHubPromotionsWidgetRewardAmountText;
                        MarkdownTextView markdownTextView4 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                        if (markdownTextView4 != null) {
                            i2 = R.id.activityHubPromotionsWidgetTitleText;
                            MarkdownTextView markdownTextView5 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                            if (markdownTextView5 != null) {
                                return new ViewActivityhubPromotionsWidgetBinding(linearLayout, markdownTextView, markdownTextView2, linearLayout, progressBar, markdownTextView3, markdownTextView4, markdownTextView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubPromotionsWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubPromotionsWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_promotions_widget, viewGroup, false);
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
