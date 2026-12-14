package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.R;
import com.amazon.rds.footer.RDSFooter;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewWayfindingScanBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final RDSFooter wayfindingScanButtonFooter;

    @NonNull
    public final MeridianButton wayfindingScanContinueButton;

    @NonNull
    public final FrameLayout wayfindingScanStopDetail;

    @NonNull
    public final FrameLayout wayfindingScanner;

    private ViewWayfindingScanBinding(@NonNull View view, @NonNull RDSFooter rDSFooter, @NonNull MeridianButton meridianButton, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.rootView = view;
        this.wayfindingScanButtonFooter = rDSFooter;
        this.wayfindingScanContinueButton = meridianButton;
        this.wayfindingScanStopDetail = frameLayout;
        this.wayfindingScanner = frameLayout2;
    }

    @NonNull
    public static ViewWayfindingScanBinding bind(@NonNull View view) {
        int i2 = R.id.wayfinding_scan_button_footer;
        RDSFooter rDSFooter = (RDSFooter) ViewBindings.findChildViewById(view, i2);
        if (rDSFooter != null) {
            i2 = R.id.wayfinding_scan_continue_button;
            MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
            if (meridianButton != null) {
                i2 = R.id.wayfinding_scan_stop_detail;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                if (frameLayout != null) {
                    i2 = R.id.wayfinding_scanner;
                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                    if (frameLayout2 != null) {
                        return new ViewWayfindingScanBinding(view, rDSFooter, meridianButton, frameLayout, frameLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewWayfindingScanBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_wayfinding_scan, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
