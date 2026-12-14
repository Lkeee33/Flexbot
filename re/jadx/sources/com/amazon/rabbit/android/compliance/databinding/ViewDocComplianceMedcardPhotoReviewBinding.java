package com.amazon.rabbit.android.compliance.databinding;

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
import com.amazon.rabbit.android.compliance.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewDocComplianceMedcardPhotoReviewBinding implements ViewBinding {

    @NonNull
    public final Guideline medcardReviewGuideline;

    @NonNull
    public final ImageView medcardReviewImageView;

    @NonNull
    public final TextView medcardReviewRetake;

    @NonNull
    public final TextView medcardReviewUse;

    @NonNull
    private final ConstraintLayout rootView;

    private ViewDocComplianceMedcardPhotoReviewBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Guideline guideline, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = constraintLayout;
        this.medcardReviewGuideline = guideline;
        this.medcardReviewImageView = imageView;
        this.medcardReviewRetake = textView;
        this.medcardReviewUse = textView2;
    }

    @NonNull
    public static ViewDocComplianceMedcardPhotoReviewBinding bind(@NonNull View view) {
        int i2 = R.id.medcard_review_guideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
        if (guideline != null) {
            i2 = R.id.medcard_review_image_view;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.medcard_review_retake;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    i2 = R.id.medcard_review_use;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        return new ViewDocComplianceMedcardPhotoReviewBinding((ConstraintLayout) view, guideline, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewDocComplianceMedcardPhotoReviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewDocComplianceMedcardPhotoReviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_doc_compliance_medcard_photo_review, viewGroup, false);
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
