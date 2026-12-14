package com.amazon.rabbit.doorstepservices.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.doorstepservices.R;

/* JADX INFO: loaded from: classes15.dex */
public final class ExchangeVerifyInstructionRowBinding implements ViewBinding {

    @NonNull
    public final MeridianText exchangeVerifyInstructionIndex;

    @NonNull
    public final MeridianText exchangeVerifyInstructionValue;

    @NonNull
    private final LinearLayout rootView;

    private ExchangeVerifyInstructionRowBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.exchangeVerifyInstructionIndex = meridianText;
        this.exchangeVerifyInstructionValue = meridianText2;
    }

    @NonNull
    public static ExchangeVerifyInstructionRowBinding bind(@NonNull View view) {
        int i2 = R.id.exchange_verify_instruction_index;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.exchange_verify_instruction_value;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new ExchangeVerifyInstructionRowBinding((LinearLayout) view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ExchangeVerifyInstructionRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ExchangeVerifyInstructionRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.exchange_verify_instruction_row, viewGroup, false);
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
