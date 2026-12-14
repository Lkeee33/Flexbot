package com.amazon.rabbit.android.communication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.communication.R;

/* JADX INFO: loaded from: classes3.dex */
public final class CustomerStopInfoLoadingLayoutBinding implements ViewBinding {

    @NonNull
    public final LinearLayout addressHolder;

    @NonNull
    private final LinearLayout rootView;

    private CustomerStopInfoLoadingLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.addressHolder = linearLayout2;
    }

    @NonNull
    public static CustomerStopInfoLoadingLayoutBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new CustomerStopInfoLoadingLayoutBinding(linearLayout, linearLayout);
    }

    @NonNull
    public static CustomerStopInfoLoadingLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CustomerStopInfoLoadingLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.customer_stop_info_loading_layout, viewGroup, false);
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
