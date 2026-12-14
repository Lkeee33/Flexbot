package com.amazon.rabbit.doorstepservices.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.doorstepservices.R;

/* JADX INFO: loaded from: classes15.dex */
public final class ViewCashOnDeliveryInfoBinding implements ViewBinding {

    @NonNull
    public final MeridianText cashOnDeliveryInfoDetailsCardAmount;

    @NonNull
    public final MeridianText cashOnDeliveryInfoDetailsCashAmount;

    @NonNull
    public final MeridianText cashOnDeliveryInfoDetailsCashChange;

    @NonNull
    public final MeridianText cashOnDeliveryInfoDetailsSvaChange;

    @NonNull
    public final MeridianText cashOnDeliveryInfoDetailsTransactionId;

    @NonNull
    public final MeridianText cashOnDeliveryInfoTitle;

    @NonNull
    private final View rootView;

    private ViewCashOnDeliveryInfoBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4, @NonNull MeridianText meridianText5, @NonNull MeridianText meridianText6) {
        this.rootView = view;
        this.cashOnDeliveryInfoDetailsCardAmount = meridianText;
        this.cashOnDeliveryInfoDetailsCashAmount = meridianText2;
        this.cashOnDeliveryInfoDetailsCashChange = meridianText3;
        this.cashOnDeliveryInfoDetailsSvaChange = meridianText4;
        this.cashOnDeliveryInfoDetailsTransactionId = meridianText5;
        this.cashOnDeliveryInfoTitle = meridianText6;
    }

    @NonNull
    public static ViewCashOnDeliveryInfoBinding bind(@NonNull View view) {
        int i2 = R.id.cash_on_delivery_info_details_card_amount;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.cash_on_delivery_info_details_cash_amount;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.cash_on_delivery_info_details_cash_change;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    i2 = R.id.cash_on_delivery_info_details_sva_change;
                    MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText4 != null) {
                        i2 = R.id.cash_on_delivery_info_details_transaction_id;
                        MeridianText meridianText5 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText5 != null) {
                            i2 = R.id.cash_on_delivery_info_title;
                            MeridianText meridianText6 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText6 != null) {
                                return new ViewCashOnDeliveryInfoBinding(view, meridianText, meridianText2, meridianText3, meridianText4, meridianText5, meridianText6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewCashOnDeliveryInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_cash_on_delivery_info, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
