package com.amazon.rabbit.android.unifiedpickups.databinding;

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
import com.amazon.rabbit.android.unifiedpickups.R;

/* JADX INFO: loaded from: classes12.dex */
public final class RowCustomerPickupInfoBinding implements ViewBinding {

    @NonNull
    public final ImageView packageStatusImage;

    @NonNull
    public final MeridianText packageStatusText;

    @NonNull
    private final LinearLayout rootView;

    private RowCustomerPickupInfoBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.packageStatusImage = imageView;
        this.packageStatusText = meridianText;
    }

    @NonNull
    public static RowCustomerPickupInfoBinding bind(@NonNull View view) {
        int i2 = R.id.package_status_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.package_status_text;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                return new RowCustomerPickupInfoBinding((LinearLayout) view, imageView, meridianText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowCustomerPickupInfoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowCustomerPickupInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_customer_pickup_info, viewGroup, false);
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
