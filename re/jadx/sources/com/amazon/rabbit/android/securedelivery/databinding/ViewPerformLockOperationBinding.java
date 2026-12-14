package com.amazon.rabbit.android.securedelivery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.securedelivery.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewPerformLockOperationBinding implements ViewBinding {

    @NonNull
    public final TextView lockActionText;

    @NonNull
    public final ImageView lockAnimationInnerCircle;

    @NonNull
    public final ImageView lockAnimationOuterCircle;

    @NonNull
    public final RelativeLayout lockOperationActionLayout;

    @NonNull
    public final ImageView lockOperationImage;

    @NonNull
    public final SecureDeliveryRecordingBannerBinding performLockOperationBanner;

    @NonNull
    private final View rootView;

    private ViewPerformLockOperationBinding(@NonNull View view, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView3, @NonNull SecureDeliveryRecordingBannerBinding secureDeliveryRecordingBannerBinding) {
        this.rootView = view;
        this.lockActionText = textView;
        this.lockAnimationInnerCircle = imageView;
        this.lockAnimationOuterCircle = imageView2;
        this.lockOperationActionLayout = relativeLayout;
        this.lockOperationImage = imageView3;
        this.performLockOperationBanner = secureDeliveryRecordingBannerBinding;
    }

    @NonNull
    public static ViewPerformLockOperationBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.lock_action_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.lock_animation_inner_circle;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.lock_animation_outer_circle;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView2 != null) {
                    i2 = R.id.lock_operation_action_layout;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                    if (relativeLayout != null) {
                        i2 = R.id.lock_operation_image;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                        if (imageView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.perform_lock_operation_banner))) != null) {
                            return new ViewPerformLockOperationBinding(view, textView, imageView, imageView2, relativeLayout, imageView3, SecureDeliveryRecordingBannerBinding.bind(viewFindChildViewById));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewPerformLockOperationBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_perform_lock_operation, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
