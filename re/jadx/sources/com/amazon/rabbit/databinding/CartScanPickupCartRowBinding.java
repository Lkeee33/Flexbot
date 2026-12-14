package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class CartScanPickupCartRowBinding implements ViewBinding {

    @NonNull
    public final MeridianText cartScanPickupCartRowCartNameText;

    @NonNull
    public final MeridianText cartScanPickupCartRowLocationText;

    @NonNull
    public final ImageView packageContainerIcon;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageView scanRowChevron;

    private CartScanPickupCartRowBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.rootView = linearLayout;
        this.cartScanPickupCartRowCartNameText = meridianText;
        this.cartScanPickupCartRowLocationText = meridianText2;
        this.packageContainerIcon = imageView;
        this.scanRowChevron = imageView2;
    }

    @NonNull
    public static CartScanPickupCartRowBinding bind(@NonNull View view) {
        int i2 = R.id.cart_scan_pickup_cart_row_cart_name_text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.cart_scan_pickup_cart_row_location_text;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.package_container_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    i2 = R.id.scan_row_chevron;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView2 != null) {
                        return new CartScanPickupCartRowBinding((LinearLayout) view, meridianText, meridianText2, imageView, imageView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static CartScanPickupCartRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CartScanPickupCartRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.cart_scan_pickup_cart_row, viewGroup, false);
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
