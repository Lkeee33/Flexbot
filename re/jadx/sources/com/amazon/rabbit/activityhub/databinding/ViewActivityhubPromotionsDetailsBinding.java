package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.presentation.view.ChallengesProgressBarView;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubPromotionsDetailsBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView promotionsDetailsDescription;

    @NonNull
    public final MarkdownTextView promotionsDetailsDescriptionExtraConditions;

    @NonNull
    public final MarkdownTextView promotionsDetailsDescriptionExtraConditionsPoints;

    @NonNull
    public final MarkdownTextView promotionsDetailsHyperlink;

    @NonNull
    public final Space promotionsDetailsLink;

    @NonNull
    public final MarkdownTextView promotionsDetailsTimeLeft;

    @NonNull
    public final MarkdownTextView promotionsDetailsTitle;

    @NonNull
    public final LinearLayout promotionsDetailsTocLink;

    @NonNull
    public final LinearLayout promotionsDetailsWidget;

    @NonNull
    public final MarkdownTextView promotionsDetailsWidgetLastUpdated;

    @NonNull
    public final MarkdownTextView promotionsDetailsWidgetOutcomeDescription;

    @NonNull
    public final ImageView promotionsDetailsWidgetOutcomeImage;

    @NonNull
    public final MarkdownTextView promotionsDetailsWidgetOutcomeSubtitle;

    @NonNull
    public final MarkdownTextView promotionsDetailsWidgetOutcomeTitle;

    @NonNull
    public final MarkdownTextView promotionsDetailsWidgetProgress;

    @NonNull
    public final ChallengesProgressBarView promotionsDetailsWidgetProgressBar;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubPromotionsDetailsBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3, @NonNull MarkdownTextView markdownTextView4, @NonNull Space space, @NonNull MarkdownTextView markdownTextView5, @NonNull MarkdownTextView markdownTextView6, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull MarkdownTextView markdownTextView7, @NonNull MarkdownTextView markdownTextView8, @NonNull ImageView imageView, @NonNull MarkdownTextView markdownTextView9, @NonNull MarkdownTextView markdownTextView10, @NonNull MarkdownTextView markdownTextView11, @NonNull ChallengesProgressBarView challengesProgressBarView) {
        this.rootView = linearLayout;
        this.promotionsDetailsDescription = markdownTextView;
        this.promotionsDetailsDescriptionExtraConditions = markdownTextView2;
        this.promotionsDetailsDescriptionExtraConditionsPoints = markdownTextView3;
        this.promotionsDetailsHyperlink = markdownTextView4;
        this.promotionsDetailsLink = space;
        this.promotionsDetailsTimeLeft = markdownTextView5;
        this.promotionsDetailsTitle = markdownTextView6;
        this.promotionsDetailsTocLink = linearLayout2;
        this.promotionsDetailsWidget = linearLayout3;
        this.promotionsDetailsWidgetLastUpdated = markdownTextView7;
        this.promotionsDetailsWidgetOutcomeDescription = markdownTextView8;
        this.promotionsDetailsWidgetOutcomeImage = imageView;
        this.promotionsDetailsWidgetOutcomeSubtitle = markdownTextView9;
        this.promotionsDetailsWidgetOutcomeTitle = markdownTextView10;
        this.promotionsDetailsWidgetProgress = markdownTextView11;
        this.promotionsDetailsWidgetProgressBar = challengesProgressBarView;
    }

    @NonNull
    public static ViewActivityhubPromotionsDetailsBinding bind(@NonNull View view) {
        int i2 = R.id.promotionsDetails_description;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.promotionsDetails_description_extra_conditions;
            MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView2 != null) {
                i2 = R.id.promotionsDetails_description_extra_conditions_points;
                MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView3 != null) {
                    i2 = R.id.promotionsDetails_hyperlink;
                    MarkdownTextView markdownTextView4 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                    if (markdownTextView4 != null) {
                        i2 = R.id.promotionsDetails_link;
                        Space space = (Space) ViewBindings.findChildViewById(view, i2);
                        if (space != null) {
                            i2 = R.id.promotionsDetails_time_left;
                            MarkdownTextView markdownTextView5 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                            if (markdownTextView5 != null) {
                                i2 = R.id.promotionsDetails_title;
                                MarkdownTextView markdownTextView6 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                if (markdownTextView6 != null) {
                                    i2 = R.id.promotionsDetails_toc_link;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                    if (linearLayout != null) {
                                        i2 = R.id.promotionsDetails_widget;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                        if (linearLayout2 != null) {
                                            i2 = R.id.promotionsDetails_widget_last_updated;
                                            MarkdownTextView markdownTextView7 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                            if (markdownTextView7 != null) {
                                                i2 = R.id.promotionsDetails_widget_outcome_description;
                                                MarkdownTextView markdownTextView8 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                                if (markdownTextView8 != null) {
                                                    i2 = R.id.promotionsDetails_widget_outcome_image;
                                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                                                    if (imageView != null) {
                                                        i2 = R.id.promotionsDetails_widget_outcome_subtitle;
                                                        MarkdownTextView markdownTextView9 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                                        if (markdownTextView9 != null) {
                                                            i2 = R.id.promotionsDetails_widget_outcome_title;
                                                            MarkdownTextView markdownTextView10 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                                            if (markdownTextView10 != null) {
                                                                i2 = R.id.promotionsDetails_widget_progress;
                                                                MarkdownTextView markdownTextView11 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                                                if (markdownTextView11 != null) {
                                                                    i2 = R.id.promotionsDetails_widget_progressBar;
                                                                    ChallengesProgressBarView challengesProgressBarView = (ChallengesProgressBarView) ViewBindings.findChildViewById(view, i2);
                                                                    if (challengesProgressBarView != null) {
                                                                        return new ViewActivityhubPromotionsDetailsBinding((LinearLayout) view, markdownTextView, markdownTextView2, markdownTextView3, markdownTextView4, space, markdownTextView5, markdownTextView6, linearLayout, linearLayout2, markdownTextView7, markdownTextView8, imageView, markdownTextView9, markdownTextView10, markdownTextView11, challengesProgressBarView);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
    public static ViewActivityhubPromotionsDetailsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubPromotionsDetailsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_promotions_details, viewGroup, false);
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
