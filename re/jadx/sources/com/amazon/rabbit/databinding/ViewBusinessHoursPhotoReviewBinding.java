package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewBusinessHoursPhotoReviewBinding implements ViewBinding {

    @NonNull
    public final Guideline businessHoursReviewGuideline;

    @NonNull
    public final ImageView businessHoursReviewImageView;

    @NonNull
    public final TextView businessHoursReviewRetake;

    @NonNull
    public final TextView businessHoursReviewUsePhoto;

    @NonNull
    private final ConstraintLayout rootView;

    private ViewBusinessHoursPhotoReviewBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Guideline guideline, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = constraintLayout;
        this.businessHoursReviewGuideline = guideline;
        this.businessHoursReviewImageView = imageView;
        this.businessHoursReviewRetake = textView;
        this.businessHoursReviewUsePhoto = textView2;
    }

    @NonNull
    public static ViewBusinessHoursPhotoReviewBinding bind(@NonNull View view) {
        int i2 = R.id.business_hours_review_guideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
        if (guideline != null) {
            i2 = R.id.business_hours_review_imageView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.business_hours_review_retake;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    i2 = R.id.business_hours_review_use_photo;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        return new ViewBusinessHoursPhotoReviewBinding((ConstraintLayout) view, guideline, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewBusinessHoursPhotoReviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewBusinessHoursPhotoReviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_business_hours_photo_review, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
