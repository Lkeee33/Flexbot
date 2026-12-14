package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class OnboardingFormItemBinding implements ViewBinding {

    @NonNull
    public final TextView onboardingFormLabel;

    @NonNull
    public final LinearLayout onboardingFormLayout;

    @NonNull
    public final TextView onboardingFormNote;

    @NonNull
    public final EditText onboardingFormTextInput;

    @NonNull
    private final LinearLayout rootView;

    private OnboardingFormItemBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2, @NonNull EditText editText) {
        this.rootView = linearLayout;
        this.onboardingFormLabel = textView;
        this.onboardingFormLayout = linearLayout2;
        this.onboardingFormNote = textView2;
        this.onboardingFormTextInput = editText;
    }

    @NonNull
    public static OnboardingFormItemBinding bind(@NonNull View view) {
        int i2 = R.id.onboarding_form_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.onboarding_form_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.onboarding_form_note;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    i2 = R.id.onboarding_form_text_input;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
                    if (editText != null) {
                        return new OnboardingFormItemBinding((LinearLayout) view, textView, linearLayout, textView2, editText);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static OnboardingFormItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OnboardingFormItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.onboarding_form_item, viewGroup, false);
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
