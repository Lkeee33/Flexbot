package com.amazon.rabbit.android.amxl.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.amxl.onroad.R;

/* JADX INFO: loaded from: classes27.dex */
public final class RowUdsChecklistDeliveryLocationBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    private RowUdsChecklistDeliveryLocationBinding(@NonNull ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    @NonNull
    public static RowUdsChecklistDeliveryLocationBinding bind(@NonNull View view) {
        if (view != null) {
            return new RowUdsChecklistDeliveryLocationBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static RowUdsChecklistDeliveryLocationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowUdsChecklistDeliveryLocationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_uds_checklist_delivery_location, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
