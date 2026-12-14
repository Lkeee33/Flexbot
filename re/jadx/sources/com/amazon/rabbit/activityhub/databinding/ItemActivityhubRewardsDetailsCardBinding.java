package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ItemActivityhubRewardsDetailsCardBinding implements ViewBinding {

    @NonNull
    public final ImageView activityHubRewardsDetailsCardImage;

    @NonNull
    public final ImageView activityHubRewardsDetailsCardLockImage;

    @NonNull
    public final MarkdownTextView activityHubRewardsDetailsCardPointsLabel;

    @NonNull
    public final MarkdownTextView activityHubRewardsDetailsCardSubtitle;

    @NonNull
    public final MeridianButton activityHubRewardsDetailsOffersButton;

    @NonNull
    public final LinearLayout activityHubRewardsDetailsSubtitleAndButton;

    @NonNull
    private final RelativeLayout rootView;

    private ItemActivityhubRewardsDetailsCardBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2, @NonNull MeridianButton meridianButton, @NonNull LinearLayout linearLayout) {
        this.rootView = relativeLayout;
        this.activityHubRewardsDetailsCardImage = imageView;
        this.activityHubRewardsDetailsCardLockImage = imageView2;
        this.activityHubRewardsDetailsCardPointsLabel = markdownTextView;
        this.activityHubRewardsDetailsCardSubtitle = markdownTextView2;
        this.activityHubRewardsDetailsOffersButton = meridianButton;
        this.activityHubRewardsDetailsSubtitleAndButton = linearLayout;
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsCardBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubRewardsDetails_CardImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.activityHubRewardsDetails_CardLockImage;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView2 != null) {
                i2 = R.id.activityHubRewardsDetails_CardPointsLabel;
                MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView != null) {
                    i2 = R.id.activityHubRewardsDetails_CardSubtitle;
                    MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                    if (markdownTextView2 != null) {
                        i2 = R.id.activityHubRewardsDetails_OffersButton;
                        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                        if (meridianButton != null) {
                            i2 = R.id.activityHubRewardsDetails_SubtitleAndButton;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                            if (linearLayout != null) {
                                return new ItemActivityhubRewardsDetailsCardBinding((RelativeLayout) view, imageView, imageView2, markdownTextView, markdownTextView2, meridianButton, linearLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_rewards_details_card, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
