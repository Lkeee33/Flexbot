package com.amazon.rabbit.android.payments.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.payments.sdk.R;

/* JADX INFO: loaded from: classes9.dex */
public final class CashOnDeliveryPaymentViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText cashOnDeliveryPaymentAmount;

    @NonNull
    public final MeridianText cashOnDeliveryPaymentTotal;

    @NonNull
    private final View rootView;

    private CashOnDeliveryPaymentViewBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = view;
        this.cashOnDeliveryPaymentAmount = meridianText;
        this.cashOnDeliveryPaymentTotal = meridianText2;
    }

    @NonNull
    public static CashOnDeliveryPaymentViewBinding bind(@NonNull View view) {
        int i2 = R.id.cash_on_delivery_payment_amount;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.cash_on_delivery_payment_total;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new CashOnDeliveryPaymentViewBinding(view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static CashOnDeliveryPaymentViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.cash_on_delivery_payment_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
