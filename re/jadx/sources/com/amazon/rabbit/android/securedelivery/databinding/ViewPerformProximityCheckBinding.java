package com.amazon.rabbit.android.securedelivery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.securedelivery.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewPerformProximityCheckBinding implements ViewBinding {

    @NonNull
    public final FrameLayout proximityCheckAccessPointDetails;

    @NonNull
    public final ImageView proximityCheckAnimationInnerCircle;

    @NonNull
    public final ImageView proximityCheckAnimationOuterCircle;

    @NonNull
    public final ImageView proximityCheckCustomerImage;

    @NonNull
    public final LinearLayout proximityCheckCustomerImageLayout;

    @NonNull
    public final TextView proximityCheckOperationMessage;

    @NonNull
    public final TextView proximityCheckOperationTitle;

    @NonNull
    public final FrameLayout proximityCheckPackageNotes;

    @NonNull
    public final FrameLayout proximityCheckSuccessLayout;

    @NonNull
    private final View rootView;

    private ViewPerformProximityCheckBinding(@NonNull View view, @NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3) {
        this.rootView = view;
        this.proximityCheckAccessPointDetails = frameLayout;
        this.proximityCheckAnimationInnerCircle = imageView;
        this.proximityCheckAnimationOuterCircle = imageView2;
        this.proximityCheckCustomerImage = imageView3;
        this.proximityCheckCustomerImageLayout = linearLayout;
        this.proximityCheckOperationMessage = textView;
        this.proximityCheckOperationTitle = textView2;
        this.proximityCheckPackageNotes = frameLayout2;
        this.proximityCheckSuccessLayout = frameLayout3;
    }

    @NonNull
    public static ViewPerformProximityCheckBinding bind(@NonNull View view) {
        int i2 = R.id.proximity_check_access_point_details;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            i2 = R.id.proximity_check_animation_inner_circle;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.proximity_check_animation_outer_circle;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView2 != null) {
                    i2 = R.id.proximity_check_customer_image;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView3 != null) {
                        i2 = R.id.proximity_check_customer_image_layout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                        if (linearLayout != null) {
                            i2 = R.id.proximity_check_operation_message;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView != null) {
                                i2 = R.id.proximity_check_operation_title;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                                if (textView2 != null) {
                                    i2 = R.id.proximity_check_package_notes;
                                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                                    if (frameLayout2 != null) {
                                        i2 = R.id.proximity_check_success_layout;
                                        FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                                        if (frameLayout3 != null) {
                                            return new ViewPerformProximityCheckBinding(view, frameLayout, imageView, imageView2, imageView3, linearLayout, textView, textView2, frameLayout2, frameLayout3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewPerformProximityCheckBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_perform_proximity_check, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
