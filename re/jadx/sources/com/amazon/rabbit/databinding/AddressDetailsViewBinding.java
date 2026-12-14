package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class AddressDetailsViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText addressDetailAddressLarge;

    @NonNull
    public final MeridianText addressDetailAddressSmall;

    @NonNull
    public final MeridianText addressDetailAttendedInfo;

    @NonNull
    public final ImageView addressDetailIcon;

    @NonNull
    public final MeridianText addressDetailName;

    @NonNull
    public final MeridianText addressDetailOrderIdInfo;

    @NonNull
    public final RelativeLayout addressDetailRelativeLayout;

    @NonNull
    public final MeridianText addressDetailTimeText;

    @NonNull
    public final MeridianText numberOfDeliveries;

    @NonNull
    private final RelativeLayout rootView;

    private AddressDetailsViewBinding(@NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull ImageView imageView, @NonNull MeridianText meridianText4, @NonNull MeridianText meridianText5, @NonNull RelativeLayout relativeLayout2, @NonNull MeridianText meridianText6, @NonNull MeridianText meridianText7) {
        this.rootView = relativeLayout;
        this.addressDetailAddressLarge = meridianText;
        this.addressDetailAddressSmall = meridianText2;
        this.addressDetailAttendedInfo = meridianText3;
        this.addressDetailIcon = imageView;
        this.addressDetailName = meridianText4;
        this.addressDetailOrderIdInfo = meridianText5;
        this.addressDetailRelativeLayout = relativeLayout2;
        this.addressDetailTimeText = meridianText6;
        this.numberOfDeliveries = meridianText7;
    }

    @NonNull
    public static AddressDetailsViewBinding bind(@NonNull View view) {
        int i2 = R.id.address_detail_address_large;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.address_detail_address_small;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.address_detail_attended_info;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    i2 = R.id.address_detail_icon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null) {
                        i2 = R.id.address_detail_name;
                        MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText4 != null) {
                            i2 = R.id.address_detail_order_id_info;
                            MeridianText meridianText5 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText5 != null) {
                                RelativeLayout relativeLayout = (RelativeLayout) view;
                                i2 = R.id.address_detail_time_text;
                                MeridianText meridianText6 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                if (meridianText6 != null) {
                                    i2 = R.id.number_of_deliveries;
                                    MeridianText meridianText7 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                    if (meridianText7 != null) {
                                        return new AddressDetailsViewBinding(relativeLayout, meridianText, meridianText2, meridianText3, imageView, meridianText4, meridianText5, relativeLayout, meridianText6, meridianText7);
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
    public static AddressDetailsViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AddressDetailsViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.address_details_view, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
