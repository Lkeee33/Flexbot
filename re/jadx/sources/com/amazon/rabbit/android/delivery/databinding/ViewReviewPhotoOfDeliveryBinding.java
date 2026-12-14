package com.amazon.rabbit.android.delivery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.delivery.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewReviewPhotoOfDeliveryBinding implements ViewBinding {

    @NonNull
    public final ImageView reviewPhotoOfDeliveryImagePreview;

    @NonNull
    public final MeridianButton reviewPhotoOfDeliveryRetakeButton;

    @NonNull
    private final View rootView;

    private ViewReviewPhotoOfDeliveryBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull MeridianButton meridianButton) {
        this.rootView = view;
        this.reviewPhotoOfDeliveryImagePreview = imageView;
        this.reviewPhotoOfDeliveryRetakeButton = meridianButton;
    }

    @NonNull
    public static ViewReviewPhotoOfDeliveryBinding bind(@NonNull View view) {
        int i2 = R.id.review_photo_of_delivery_image_preview;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.review_photo_of_delivery_retake_button;
            MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
            if (meridianButton != null) {
                return new ViewReviewPhotoOfDeliveryBinding(view, imageView, meridianButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewReviewPhotoOfDeliveryBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_review_photo_of_delivery, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
