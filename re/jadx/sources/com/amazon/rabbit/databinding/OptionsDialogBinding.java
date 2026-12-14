package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.widget.OptionsList;

/* JADX INFO: loaded from: classes26.dex */
public final class OptionsDialogBinding implements ViewBinding {

    @NonNull
    public final LinearLayout helpOptionsLayout;

    @NonNull
    public final LinearLayout optionsDialogContentContainer;

    @NonNull
    public final OptionsList optionsDialogList;

    @NonNull
    private final LinearLayout rootView;

    private OptionsDialogBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull OptionsList optionsList) {
        this.rootView = linearLayout;
        this.helpOptionsLayout = linearLayout2;
        this.optionsDialogContentContainer = linearLayout3;
        this.optionsDialogList = optionsList;
    }

    @NonNull
    public static OptionsDialogBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.options_dialog_content_container;
        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout2 != null) {
            i2 = R.id.options_dialog_list;
            OptionsList optionsList = (OptionsList) ViewBindings.findChildViewById(view, i2);
            if (optionsList != null) {
                return new OptionsDialogBinding(linearLayout, linearLayout, linearLayout2, optionsList);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static OptionsDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OptionsDialogBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.options_dialog, viewGroup, false);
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
