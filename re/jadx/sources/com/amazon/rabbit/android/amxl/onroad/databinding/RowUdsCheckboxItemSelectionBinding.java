package com.amazon.rabbit.android.amxl.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.amxl.onroad.R;

/* JADX INFO: loaded from: classes27.dex */
public final class RowUdsCheckboxItemSelectionBinding implements ViewBinding {

    @NonNull
    public final CheckBox checkBox;

    @NonNull
    public final FrameLayout checkboxContent;

    @NonNull
    private final ConstraintLayout rootView;

    private RowUdsCheckboxItemSelectionBinding(@NonNull ConstraintLayout constraintLayout, @NonNull CheckBox checkBox, @NonNull FrameLayout frameLayout) {
        this.rootView = constraintLayout;
        this.checkBox = checkBox;
        this.checkboxContent = frameLayout;
    }

    @NonNull
    public static RowUdsCheckboxItemSelectionBinding bind(@NonNull View view) {
        int i2 = R.id.check_box;
        CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i2);
        if (checkBox != null) {
            i2 = R.id.checkbox_content;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
            if (frameLayout != null) {
                return new RowUdsCheckboxItemSelectionBinding((ConstraintLayout) view, checkBox, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowUdsCheckboxItemSelectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowUdsCheckboxItemSelectionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_uds_checkbox_item_selection, viewGroup, false);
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
