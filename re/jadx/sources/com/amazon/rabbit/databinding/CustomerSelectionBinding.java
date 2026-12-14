package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.shared.view.DialogToolbar;

/* JADX INFO: loaded from: classes26.dex */
public final class CustomerSelectionBinding implements ViewBinding {

    @NonNull
    public final ListView customerSelectionDialogList;

    @NonNull
    public final DialogToolbar customerSelectionDialogToolbar;

    @NonNull
    private final LinearLayout rootView;

    private CustomerSelectionBinding(@NonNull LinearLayout linearLayout, @NonNull ListView listView, @NonNull DialogToolbar dialogToolbar) {
        this.rootView = linearLayout;
        this.customerSelectionDialogList = listView;
        this.customerSelectionDialogToolbar = dialogToolbar;
    }

    @NonNull
    public static CustomerSelectionBinding bind(@NonNull View view) {
        int i2 = R.id.customer_selection_dialog_list;
        ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
        if (listView != null) {
            i2 = R.id.customer_selection_dialog_toolbar;
            DialogToolbar dialogToolbar = (DialogToolbar) ViewBindings.findChildViewById(view, i2);
            if (dialogToolbar != null) {
                return new CustomerSelectionBinding((LinearLayout) view, listView, dialogToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static CustomerSelectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CustomerSelectionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.customer_selection, viewGroup, false);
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
