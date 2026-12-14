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
public final class ItemActivityhubChallengesV2CellBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView activityHubChallengesCellDescription;

    @NonNull
    public final ImageView activityHubChallengesCellImage;

    @NonNull
    public final ChallengesProgressBarView activityHubChallengesCellProgressBar;

    @NonNull
    public final MarkdownTextView activityHubChallengesCellTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubChallengesV2CellBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull ImageView imageView, @NonNull ChallengesProgressBarView challengesProgressBarView, @NonNull MarkdownTextView markdownTextView2) {
        this.rootView = linearLayout;
        this.activityHubChallengesCellDescription = markdownTextView;
        this.activityHubChallengesCellImage = imageView;
        this.activityHubChallengesCellProgressBar = challengesProgressBarView;
        this.activityHubChallengesCellTitle = markdownTextView2;
    }

    @NonNull
    public static ItemActivityhubChallengesV2CellBinding bind(@NonNull View view) {
        int i2 = R.id.activityHub_challenges_cell_description;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.activityHub_challenges_cell_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.activityHub_challenges_cell_progressBar;
                ChallengesProgressBarView challengesProgressBarView = (ChallengesProgressBarView) ViewBindings.findChildViewById(view, i2);
                if (challengesProgressBarView != null) {
                    i2 = R.id.activityHub_challenges_cell_title;
                    MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                    if (markdownTextView2 != null) {
                        return new ItemActivityhubChallengesV2CellBinding((LinearLayout) view, markdownTextView, imageView, challengesProgressBarView, markdownTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubChallengesV2CellBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubChallengesV2CellBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_challenges_v2_cell, viewGroup, false);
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
