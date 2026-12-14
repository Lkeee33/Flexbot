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
public final class ViewAddressDetailsViewBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final MeridianText viewAddressDetailsAddressLines;

    @NonNull
    public final MeridianText viewAddressDetailsCityStateZip;

    @NonNull
    public final MeridianText viewAddressDetailsName;

    private ViewAddressDetailsViewBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3) {
        this.rootView = view;
        this.viewAddressDetailsAddressLines = meridianText;
        this.viewAddressDetailsCityStateZip = meridianText2;
        this.viewAddressDetailsName = meridianText3;
    }

    @NonNull
    public static ViewAddressDetailsViewBinding bind(@NonNull View view) {
        int i2 = R.id.view_address_details_address_lines;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.view_address_details_city_state_zip;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.view_address_details_name;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    return new ViewAddressDetailsViewBinding(view, meridianText, meridianText2, meridianText3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewAddressDetailsViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_address_details_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
