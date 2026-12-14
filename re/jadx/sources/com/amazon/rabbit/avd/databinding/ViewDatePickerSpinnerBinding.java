package com.amazon.rabbit.avd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.avd.R;

/* JADX INFO: loaded from: classes14.dex */
public final class ViewDatePickerSpinnerBinding implements ViewBinding {

    @NonNull
    public final DatePicker dialogAgeInputDatePicker;

    @NonNull
    private final DatePicker rootView;

    private ViewDatePickerSpinnerBinding(@NonNull DatePicker datePicker, @NonNull DatePicker datePicker2) {
        this.rootView = datePicker;
        this.dialogAgeInputDatePicker = datePicker2;
    }

    @NonNull
    public static ViewDatePickerSpinnerBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        DatePicker datePicker = (DatePicker) view;
        return new ViewDatePickerSpinnerBinding(datePicker, datePicker);
    }

    @NonNull
    public static ViewDatePickerSpinnerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewDatePickerSpinnerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_date_picker_spinner, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public DatePicker getRoot() {
        return this.rootView;
    }
}
