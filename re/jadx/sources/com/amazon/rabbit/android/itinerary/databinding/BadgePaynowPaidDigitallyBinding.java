package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rds.pillbadge.RDSPillBadge;

/* JADX INFO: loaded from: classes6.dex */
public final class BadgePaynowPaidDigitallyBinding implements ViewBinding {

    @NonNull
    public final RDSPillBadge paynowPaidDigitallyFlag;

    @NonNull
    private final RDSPillBadge rootView;

    private BadgePaynowPaidDigitallyBinding(@NonNull RDSPillBadge rDSPillBadge, @NonNull RDSPillBadge rDSPillBadge2) {
        this.rootView = rDSPillBadge;
        this.paynowPaidDigitallyFlag = rDSPillBadge2;
    }

    @NonNull
    public static BadgePaynowPaidDigitallyBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RDSPillBadge rDSPillBadge = (RDSPillBadge) view;
        return new BadgePaynowPaidDigitallyBinding(rDSPillBadge, rDSPillBadge);
    }

    @NonNull
    public static BadgePaynowPaidDigitallyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static BadgePaynowPaidDigitallyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.badge_paynow_paid_digitally, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RDSPillBadge getRoot() {
        return this.rootView;
    }
}
