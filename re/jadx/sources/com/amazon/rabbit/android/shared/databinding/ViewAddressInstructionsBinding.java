package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewAddressInstructionsBinding implements ViewBinding {

    @NonNull
    public final MeridianText addressDetailsAddress;

    @NonNull
    public final MeridianText addressDetailsAddressInfo;

    @NonNull
    public final MeridianText addressDetailsHeader;

    @NonNull
    public final ImageView addressDetailsImage;

    @NonNull
    public final MeridianText addressDetailsLocationNotes;

    @NonNull
    private final View rootView;

    private ViewAddressInstructionsBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull ImageView imageView, @NonNull MeridianText meridianText4) {
        this.rootView = view;
        this.addressDetailsAddress = meridianText;
        this.addressDetailsAddressInfo = meridianText2;
        this.addressDetailsHeader = meridianText3;
        this.addressDetailsImage = imageView;
        this.addressDetailsLocationNotes = meridianText4;
    }

    @NonNull
    public static ViewAddressInstructionsBinding bind(@NonNull View view) {
        int i2 = R.id.address_details_address;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.address_details_address_info;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.address_details_header;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    i2 = R.id.address_details_image;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null) {
                        i2 = R.id.address_details_location_notes;
                        MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText4 != null) {
                            return new ViewAddressInstructionsBinding(view, meridianText, meridianText2, meridianText3, imageView, meridianText4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewAddressInstructionsBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_address_instructions, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
