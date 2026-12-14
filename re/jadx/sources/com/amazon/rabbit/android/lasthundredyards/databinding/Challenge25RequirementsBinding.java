package com.amazon.rabbit.android.lasthundredyards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.lasthundredyards.R;

/* JADX INFO: loaded from: classes7.dex */
public final class Challenge25RequirementsBinding implements ViewBinding {

    @NonNull
    public final TextView avdAgreementBladedProduct;

    @NonNull
    public final TextView avdAgreementMinAgeText;

    @NonNull
    public final TextView avdAgreementRecipientIntoxicated;

    @NonNull
    public final TextView avdAgreementVerifyIdUnder25;

    @NonNull
    public final TextView avdAgreementVerifyRecipientBirthYear;

    @NonNull
    public final TextView avdAgreementVerifySameAddress;

    @NonNull
    private final LinearLayout rootView;

    private Challenge25RequirementsBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.rootView = linearLayout;
        this.avdAgreementBladedProduct = textView;
        this.avdAgreementMinAgeText = textView2;
        this.avdAgreementRecipientIntoxicated = textView3;
        this.avdAgreementVerifyIdUnder25 = textView4;
        this.avdAgreementVerifyRecipientBirthYear = textView5;
        this.avdAgreementVerifySameAddress = textView6;
    }

    @NonNull
    public static Challenge25RequirementsBinding bind(@NonNull View view) {
        int i2 = R.id.avd_agreement_bladed_product;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.avd_agreement_min_age_text;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView2 != null) {
                i2 = R.id.avd_agreement_recipient_intoxicated;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView3 != null) {
                    i2 = R.id.avd_agreement_verify_id_under_25;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView4 != null) {
                        i2 = R.id.avd_agreement_verify_recipient_birth_year;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView5 != null) {
                            i2 = R.id.avd_agreement_verify_same_address;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView6 != null) {
                                return new Challenge25RequirementsBinding((LinearLayout) view, textView, textView2, textView3, textView4, textView5, textView6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static Challenge25RequirementsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Challenge25RequirementsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.challenge_25_requirements, viewGroup, false);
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
