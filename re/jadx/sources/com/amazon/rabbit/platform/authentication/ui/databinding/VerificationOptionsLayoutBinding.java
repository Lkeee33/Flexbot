package com.amazon.rabbit.platform.authentication.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.card.MeridianCard;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.platform.authentication.ui.R;

/* JADX INFO: loaded from: classes16.dex */
public final class VerificationOptionsLayoutBinding implements ViewBinding {

    @NonNull
    public final LinearLayout accountVerificationNoticeView;

    @NonNull
    public final MeridianCard emailVerificationOptionCard;

    @NonNull
    public final MeridianText emailVerificationOptionHint;

    @NonNull
    public final MeridianCard phoneVerificationOptionCard;

    @NonNull
    public final MeridianText phoneVerificationOptionHint;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianCard securityQuestionVerificationOptionCard;

    private VerificationOptionsLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull MeridianCard meridianCard, @NonNull MeridianText meridianText, @NonNull MeridianCard meridianCard2, @NonNull MeridianText meridianText2, @NonNull MeridianCard meridianCard3) {
        this.rootView = linearLayout;
        this.accountVerificationNoticeView = linearLayout2;
        this.emailVerificationOptionCard = meridianCard;
        this.emailVerificationOptionHint = meridianText;
        this.phoneVerificationOptionCard = meridianCard2;
        this.phoneVerificationOptionHint = meridianText2;
        this.securityQuestionVerificationOptionCard = meridianCard3;
    }

    @NonNull
    public static VerificationOptionsLayoutBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.email_verification_option_card;
        MeridianCard meridianCard = (MeridianCard) ViewBindings.findChildViewById(view, i2);
        if (meridianCard != null) {
            i2 = R.id.email_verification_option_hint;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.phone_verification_option_card;
                MeridianCard meridianCard2 = (MeridianCard) ViewBindings.findChildViewById(view, i2);
                if (meridianCard2 != null) {
                    i2 = R.id.phone_verification_option_hint;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        i2 = R.id.security_question_verification_option_card;
                        MeridianCard meridianCard3 = (MeridianCard) ViewBindings.findChildViewById(view, i2);
                        if (meridianCard3 != null) {
                            return new VerificationOptionsLayoutBinding(linearLayout, linearLayout, meridianCard, meridianText, meridianCard2, meridianText2, meridianCard3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static VerificationOptionsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static VerificationOptionsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.verification_options_layout, viewGroup, false);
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
