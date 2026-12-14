package com.amazon.rabbit.android.securedelivery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.loader.MeridianLoader;
import com.amazon.rabbit.android.securedelivery.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewSecureDeliveryLockProgressLargeBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final ImageView secureDeliveryLockCheckmarkIcon;

    @NonNull
    public final MeridianLoader secureDeliveryLockLoader;

    @NonNull
    public final FrameLayout secureDeliveryLockSuccessCheckmark;

    private ViewSecureDeliveryLockProgressLargeBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull MeridianLoader meridianLoader, @NonNull FrameLayout frameLayout) {
        this.rootView = view;
        this.secureDeliveryLockCheckmarkIcon = imageView;
        this.secureDeliveryLockLoader = meridianLoader;
        this.secureDeliveryLockSuccessCheckmark = frameLayout;
    }

    @NonNull
    public static ViewSecureDeliveryLockProgressLargeBinding bind(@NonNull View view) {
        int i2 = R.id.secure_delivery_lock_checkmark_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.secure_delivery_lock_loader;
            MeridianLoader meridianLoader = (MeridianLoader) ViewBindings.findChildViewById(view, i2);
            if (meridianLoader != null) {
                i2 = R.id.secure_delivery_lock_success_checkmark;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                if (frameLayout != null) {
                    return new ViewSecureDeliveryLockProgressLargeBinding(view, imageView, meridianLoader, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewSecureDeliveryLockProgressLargeBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_secure_delivery_lock_progress_large, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
