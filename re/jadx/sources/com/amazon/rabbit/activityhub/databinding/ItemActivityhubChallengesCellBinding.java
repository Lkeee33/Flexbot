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
import com.amazon.rabbit.activityhub.presentation.view.ChallengesProgressBarView;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ItemActivityhubChallengesCellBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView activityHubChallengesCellDescription;

    @NonNull
    public final ImageView activityHubChallengesCellImage;

    @NonNull
    public final LinearLayout activityHubChallengesCellProgress;

    @NonNull
    public final ChallengesProgressBarView activityHubChallengesCellProgressBar;

    @NonNull
    public final MarkdownTextView activityHubChallengesCellProgressText;

    @NonNull
    public final MarkdownTextView activityHubChallengesCellTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubChallengesCellBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull ChallengesProgressBarView challengesProgressBarView, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3) {
        this.rootView = linearLayout;
        this.activityHubChallengesCellDescription = markdownTextView;
        this.activityHubChallengesCellImage = imageView;
        this.activityHubChallengesCellProgress = linearLayout2;
        this.activityHubChallengesCellProgressBar = challengesProgressBarView;
        this.activityHubChallengesCellProgressText = markdownTextView2;
        this.activityHubChallengesCellTitle = markdownTextView3;
    }

    @NonNull
    public static ItemActivityhubChallengesCellBinding bind(@NonNull View view) {
        int i2 = R.id.activityHub_challenges_cell_description;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.activityHub_challenges_cell_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.activityHub_challenges_cell_progress;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout != null) {
                    i2 = R.id.activityHub_challenges_cell_progressBar;
                    ChallengesProgressBarView challengesProgressBarView = (ChallengesProgressBarView) ViewBindings.findChildViewById(view, i2);
                    if (challengesProgressBarView != null) {
                        i2 = R.id.activityHub_challenges_cell_progressText;
                        MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                        if (markdownTextView2 != null) {
                            i2 = R.id.activityHub_challenges_cell_title;
                            MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                            if (markdownTextView3 != null) {
                                return new ItemActivityhubChallengesCellBinding((LinearLayout) view, markdownTextView, imageView, linearLayout, challengesProgressBarView, markdownTextView2, markdownTextView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubChallengesCellBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubChallengesCellBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_challenges_cell, viewGroup, false);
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
