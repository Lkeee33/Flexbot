package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.shared.databinding.SubheaderBinding;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentAvdScanLicenseBinding implements ViewBinding {

    @NonNull
    public final FrameLayout avdCameraScanner;

    @NonNull
    public final FrameLayout flashLightButton;

    @NonNull
    public final SubheaderBinding fragmentAvdScanLicenseSubheader;

    @NonNull
    public final RelativeLayout fragmentScanLicenseInvalidView;

    @NonNull
    public final RelativeLayout fragmentScanLicensePartialView;

    @NonNull
    public final RelativeLayout fragmentScanLicenseSuccessView;

    @NonNull
    public final RelativeLayout fragmentScanLicenseWatermarkView;

    @NonNull
    public final ImageView invalidFeedbackIcon;

    @NonNull
    public final FrameLayout manualEntryButton;

    @NonNull
    public final ImageView overlayFlashIcon;

    @NonNull
    public final ImageView partialScanFeedbackIcon;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView scannerOverlayText;

    @NonNull
    public final ImageView successFeedbackIcon;

    @NonNull
    public final ImageView watermarkIcon;

    private FragmentAvdScanLicenseBinding(@NonNull RelativeLayout relativeLayout, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull SubheaderBinding subheaderBinding, @NonNull RelativeLayout relativeLayout2, @NonNull RelativeLayout relativeLayout3, @NonNull RelativeLayout relativeLayout4, @NonNull RelativeLayout relativeLayout5, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout3, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView, @NonNull ImageView imageView4, @NonNull ImageView imageView5) {
        this.rootView = relativeLayout;
        this.avdCameraScanner = frameLayout;
        this.flashLightButton = frameLayout2;
        this.fragmentAvdScanLicenseSubheader = subheaderBinding;
        this.fragmentScanLicenseInvalidView = relativeLayout2;
        this.fragmentScanLicensePartialView = relativeLayout3;
        this.fragmentScanLicenseSuccessView = relativeLayout4;
        this.fragmentScanLicenseWatermarkView = relativeLayout5;
        this.invalidFeedbackIcon = imageView;
        this.manualEntryButton = frameLayout3;
        this.overlayFlashIcon = imageView2;
        this.partialScanFeedbackIcon = imageView3;
        this.scannerOverlayText = textView;
        this.successFeedbackIcon = imageView4;
        this.watermarkIcon = imageView5;
    }

    @NonNull
    public static FragmentAvdScanLicenseBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.avd_camera_scanner;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            i2 = R.id.flash_light_button;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
            if (frameLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.fragment_avd_scan_license_subheader))) != null) {
                SubheaderBinding subheaderBindingBind = SubheaderBinding.bind(viewFindChildViewById);
                i2 = R.id.fragment_scan_license_invalid_view;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                if (relativeLayout != null) {
                    i2 = R.id.fragment_scan_license_partial_view;
                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                    if (relativeLayout2 != null) {
                        i2 = R.id.fragment_scan_license_success_view;
                        RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                        if (relativeLayout3 != null) {
                            i2 = R.id.fragment_scan_license_watermark_view;
                            RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                            if (relativeLayout4 != null) {
                                i2 = R.id.invalid_feedback_icon;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                                if (imageView != null) {
                                    i2 = R.id.manual_entry_button;
                                    FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                                    if (frameLayout3 != null) {
                                        i2 = R.id.overlay_flash_icon;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                                        if (imageView2 != null) {
                                            i2 = R.id.partial_scan_feedback_icon;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                                            if (imageView3 != null) {
                                                i2 = R.id.scanner_overlay_text;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                                                if (textView != null) {
                                                    i2 = R.id.success_feedback_icon;
                                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i2);
                                                    if (imageView4 != null) {
                                                        i2 = R.id.watermark_icon;
                                                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i2);
                                                        if (imageView5 != null) {
                                                            return new FragmentAvdScanLicenseBinding((RelativeLayout) view, frameLayout, frameLayout2, subheaderBindingBind, relativeLayout, relativeLayout2, relativeLayout3, relativeLayout4, imageView, frameLayout3, imageView2, imageView3, textView, imageView4, imageView5);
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
    public static FragmentAvdScanLicenseBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentAvdScanLicenseBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_avd_scan_license, viewGroup, false);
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
