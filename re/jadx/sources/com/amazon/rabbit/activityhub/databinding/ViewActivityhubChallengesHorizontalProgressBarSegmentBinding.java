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
import com.amazon.rabbit.activityhub.presentation.view.CustomSeekBar;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubChallengesHorizontalProgressBarSegmentBinding implements ViewBinding {

    @NonNull
    public final CustomSeekBar progressBarSegment;

    @NonNull
    public final MarkdownTextView promotionProgressSegmentRewardText;

    @NonNull
    public final ImageView promotionProgressSegmentStatusIcon;

    @NonNull
    public final MarkdownTextView promotionProgressSegmentText;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubChallengesHorizontalProgressBarSegmentBinding(@NonNull LinearLayout linearLayout, @NonNull CustomSeekBar customSeekBar, @NonNull MarkdownTextView markdownTextView, @NonNull ImageView imageView, @NonNull MarkdownTextView markdownTextView2) {
        this.rootView = linearLayout;
        this.progressBarSegment = customSeekBar;
        this.promotionProgressSegmentRewardText = markdownTextView;
        this.promotionProgressSegmentStatusIcon = imageView;
        this.promotionProgressSegmentText = markdownTextView2;
    }

    @NonNull
    public static ViewActivityhubChallengesHorizontalProgressBarSegmentBinding bind(@NonNull View view) {
        int i2 = R.id.progressBarSegment;
        CustomSeekBar customSeekBar = (CustomSeekBar) ViewBindings.findChildViewById(view, i2);
        if (customSeekBar != null) {
            i2 = R.id.promotionProgressSegmentRewardText;
            MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView != null) {
                i2 = R.id.promotionProgressSegmentStatusIcon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    i2 = R.id.promotionProgressSegmentText;
                    MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                    if (markdownTextView2 != null) {
                        return new ViewActivityhubChallengesHorizontalProgressBarSegmentBinding((LinearLayout) view, customSeekBar, markdownTextView, imageView, markdownTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubChallengesHorizontalProgressBarSegmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubChallengesHorizontalProgressBarSegmentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_challenges_horizontal_progress_bar_segment, viewGroup, false);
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
