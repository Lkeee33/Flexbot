package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class SubstopAddressDetailsViewBinding implements ViewBinding {

    @NonNull
    public final TextView addressDetailAddressSmall;

    @NonNull
    public final TextView addressDetailAttempted;

    @NonNull
    public final TextView addressDetailCustomerName;

    @NonNull
    public final TextView addressDetailSubtitle1;

    @NonNull
    public final TextView addressDetailSubtitle2;

    @NonNull
    private final View rootView;

    @NonNull
    public final ImageView scanSubstop;

    private SubstopAddressDetailsViewBinding(@NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull ImageView imageView) {
        this.rootView = view;
        this.addressDetailAddressSmall = textView;
        this.addressDetailAttempted = textView2;
        this.addressDetailCustomerName = textView3;
        this.addressDetailSubtitle1 = textView4;
        this.addressDetailSubtitle2 = textView5;
        this.scanSubstop = imageView;
    }

    @NonNull
    public static SubstopAddressDetailsViewBinding bind(@NonNull View view) {
        int i2 = R.id.address_detail_address_small;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.address_detail_attempted;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView2 != null) {
                i2 = R.id.address_detail_customer_name;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView3 != null) {
                    i2 = R.id.address_detail_subtitle1;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView4 != null) {
                        i2 = R.id.address_detail_subtitle2;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView5 != null) {
                            i2 = R.id.scan_substop;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                            if (imageView != null) {
                                return new SubstopAddressDetailsViewBinding(view, textView, textView2, textView3, textView4, textView5, imageView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static SubstopAddressDetailsViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.substop_address_details_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
