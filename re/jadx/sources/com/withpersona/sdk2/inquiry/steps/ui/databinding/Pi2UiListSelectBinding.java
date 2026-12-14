package com.withpersona.sdk2.inquiry.steps.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.withpersona.sdk2.inquiry.shared.ui.PersonaTextInputLayout;
import com.withpersona.sdk2.inquiry.steps.ui.R$id;
import com.withpersona.sdk2.inquiry.steps.ui.R$layout;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2UiListSelectBinding implements ViewBinding {

    @NonNull
    public final PersonaTextInputLayout listSelector;

    @NonNull
    public final PersonaTextInputLayout rootView;

    public Pi2UiListSelectBinding(@NonNull PersonaTextInputLayout personaTextInputLayout, @NonNull PersonaTextInputLayout personaTextInputLayout2) {
        this.rootView = personaTextInputLayout;
        this.listSelector = personaTextInputLayout2;
    }

    @NonNull
    public static Pi2UiListSelectBinding bind(@NonNull View view) {
        PersonaTextInputLayout personaTextInputLayout = (PersonaTextInputLayout) view;
        int i2 = R$id.textview_input_select;
        if (((AutoCompleteTextView) ViewBindings.findChildViewById(view, i2)) != null) {
            return new Pi2UiListSelectBinding(personaTextInputLayout, personaTextInputLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static Pi2UiListSelectBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2UiListSelectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_ui_list_select, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.rootView;
    }
}
