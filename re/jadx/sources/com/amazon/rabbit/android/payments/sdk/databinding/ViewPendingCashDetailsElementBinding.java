package com.amazon.rabbit.android.payments.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.payments.sdk.R;

/* JADX INFO: loaded from: classes9.dex */
public final class ViewPendingCashDetailsElementBinding implements ViewBinding {

    @NonNull
    public final MeridianText collectedText;

    @NonNull
    public final MeridianText dateText;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText submittedText;

    private ViewPendingCashDetailsElementBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3) {
        this.rootView = linearLayout;
        this.collectedText = meridianText;
        this.dateText = meridianText2;
        this.submittedText = meridianText3;
    }

    @NonNull
    public static ViewPendingCashDetailsElementBinding bind(@NonNull View view) {
        int i2 = R.id.collected_text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.date_text;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.submitted_text;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    return new ViewPendingCashDetailsElementBinding((LinearLayout) view, meridianText, meridianText2, meridianText3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewPendingCashDetailsElementBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewPendingCashDetailsElementBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_pending_cash_details_element, viewGroup, false);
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
