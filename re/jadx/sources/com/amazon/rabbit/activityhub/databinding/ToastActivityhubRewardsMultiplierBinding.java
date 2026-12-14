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
public final class ToastActivityhubRewardsMultiplierBinding implements ViewBinding {

    @NonNull
    public final LinearLayout activityHubToastRewardsContainer;

    @NonNull
    public final ImageView activityHubToastRewardsMessageMultiplierImage;

    @NonNull
    public final MarkdownTextView activityHubToastRewardsMessageText;

    @NonNull
    private final LinearLayout rootView;

    private ToastActivityhubRewardsMultiplierBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull MarkdownTextView markdownTextView) {
        this.rootView = linearLayout;
        this.activityHubToastRewardsContainer = linearLayout2;
        this.activityHubToastRewardsMessageMultiplierImage = imageView;
        this.activityHubToastRewardsMessageText = markdownTextView;
    }

    @NonNull
    public static ToastActivityhubRewardsMultiplierBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.activityHubToastRewardsMessageMultiplierImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.activityHubToastRewardsMessageText;
            MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView != null) {
                return new ToastActivityhubRewardsMultiplierBinding(linearLayout, linearLayout, imageView, markdownTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ToastActivityhubRewardsMultiplierBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ToastActivityhubRewardsMultiplierBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.toast_activityhub_rewards_multiplier, viewGroup, false);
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
