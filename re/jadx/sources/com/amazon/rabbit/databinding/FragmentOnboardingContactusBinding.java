package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentOnboardingContactusBinding implements ViewBinding {

    @NonNull
    public final EditText contactusContent;

    @NonNull
    public final TextView contactusFormLabel;

    @NonNull
    public final Spinner contactusSpinner;

    @NonNull
    public final Button contactusSubmitButton;

    @NonNull
    public final LinearLayout onboardingContactusLayout;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentOnboardingContactusBinding(@NonNull RelativeLayout relativeLayout, @NonNull EditText editText, @NonNull TextView textView, @NonNull Spinner spinner, @NonNull Button button, @NonNull LinearLayout linearLayout) {
        this.rootView = relativeLayout;
        this.contactusContent = editText;
        this.contactusFormLabel = textView;
        this.contactusSpinner = spinner;
        this.contactusSubmitButton = button;
        this.onboardingContactusLayout = linearLayout;
    }

    @NonNull
    public static FragmentOnboardingContactusBinding bind(@NonNull View view) {
        int i2 = R.id.contactus_content;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
        if (editText != null) {
            i2 = R.id.contactus_form_label;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.contactus_spinner;
                Spinner spinner = (Spinner) ViewBindings.findChildViewById(view, i2);
                if (spinner != null) {
                    i2 = R.id.contactus_submit_button;
                    Button button = (Button) ViewBindings.findChildViewById(view, i2);
                    if (button != null) {
                        i2 = R.id.onboarding_contactus_layout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                        if (linearLayout != null) {
                            return new FragmentOnboardingContactusBinding((RelativeLayout) view, editText, textView, spinner, button, linearLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentOnboardingContactusBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentOnboardingContactusBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_onboarding_contactus, viewGroup, false);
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
