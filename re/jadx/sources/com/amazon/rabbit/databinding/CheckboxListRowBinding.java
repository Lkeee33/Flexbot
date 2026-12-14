package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class CheckboxListRowBinding implements ViewBinding {

    @NonNull
    public final MeridianCheckbox checkboxRowCheckbox;

    @NonNull
    private final LinearLayout rootView;

    private CheckboxListRowBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianCheckbox meridianCheckbox) {
        this.rootView = linearLayout;
        this.checkboxRowCheckbox = meridianCheckbox;
    }

    @NonNull
    public static CheckboxListRowBinding bind(@NonNull View view) {
        int i2 = R.id.checkbox_row_checkbox;
        MeridianCheckbox meridianCheckbox = (MeridianCheckbox) ViewBindings.findChildViewById(view, i2);
        if (meridianCheckbox != null) {
            return new CheckboxListRowBinding((LinearLayout) view, meridianCheckbox);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static CheckboxListRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CheckboxListRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.checkbox_list_row, viewGroup, false);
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
