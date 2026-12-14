package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.rds.list.item.RDSCustomListItemContent;

/* JADX INFO: loaded from: classes8.dex */
public final class RowDepositItemBinding implements ViewBinding {

    @NonNull
    public final MeridianText depositItemRowAmount;

    @NonNull
    public final MeridianText depositItemRowAmountbreakdown;

    @NonNull
    public final MeridianText depositItemRowCount;

    @NonNull
    public final MeridianText depositItemRowName;

    @NonNull
    private final RDSCustomListItemContent rootView;

    private RowDepositItemBinding(@NonNull RDSCustomListItemContent rDSCustomListItemContent, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4) {
        this.rootView = rDSCustomListItemContent;
        this.depositItemRowAmount = meridianText;
        this.depositItemRowAmountbreakdown = meridianText2;
        this.depositItemRowCount = meridianText3;
        this.depositItemRowName = meridianText4;
    }

    @NonNull
    public static RowDepositItemBinding bind(@NonNull View view) {
        int i2 = R.id.deposit_item_row_amount;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.deposit_item_row_amountbreakdown;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.deposit_item_row_count;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    i2 = R.id.deposit_item_row_name;
                    MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText4 != null) {
                        return new RowDepositItemBinding((RDSCustomListItemContent) view, meridianText, meridianText2, meridianText3, meridianText4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowDepositItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowDepositItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_deposit_item, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RDSCustomListItemContent getRoot() {
        return this.rootView;
    }
}
