package com.amazon.rabbit.android.accesspoints.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.accesspoints.R;

/* JADX INFO: loaded from: classes27.dex */
public final class ViewScanCounterQrCodeBinding implements ViewBinding {

    @NonNull
    public final FrameLayout counterAlertFrameLayout;

    @NonNull
    public final MeridianText manualEntryInstructions;

    @NonNull
    private final View rootView;

    @NonNull
    public final FrameLayout scannerContainer;

    private ViewScanCounterQrCodeBinding(@NonNull View view, @NonNull FrameLayout frameLayout, @NonNull MeridianText meridianText, @NonNull FrameLayout frameLayout2) {
        this.rootView = view;
        this.counterAlertFrameLayout = frameLayout;
        this.manualEntryInstructions = meridianText;
        this.scannerContainer = frameLayout2;
    }

    @NonNull
    public static ViewScanCounterQrCodeBinding bind(@NonNull View view) {
        int i2 = R.id.counter_alert_frame_layout;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            i2 = R.id.manual_entry_instructions;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.scanner_container;
                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                if (frameLayout2 != null) {
                    return new ViewScanCounterQrCodeBinding(view, frameLayout, meridianText, frameLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewScanCounterQrCodeBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_scan_counter_qr_code, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
