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
public final class GroupDeliveryListHeaderBinding implements ViewBinding {

    @NonNull
    public final Button groupDeliveriesSelectAllButton;

    @NonNull
    private final LinearLayout rootView;

    private GroupDeliveryListHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull Button button) {
        this.rootView = linearLayout;
        this.groupDeliveriesSelectAllButton = button;
    }

    @NonNull
    public static GroupDeliveryListHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.group_deliveries_select_all_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            return new GroupDeliveryListHeaderBinding((LinearLayout) view, button);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static GroupDeliveryListHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GroupDeliveryListHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.group_delivery_list_header, viewGroup, false);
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
