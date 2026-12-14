package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubRewardsOnboardingModalScreenBinding implements ViewBinding {

    @NonNull
    public final ScrollView rewardsOnboardingModalScreen;

    @NonNull
    public final MarkdownTextView rewardsOnboardingModalScreenBodyText;

    @NonNull
    public final MarkdownTextView rewardsOnboardingModalScreenHeaderText;

    @NonNull
    public final ImageView rewardsOnboardingModalScreenImage;

    @NonNull
    private final ScrollView rootView;

    private ViewActivityhubRewardsOnboardingModalScreenBinding(@NonNull ScrollView scrollView, @NonNull ScrollView scrollView2, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2, @NonNull ImageView imageView) {
        this.rootView = scrollView;
        this.rewardsOnboardingModalScreen = scrollView2;
        this.rewardsOnboardingModalScreenBodyText = markdownTextView;
        this.rewardsOnboardingModalScreenHeaderText = markdownTextView2;
        this.rewardsOnboardingModalScreenImage = imageView;
    }

    @NonNull
    public static ViewActivityhubRewardsOnboardingModalScreenBinding bind(@NonNull View view) {
        ScrollView scrollView = (ScrollView) view;
        int i2 = R.id.rewardsOnboardingModalScreenBodyText;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.rewardsOnboardingModalScreenHeaderText;
            MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView2 != null) {
                i2 = R.id.rewardsOnboardingModalScreenImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    return new ViewActivityhubRewardsOnboardingModalScreenBinding(scrollView, scrollView, markdownTextView, markdownTextView2, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubRewardsOnboardingModalScreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubRewardsOnboardingModalScreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_rewards_onboarding_modal_screen, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}
