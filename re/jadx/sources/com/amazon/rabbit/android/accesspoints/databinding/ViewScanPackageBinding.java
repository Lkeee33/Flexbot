package com.amazon.rabbit.android.accesspoints.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.accesspoints.R;

/* JADX INFO: loaded from: classes27.dex */
public final class ViewScanPackageBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final FrameLayout scanPackageCamera;

    @NonNull
    public final RelativeLayout scanPackageStatus;

    @NonNull
    public final MeridianText scanPackageStatusCompleted;

    @NonNull
    public final MeridianText scanPackageStatusPending;

    private ViewScanPackageBinding(@NonNull View view, @NonNull FrameLayout frameLayout, @NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = view;
        this.scanPackageCamera = frameLayout;
        this.scanPackageStatus = relativeLayout;
        this.scanPackageStatusCompleted = meridianText;
        this.scanPackageStatusPending = meridianText2;
    }

    @NonNull
    public static ViewScanPackageBinding bind(@NonNull View view) {
        int i2 = R.id.scan_package_camera;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            i2 = R.id.scan_package_status;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
            if (relativeLayout != null) {
                i2 = R.id.scan_package_status_completed;
                MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText != null) {
                    i2 = R.id.scan_package_status_pending;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        return new ViewScanPackageBinding(view, frameLayout, relativeLayout, meridianText, meridianText2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewScanPackageBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_scan_package, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
