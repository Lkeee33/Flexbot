package com.amazon.rabbit.android.communication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.communication.R;

/* JADX INFO: loaded from: classes3.dex */
public final class CustomerStopInfoLayoutBinding implements ViewBinding {

    @NonNull
    public final LinearLayout addressHolder;

    @NonNull
    public final MeridianText customerAddress;

    @NonNull
    public final MeridianText customerName;

    @NonNull
    private final LinearLayout rootView;

    private CustomerStopInfoLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.addressHolder = linearLayout2;
        this.customerAddress = meridianText;
        this.customerName = meridianText2;
    }

    @NonNull
    public static CustomerStopInfoLayoutBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.customer_address;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.customer_name;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new CustomerStopInfoLayoutBinding(linearLayout, linearLayout, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static CustomerStopInfoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CustomerStopInfoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.customer_stop_info_layout, viewGroup, false);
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
