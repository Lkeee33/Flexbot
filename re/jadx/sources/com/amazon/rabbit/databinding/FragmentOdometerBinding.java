package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.shared.databinding.SubheaderBinding;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentOdometerBinding implements ViewBinding {

    @NonNull
    public final MeridianButton odometerContinueButton;

    @NonNull
    public final EditText odometerInputEditText;

    @NonNull
    public final RelativeLayout odometerLayout;

    @NonNull
    public final SubheaderBinding odometerSubheader;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentOdometerBinding(@NonNull RelativeLayout relativeLayout, @NonNull MeridianButton meridianButton, @NonNull EditText editText, @NonNull RelativeLayout relativeLayout2, @NonNull SubheaderBinding subheaderBinding) {
        this.rootView = relativeLayout;
        this.odometerContinueButton = meridianButton;
        this.odometerInputEditText = editText;
        this.odometerLayout = relativeLayout2;
        this.odometerSubheader = subheaderBinding;
    }

    @NonNull
    public static FragmentOdometerBinding bind(@NonNull View view) {
        int i2 = R.id.odometer_continue_button;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            i2 = R.id.odometer_input_edit_text;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
            if (editText != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i2 = R.id.odometer_subheader;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById != null) {
                    return new FragmentOdometerBinding(relativeLayout, meridianButton, editText, relativeLayout, SubheaderBinding.bind(viewFindChildViewById));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentOdometerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentOdometerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_odometer, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
