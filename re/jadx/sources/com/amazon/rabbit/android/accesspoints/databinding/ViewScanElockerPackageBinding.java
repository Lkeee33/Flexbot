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
public final class ViewScanElockerPackageBinding implements ViewBinding {

    @NonNull
    public final FrameLayout elockerScanCamera;

    @NonNull
    public final RelativeLayout elockerScanPackageStatus;

    @NonNull
    public final MeridianText elockerScanPackageStatusCompleted;

    @NonNull
    public final MeridianText elockerScanPackageStatusPending;

    @NonNull
    private final View rootView;

    private ViewScanElockerPackageBinding(@NonNull View view, @NonNull FrameLayout frameLayout, @NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = view;
        this.elockerScanCamera = frameLayout;
        this.elockerScanPackageStatus = relativeLayout;
        this.elockerScanPackageStatusCompleted = meridianText;
        this.elockerScanPackageStatusPending = meridianText2;
    }

    @NonNull
    public static ViewScanElockerPackageBinding bind(@NonNull View view) {
        int i2 = R.id.elocker_scan_camera;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            i2 = R.id.elocker_scan_package_status;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
            if (relativeLayout != null) {
                i2 = R.id.elocker_scan_package_status_completed;
                MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText != null) {
                    i2 = R.id.elocker_scan_package_status_pending;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        return new ViewScanElockerPackageBinding(view, frameLayout, relativeLayout, meridianText, meridianText2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewScanElockerPackageBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_scan_elocker_package, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
