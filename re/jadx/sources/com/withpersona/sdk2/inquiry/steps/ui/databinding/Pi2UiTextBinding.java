package com.withpersona.sdk2.inquiry.steps.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.withpersona.sdk2.inquiry.shared.ui.PersonaTextView;
import com.withpersona.sdk2.inquiry.steps.ui.R$layout;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2UiTextBinding implements ViewBinding {

    @NonNull
    public final PersonaTextView rootView;

    @NonNull
    public final PersonaTextView textView;

    public Pi2UiTextBinding(@NonNull PersonaTextView personaTextView, @NonNull PersonaTextView personaTextView2) {
        this.rootView = personaTextView;
        this.textView = personaTextView2;
    }

    @NonNull
    public static Pi2UiTextBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        PersonaTextView personaTextView = (PersonaTextView) view;
        return new Pi2UiTextBinding(personaTextView, personaTextView);
    }

    @NonNull
    public static Pi2UiTextBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2UiTextBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_ui_text, viewGroup, false);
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
