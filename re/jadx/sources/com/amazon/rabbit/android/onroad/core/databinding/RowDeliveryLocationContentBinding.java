package com.amazon.rabbit.android.onroad.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.core.R;

/* JADX INFO: loaded from: classes8.dex */
public final class RowDeliveryLocationContentBinding implements ViewBinding {

    @NonNull
    public final MeridianText deliveryLocationType;

    @NonNull
    private final View rootView;

    private RowDeliveryLocationContentBinding(@NonNull View view, @NonNull MeridianText meridianText) {
        this.rootView = view;
        this.deliveryLocationType = meridianText;
    }

    @NonNull
    public static RowDeliveryLocationContentBinding bind(@NonNull View view) {
        int i2 = R.id.delivery_location_type;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new RowDeliveryLocationContentBinding(view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowDeliveryLocationContentBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.row_delivery_location_content, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
