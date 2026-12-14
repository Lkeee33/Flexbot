package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.flex.scheduling.R;
import com.amazon.rds.filterchip.RDSFilterChip;

/* JADX INFO: loaded from: classes23.dex */
public final class FilterChipListItemBinding implements ViewBinding {

    @NonNull
    public final RDSFilterChip rdsFilterChip;

    @NonNull
    private final RDSFilterChip rootView;

    private FilterChipListItemBinding(@NonNull RDSFilterChip rDSFilterChip, @NonNull RDSFilterChip rDSFilterChip2) {
        this.rootView = rDSFilterChip;
        this.rdsFilterChip = rDSFilterChip2;
    }

    @NonNull
    public static FilterChipListItemBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RDSFilterChip rDSFilterChip = (RDSFilterChip) view;
        return new FilterChipListItemBinding(rDSFilterChip, rDSFilterChip);
    }

    @NonNull
    public static FilterChipListItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FilterChipListItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.filter_chip_list_item, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RDSFilterChip getRoot() {
        return this.rootView;
    }
}
