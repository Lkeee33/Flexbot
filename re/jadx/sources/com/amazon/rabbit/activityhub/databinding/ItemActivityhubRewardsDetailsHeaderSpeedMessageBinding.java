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
public final class ItemActivityhubRewardsDetailsHeaderSpeedMessageBinding implements ViewBinding {

    @NonNull
    public final ImageView activityHubRewardsDetailsEarningSpeedImage;

    @NonNull
    public final MarkdownTextView activityHubRewardsDetailsEarningSpeedMessageText;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubRewardsDetailsHeaderSpeedMessageBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull MarkdownTextView markdownTextView) {
        this.rootView = linearLayout;
        this.activityHubRewardsDetailsEarningSpeedImage = imageView;
        this.activityHubRewardsDetailsEarningSpeedMessageText = markdownTextView;
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderSpeedMessageBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubRewardsDetails_EarningSpeedImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.activityHubRewardsDetails_EarningSpeedMessageText;
            MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView != null) {
                return new ItemActivityhubRewardsDetailsHeaderSpeedMessageBinding((LinearLayout) view, imageView, markdownTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderSpeedMessageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHeaderSpeedMessageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_rewards_details_header_speed_message, viewGroup, false);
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
