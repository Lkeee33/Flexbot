package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.radiobutton.MeridianRadioButton;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ModalRadioToggleRowViewBinding implements ViewBinding {

    @NonNull
    public final MeridianRadioButton modalFirstRadioButton;

    @NonNull
    public final RadioGroup modalRadioToggle;

    @NonNull
    public final MeridianRadioButton modalSecondRadioButton;

    @NonNull
    private final RadioGroup rootView;

    private ModalRadioToggleRowViewBinding(@NonNull RadioGroup radioGroup, @NonNull MeridianRadioButton meridianRadioButton, @NonNull RadioGroup radioGroup2, @NonNull MeridianRadioButton meridianRadioButton2) {
        this.rootView = radioGroup;
        this.modalFirstRadioButton = meridianRadioButton;
        this.modalRadioToggle = radioGroup2;
        this.modalSecondRadioButton = meridianRadioButton2;
    }

    @NonNull
    public static ModalRadioToggleRowViewBinding bind(@NonNull View view) {
        int i2 = R.id.modal_first_radio_button;
        MeridianRadioButton meridianRadioButton = (MeridianRadioButton) ViewBindings.findChildViewById(view, i2);
        if (meridianRadioButton != null) {
            RadioGroup radioGroup = (RadioGroup) view;
            int i3 = R.id.modal_second_radio_button;
            MeridianRadioButton meridianRadioButton2 = (MeridianRadioButton) ViewBindings.findChildViewById(view, i3);
            if (meridianRadioButton2 != null) {
                return new ModalRadioToggleRowViewBinding(radioGroup, meridianRadioButton, radioGroup, meridianRadioButton2);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ModalRadioToggleRowViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ModalRadioToggleRowViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.modal_radio_toggle_row_view, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RadioGroup getRoot() {
        return this.rootView;
    }
}
