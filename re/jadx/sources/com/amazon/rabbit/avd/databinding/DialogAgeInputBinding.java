package com.amazon.rabbit.avd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.avd.R;
import com.amazon.rds.buttonlayout.RDSButtonLayout;

/* JADX INFO: loaded from: classes14.dex */
public final class DialogAgeInputBinding implements ViewBinding {

    @NonNull
    public final RDSButtonLayout dialogAgeInputButtonLayout;

    @NonNull
    public final DatePicker dialogAgeInputDatePicker;

    @NonNull
    private final RelativeLayout rootView;

    private DialogAgeInputBinding(@NonNull RelativeLayout relativeLayout, @NonNull RDSButtonLayout rDSButtonLayout, @NonNull DatePicker datePicker) {
        this.rootView = relativeLayout;
        this.dialogAgeInputButtonLayout = rDSButtonLayout;
        this.dialogAgeInputDatePicker = datePicker;
    }

    @NonNull
    public static DialogAgeInputBinding bind(@NonNull View view) {
        int i2 = R.id.dialog_age_input_button_layout;
        RDSButtonLayout rDSButtonLayout = (RDSButtonLayout) ViewBindings.findChildViewById(view, i2);
        if (rDSButtonLayout != null) {
            i2 = R.id.dialog_age_input_date_picker;
            DatePicker datePicker = (DatePicker) ViewBindings.findChildViewById(view, i2);
            if (datePicker != null) {
                return new DialogAgeInputBinding((RelativeLayout) view, rDSButtonLayout, datePicker);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogAgeInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogAgeInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_age_input, viewGroup, false);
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
