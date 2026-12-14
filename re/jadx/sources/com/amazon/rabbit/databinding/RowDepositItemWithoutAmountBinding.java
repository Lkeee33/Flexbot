package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rds.list.item.RDSCustomListItemContent;

/* JADX INFO: loaded from: classes26.dex */
public final class RowDepositItemWithoutAmountBinding implements ViewBinding {

    @NonNull
    public final MeridianText depositItemRowCount;

    @NonNull
    public final MeridianText depositItemRowName;

    @NonNull
    private final RDSCustomListItemContent rootView;

    private RowDepositItemWithoutAmountBinding(@NonNull RDSCustomListItemContent rDSCustomListItemContent, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = rDSCustomListItemContent;
        this.depositItemRowCount = meridianText;
        this.depositItemRowName = meridianText2;
    }

    @NonNull
    public static RowDepositItemWithoutAmountBinding bind(@NonNull View view) {
        int i2 = R.id.deposit_item_row_count;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.deposit_item_row_name;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new RowDepositItemWithoutAmountBinding((RDSCustomListItemContent) view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowDepositItemWithoutAmountBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowDepositItemWithoutAmountBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_deposit_item_without_amount, viewGroup, false);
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
