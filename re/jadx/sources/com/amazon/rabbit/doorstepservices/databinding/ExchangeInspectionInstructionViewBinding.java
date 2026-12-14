package com.amazon.rabbit.doorstepservices.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.doorstepservices.R;

/* JADX INFO: loaded from: classes15.dex */
public final class ExchangeInspectionInstructionViewBinding implements ViewBinding {

    @NonNull
    public final LinearLayout exchangeInspectionLayout;

    @NonNull
    public final ListView exchangeInspectionList;

    @NonNull
    public final MeridianText exchangeInstructionsTitle;

    @NonNull
    public final MeridianText itemToVerifyForExchange;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText verifyExchangeInstructionsTitle;

    private ExchangeInspectionInstructionViewBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ListView listView, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3) {
        this.rootView = linearLayout;
        this.exchangeInspectionLayout = linearLayout2;
        this.exchangeInspectionList = listView;
        this.exchangeInstructionsTitle = meridianText;
        this.itemToVerifyForExchange = meridianText2;
        this.verifyExchangeInstructionsTitle = meridianText3;
    }

    @NonNull
    public static ExchangeInspectionInstructionViewBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.exchange_inspection_list;
        ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
        if (listView != null) {
            i2 = R.id.exchange_instructions_title;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.item_to_verify_for_exchange;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    i2 = R.id.verify_exchange_instructions_title;
                    MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText3 != null) {
                        return new ExchangeInspectionInstructionViewBinding(linearLayout, linearLayout, listView, meridianText, meridianText2, meridianText3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ExchangeInspectionInstructionViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ExchangeInspectionInstructionViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.exchange_inspection_instruction_view, viewGroup, false);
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
