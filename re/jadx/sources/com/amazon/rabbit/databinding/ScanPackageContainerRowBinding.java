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
public final class ScanPackageContainerRowBinding implements ViewBinding {

    @NonNull
    public final ImageView packageContainerIcon;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText rvpSuppressed;

    @NonNull
    public final LinearLayout scanPackageContainerLayout;

    @NonNull
    public final TextView scanRowBoxAttributes;

    @NonNull
    public final ImageView scanRowChevron;

    @NonNull
    public final ImageView scanRowHandleWithCareIcon;

    @NonNull
    public final TextView scanRowLocation;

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

    @NonNull
    public final MeridianText scanRowTertiaryIdLabel;

    @NonNull
    public final LinearLayout scanRowTertiaryIdLayout;

    @NonNull
    public final MeridianText scanRowTertiaryIdText;

    private ScanPackageContainerRowBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView2, @NonNull MeridianText meridianText2, @NonNull LinearLayout linearLayout3, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4, @NonNull LinearLayout linearLayout4, @NonNull MeridianText meridianText5, @NonNull MeridianText meridianText6, @NonNull LinearLayout linearLayout5, @NonNull MeridianText meridianText7) {
        this.rootView = linearLayout;
        this.packageContainerIcon = imageView;
        this.rvpSuppressed = meridianText;
        this.scanPackageContainerLayout = linearLayout2;
        this.scanRowBoxAttributes = textView;
        this.scanRowChevron = imageView2;
        this.scanRowHandleWithCareIcon = imageView3;
        this.scanRowLocation = textView2;
        this.scanRowPrimaryIdLabel = meridianText2;
        this.scanRowPrimaryIdLayout = linearLayout3;
        this.scanRowPrimaryIdText = meridianText3;
        this.scanRowSecondaryIdLabel = meridianText4;
        this.scanRowSecondaryIdLayout = linearLayout4;
        this.scanRowSecondaryIdText = meridianText5;
        this.scanRowTertiaryIdLabel = meridianText6;
        this.scanRowTertiaryIdLayout = linearLayout5;
        this.scanRowTertiaryIdText = meridianText7;
    }

    @NonNull
    public static ScanPackageContainerRowBinding bind(@NonNull View view) {
        int i2 = R.id.package_container_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.rvp_suppressed;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i2 = R.id.scan_row_box_attributes;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    i2 = R.id.scan_row_chevron;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView2 != null) {
                        i2 = R.id.scan_row_handle_with_care_icon;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                        if (imageView3 != null) {
                            i2 = R.id.scan_row_location;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView2 != null) {
                                i2 = R.id.scan_row_primary_id_label;
                                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                if (meridianText2 != null) {
                                    i2 = R.id.scan_row_primary_id_layout;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                    if (linearLayout2 != null) {
                                        i2 = R.id.scan_row_primary_id_text;
                                        MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                        if (meridianText3 != null) {
                                            i2 = R.id.scan_row_secondary_id_label;
                                            MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                            if (meridianText4 != null) {
                                                i2 = R.id.scan_row_secondary_id_layout;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                                if (linearLayout3 != null) {
                                                    i2 = R.id.scan_row_secondary_id_text;
                                                    MeridianText meridianText5 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                    if (meridianText5 != null) {
                                                        i2 = R.id.scan_row_tertiary_id_label;
                                                        MeridianText meridianText6 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                        if (meridianText6 != null) {
                                                            i2 = R.id.scan_row_tertiary_id_layout;
                                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                                            if (linearLayout4 != null) {
                                                                i2 = R.id.scan_row_tertiary_id_text;
                                                                MeridianText meridianText7 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                if (meridianText7 != null) {
                                                                    return new ScanPackageContainerRowBinding(linearLayout, imageView, meridianText, linearLayout, textView, imageView2, imageView3, textView2, meridianText2, linearLayout2, meridianText3, meridianText4, linearLayout3, meridianText5, meridianText6, linearLayout4, meridianText7);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
    public static ScanPackageContainerRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ScanPackageContainerRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_package_container_row, viewGroup, false);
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
