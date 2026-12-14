package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.Viewfinder;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentScanLicenseBinding implements ViewBinding {

    @NonNull
    public final Button fragmentScanIdManualButton;

    @NonNull
    public final FrameLayout fragmentScanLicenseCaptureFragment;

    @NonNull
    public final ImageView fragmentScanLicenseInvalidView;

    @NonNull
    public final ImageView fragmentScanLicenseSuccessView;

    @NonNull
    public final Viewfinder fragmentScanLicenseViewfinder;

    @NonNull
    private final FrameLayout rootView;

    private FragmentScanLicenseBinding(@NonNull FrameLayout frameLayout, @NonNull Button button, @NonNull FrameLayout frameLayout2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull Viewfinder viewfinder) {
        this.rootView = frameLayout;
        this.fragmentScanIdManualButton = button;
        this.fragmentScanLicenseCaptureFragment = frameLayout2;
        this.fragmentScanLicenseInvalidView = imageView;
        this.fragmentScanLicenseSuccessView = imageView2;
        this.fragmentScanLicenseViewfinder = viewfinder;
    }

    @NonNull
    public static FragmentScanLicenseBinding bind(@NonNull View view) {
        int i2 = R.id.fragment_scan_id_manual_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            i2 = R.id.fragment_scan_license_capture_fragment;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
            if (frameLayout != null) {
                i2 = R.id.fragment_scan_license_invalid_view;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    i2 = R.id.fragment_scan_license_success_view;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView2 != null) {
                        i2 = R.id.fragment_scan_license_viewfinder;
                        Viewfinder viewfinder = (Viewfinder) ViewBindings.findChildViewById(view, i2);
                        if (viewfinder != null) {
                            return new FragmentScanLicenseBinding((FrameLayout) view, button, frameLayout, imageView, imageView2, viewfinder);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentScanLicenseBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentScanLicenseBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_scan_license, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
