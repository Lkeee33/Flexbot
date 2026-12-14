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
public final class ScanlessAddressRowBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout addressDetailRelativeLayout;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final ImageView scanlessAddressRowIcon;

    @NonNull
    public final MeridianText scanlessAddressRowName;

    @NonNull
    public final MeridianText scanlessAddressRowNameAddress;

    private ScanlessAddressRowBinding(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = relativeLayout;
        this.addressDetailRelativeLayout = relativeLayout2;
        this.scanlessAddressRowIcon = imageView;
        this.scanlessAddressRowName = meridianText;
        this.scanlessAddressRowNameAddress = meridianText2;
    }

    @NonNull
    public static ScanlessAddressRowBinding bind(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i2 = R.id.scanless_address_row_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.scanless_address_row_name;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.scanless_address_row_name_address;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    return new ScanlessAddressRowBinding(relativeLayout, relativeLayout, imageView, meridianText, meridianText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ScanlessAddressRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ScanlessAddressRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.scanless_address_row, viewGroup, false);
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
