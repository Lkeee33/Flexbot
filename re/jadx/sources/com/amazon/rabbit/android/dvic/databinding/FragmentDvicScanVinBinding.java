package com.amazon.rabbit.android.dvic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.dvic.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentDvicScanVinBinding implements ViewBinding {

    @NonNull
    public final FrameLayout alertArea;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final FrameLayout scanCameraFramelayout;

    @NonNull
    public final TextView scanVinCodeText;

    @NonNull
    public final RelativeLayout scanVinLayout;

    private FragmentDvicScanVinBinding(@NonNull RelativeLayout relativeLayout, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.alertArea = frameLayout;
        this.scanCameraFramelayout = frameLayout2;
        this.scanVinCodeText = textView;
        this.scanVinLayout = relativeLayout2;
    }

    @NonNull
    public static FragmentDvicScanVinBinding bind(@NonNull View view) {
        int i2 = R.id.alert_area;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            i2 = R.id.scan_camera_framelayout;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
            if (frameLayout2 != null) {
                i2 = R.id.scan_vin_code_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) view;
                    return new FragmentDvicScanVinBinding(relativeLayout, frameLayout, frameLayout2, textView, relativeLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentDvicScanVinBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentDvicScanVinBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_dvic_scan_vin, viewGroup, false);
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
