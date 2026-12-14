package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class RowGroupSelectionAddDeliveriesBinding implements ViewBinding {

    @NonNull
    public final Button groupSelectionAddDeliveriesButton;

    @NonNull
    private final LinearLayout rootView;

    private RowGroupSelectionAddDeliveriesBinding(@NonNull LinearLayout linearLayout, @NonNull Button button) {
        this.rootView = linearLayout;
        this.groupSelectionAddDeliveriesButton = button;
    }

    @NonNull
    public static RowGroupSelectionAddDeliveriesBinding bind(@NonNull View view) {
        int i2 = R.id.group_selection_add_deliveries_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            return new RowGroupSelectionAddDeliveriesBinding((LinearLayout) view, button);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowGroupSelectionAddDeliveriesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowGroupSelectionAddDeliveriesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_group_selection_add_deliveries, viewGroup, false);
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
