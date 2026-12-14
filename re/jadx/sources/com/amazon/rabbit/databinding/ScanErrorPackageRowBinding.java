package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ScanErrorPackageRowBinding implements ViewBinding {

    @NonNull
    public final ImageView packageContainerIcon;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final LinearLayout scanPackageContainerLayout;

    @NonNull
    public final TextView scanRowBoxAttributes;

    @NonNull
    public final MeridianText scanRowPrimaryIdLabel;

    @NonNull
    public final LinearLayout scanRowPrimaryIdLayout;

    @NonNull
    public final MeridianText scanRowPrimaryIdText;

    @NonNull
    public final MeridianText scanRowSecondaryIdLabel;

    @NonNull
    public final LinearLayout scanRowSecondaryIdLayout;

    @NonNull
    public final MeridianText scanRowSecondaryIdText;

    private ScanErrorPackageRowBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull MeridianText meridianText, @NonNull LinearLayout linearLayout3, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull LinearLayout linearLayout4, @NonNull MeridianText meridianText4) {
        this.rootView = linearLayout;
        this.packageContainerIcon = imageView;
        this.scanPackageContainerLayout = linearLayout2;
        this.scanRowBoxAttributes = textView;
        this.scanRowPrimaryIdLabel = meridianText;
        this.scanRowPrimaryIdLayout = linearLayout3;
        this.scanRowPrimaryIdText = meridianText2;
        this.scanRowSecondaryIdLabel = meridianText3;
        this.scanRowSecondaryIdLayout = linearLayout4;
        this.scanRowSecondaryIdText = meridianText4;
    }

    @NonNull
    public static ScanErrorPackageRowBinding bind(@NonNull View view) {
        int i2 = R.id.package_container_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i2 = R.id.scan_row_box_attributes;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.scan_row_primary_id_label;
                MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText != null) {
                    i2 = R.id.scan_row_primary_id_layout;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                    if (linearLayout2 != null) {
                        i2 = R.id.scan_row_primary_id_text;
                        MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText2 != null) {
                            i2 = R.id.scan_row_secondary_id_label;
                            MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText3 != null) {
                                i2 = R.id.scan_row_secondary_id_layout;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                if (linearLayout3 != null) {
                                    i2 = R.id.scan_row_secondary_id_text;
                                    MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                    if (meridianText4 != null) {
                                        return new ScanErrorPackageRowBinding(linearLayout, imageView, linearLayout, textView, meridianText, linearLayout2, meridianText2, meridianText3, linearLayout3, meridianText4);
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
    public static ScanErrorPackageRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ScanErrorPackageRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_error_package_row, viewGroup, false);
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
