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
public final class ItemActivityhubRewardsCarouselCardBinding implements ViewBinding {

    @NonNull
    public final ImageView activityHubRewardsCarouselImage;

    @NonNull
    public final MarkdownTextView activityHubRewardsCarouselText;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubRewardsCarouselCardBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull MarkdownTextView markdownTextView) {
        this.rootView = linearLayout;
        this.activityHubRewardsCarouselImage = imageView;
        this.activityHubRewardsCarouselText = markdownTextView;
    }

    @NonNull
    public static ItemActivityhubRewardsCarouselCardBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubRewards_CarouselImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.activityHubRewards_CarouselText;
            MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView != null) {
                return new ItemActivityhubRewardsCarouselCardBinding((LinearLayout) view, imageView, markdownTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubRewardsCarouselCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubRewardsCarouselCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_rewards_carousel_card, viewGroup, false);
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
