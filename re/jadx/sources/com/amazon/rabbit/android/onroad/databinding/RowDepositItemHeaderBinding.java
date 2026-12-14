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
public final class RowDepositItemHeaderBinding implements ViewBinding {

    @NonNull
    public final MeridianText headerRowTitle;

    @NonNull
    private final RDSCustomListItemContent rootView;

    private RowDepositItemHeaderBinding(@NonNull RDSCustomListItemContent rDSCustomListItemContent, @NonNull MeridianText meridianText) {
        this.rootView = rDSCustomListItemContent;
        this.headerRowTitle = meridianText;
    }

    @NonNull
    public static RowDepositItemHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.header_row_title;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new RowDepositItemHeaderBinding((RDSCustomListItemContent) view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowDepositItemHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowDepositItemHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_deposit_item_header, viewGroup, false);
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
