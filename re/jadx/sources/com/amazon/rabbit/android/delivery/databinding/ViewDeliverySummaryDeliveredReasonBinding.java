package com.amazon.rabbit.android.delivery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.delivery.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewDeliverySummaryDeliveredReasonBinding implements ViewBinding {

    @NonNull
    public final MeridianText deliverySummaryDeliveredTo;

    @NonNull
    public final MeridianText deliverySummaryReasonCode;

    @NonNull
    private final View rootView;

    private ViewDeliverySummaryDeliveredReasonBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = view;
        this.deliverySummaryDeliveredTo = meridianText;
        this.deliverySummaryReasonCode = meridianText2;
    }

    @NonNull
    public static ViewDeliverySummaryDeliveredReasonBinding bind(@NonNull View view) {
        int i2 = R.id.delivery_summary_delivered_to;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.delivery_summary_reason_code;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new ViewDeliverySummaryDeliveredReasonBinding(view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewDeliverySummaryDeliveredReasonBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_delivery_summary_delivered_reason, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
