package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.R;

/* JADX INFO: loaded from: classes8.dex */
public final class CubeAlertViewOutsideScanningBinding implements ViewBinding {

    @NonNull
    public final MeridianText alertInstructionsReturnStation;

    @NonNull
    public final MeridianText alertInstructionsSwipeCancel;

    @NonNull
    public final MeridianText alertTitle;

    @NonNull
    public final ImageView confirmationClose;

    @NonNull
    private final LinearLayout rootView;

    private CubeAlertViewOutsideScanningBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull ImageView imageView) {
        this.rootView = linearLayout;
        this.alertInstructionsReturnStation = meridianText;
        this.alertInstructionsSwipeCancel = meridianText2;
        this.alertTitle = meridianText3;
        this.confirmationClose = imageView;
    }

    @NonNull
    public static CubeAlertViewOutsideScanningBinding bind(@NonNull View view) {
        int i2 = R.id.alert_instructions_return_station;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.alert_instructions_swipe_cancel;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.alert_title;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    i2 = R.id.confirmation_close;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null) {
                        return new CubeAlertViewOutsideScanningBinding((LinearLayout) view, meridianText, meridianText2, meridianText3, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static CubeAlertViewOutsideScanningBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CubeAlertViewOutsideScanningBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.cube_alert_view_outside_scanning, viewGroup, false);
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
