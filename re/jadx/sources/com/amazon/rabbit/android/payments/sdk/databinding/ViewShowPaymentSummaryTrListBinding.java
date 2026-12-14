package com.amazon.rabbit.android.payments.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.payments.sdk.R;

/* JADX INFO: loaded from: classes9.dex */
public final class ViewShowPaymentSummaryTrListBinding implements ViewBinding {

    @NonNull
    public final MeridianText paymentSummaryTrId;

    @NonNull
    private final MeridianText rootView;

    private ViewShowPaymentSummaryTrListBinding(@NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = meridianText;
        this.paymentSummaryTrId = meridianText2;
    }

    @NonNull
    public static ViewShowPaymentSummaryTrListBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianText meridianText = (MeridianText) view;
        return new ViewShowPaymentSummaryTrListBinding(meridianText, meridianText);
    }

    @NonNull
    public static ViewShowPaymentSummaryTrListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewShowPaymentSummaryTrListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_show_payment_summary_tr_list, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianText getRoot() {
        return this.rootView;
    }
}
