package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class RequirementsDetailViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText collectCash;

    @NonNull
    public final MeridianText getSignature;

    @NonNull
    public final MeridianText openBoxDelivery;

    @NonNull
    public final MeridianText recipientMustBePresent;

    @NonNull
    public final MeridianText requirementsTitle;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText scanSpoo;

    @NonNull
    public final MeridianText verifyAge;

    @NonNull
    public final MeridianText verifyOtp;

    private RequirementsDetailViewBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4, @NonNull MeridianText meridianText5, @NonNull MeridianText meridianText6, @NonNull MeridianText meridianText7, @NonNull MeridianText meridianText8) {
        this.rootView = linearLayout;
        this.collectCash = meridianText;
        this.getSignature = meridianText2;
        this.openBoxDelivery = meridianText3;
        this.recipientMustBePresent = meridianText4;
        this.requirementsTitle = meridianText5;
        this.scanSpoo = meridianText6;
        this.verifyAge = meridianText7;
        this.verifyOtp = meridianText8;
    }

    @NonNull
    public static RequirementsDetailViewBinding bind(@NonNull View view) {
        int i2 = R.id.collect_cash;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.get_signature;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.open_box_delivery;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    i2 = R.id.recipient_must_be_present;
                    MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText4 != null) {
                        i2 = R.id.requirements_title;
                        MeridianText meridianText5 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText5 != null) {
                            i2 = R.id.scan_spoo;
                            MeridianText meridianText6 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText6 != null) {
                                i2 = R.id.verify_age;
                                MeridianText meridianText7 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                if (meridianText7 != null) {
                                    i2 = R.id.verify_otp;
                                    MeridianText meridianText8 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                    if (meridianText8 != null) {
                                        return new RequirementsDetailViewBinding((LinearLayout) view, meridianText, meridianText2, meridianText3, meridianText4, meridianText5, meridianText6, meridianText7, meridianText8);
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
    public static RequirementsDetailViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RequirementsDetailViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.requirements_detail_view, viewGroup, false);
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
