package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.meridian.toggle.MeridianToggle;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class IoAvailableNowHeaderBinding implements ViewBinding {

    @NonNull
    public final MeridianText availableNow;

    @NonNull
    public final MeridianToggle ioAvailableSwitch;

    @NonNull
    public final MeridianText ioLearnMore;

    @NonNull
    public final MeridianText nearbyOffers;

    @NonNull
    private final RelativeLayout rootView;

    private IoAvailableNowHeaderBinding(@NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText, @NonNull MeridianToggle meridianToggle, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3) {
        this.rootView = relativeLayout;
        this.availableNow = meridianText;
        this.ioAvailableSwitch = meridianToggle;
        this.ioLearnMore = meridianText2;
        this.nearbyOffers = meridianText3;
    }

    @NonNull
    public static IoAvailableNowHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.available_now;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.io_available_switch;
            MeridianToggle meridianToggle = (MeridianToggle) ViewBindings.findChildViewById(view, i2);
            if (meridianToggle != null) {
                i2 = R.id.io_learn_more;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    i2 = R.id.nearby_offers;
                    MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText3 != null) {
                        return new IoAvailableNowHeaderBinding((RelativeLayout) view, meridianText, meridianToggle, meridianText2, meridianText3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static IoAvailableNowHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IoAvailableNowHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.io_available_now_header, viewGroup, false);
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
