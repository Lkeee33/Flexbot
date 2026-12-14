package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.R;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewExchangeDeliverySummaryBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final MeridianText summaryDeliveredRecipient;

    @NonNull
    public final MeridianText summaryReasonHeader;

    private ViewExchangeDeliverySummaryBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = view;
        this.summaryDeliveredRecipient = meridianText;
        this.summaryReasonHeader = meridianText2;
    }

    @NonNull
    public static ViewExchangeDeliverySummaryBinding bind(@NonNull View view) {
        int i2 = R.id.summary_delivered_recipient;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.summary_reason_header;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new ViewExchangeDeliverySummaryBinding(view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewExchangeDeliverySummaryBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_exchange_delivery_summary, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
