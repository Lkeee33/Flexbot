package com.amazon.rabbit.android.forwardnode.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.forwardnode.R;
import com.amazon.rds.footer.RDSFooter;

/* JADX INFO: loaded from: classes5.dex */
public final class ViewScanRouteQrCodeBinding implements ViewBinding {

    @NonNull
    public final MeridianText footerButtonText;

    @NonNull
    public final RDSFooter footerContainer;

    @NonNull
    public final MeridianText footerLabel;

    @NonNull
    public final MeridianText manualEntryInstructions;

    @NonNull
    private final View rootView;

    @NonNull
    public final FrameLayout scanAlertFrameLayout;

    @NonNull
    public final FrameLayout scannerContainer;

    private ViewScanRouteQrCodeBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull RDSFooter rDSFooter, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.rootView = view;
        this.footerButtonText = meridianText;
        this.footerContainer = rDSFooter;
        this.footerLabel = meridianText2;
        this.manualEntryInstructions = meridianText3;
        this.scanAlertFrameLayout = frameLayout;
        this.scannerContainer = frameLayout2;
    }

    @NonNull
    public static ViewScanRouteQrCodeBinding bind(@NonNull View view) {
        int i2 = R.id.footer_button_text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.footer_container;
            RDSFooter rDSFooter = (RDSFooter) ViewBindings.findChildViewById(view, i2);
            if (rDSFooter != null) {
                i2 = R.id.footer_label;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    i2 = R.id.manual_entry_instructions;
                    MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText3 != null) {
                        i2 = R.id.scan_alert_frame_layout;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                        if (frameLayout != null) {
                            i2 = R.id.scanner_container;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                            if (frameLayout2 != null) {
                                return new ViewScanRouteQrCodeBinding(view, meridianText, rDSFooter, meridianText2, meridianText3, frameLayout, frameLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewScanRouteQrCodeBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_scan_route_qr_code, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
