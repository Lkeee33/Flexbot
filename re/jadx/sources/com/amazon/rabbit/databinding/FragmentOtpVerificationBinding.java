package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentOtpVerificationBinding implements ViewBinding {

    @NonNull
    public final TextView otpPromptTextView;

    @NonNull
    public final TextView otpRetriggerTimer;

    @NonNull
    public final TextView pinFailureErrorTextView;

    @NonNull
    public final TextView pinFragmentFooterTextView;

    @NonNull
    public final TextView pinFragmentHeaderTextView;

    @NonNull
    public final LinearLayout pinInputInstructionsLayout;

    @NonNull
    public final RelativeLayout pinInputScreenLayout;

    @NonNull
    public final EditText pinInputText;

    @NonNull
    public final Button pinSubmitButton;

    @NonNull
    public final TextView retriggerOtpLink;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentOtpVerificationBinding(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull LinearLayout linearLayout, @NonNull RelativeLayout relativeLayout2, @NonNull EditText editText, @NonNull Button button, @NonNull TextView textView6) {
        this.rootView = relativeLayout;
        this.otpPromptTextView = textView;
        this.otpRetriggerTimer = textView2;
        this.pinFailureErrorTextView = textView3;
        this.pinFragmentFooterTextView = textView4;
        this.pinFragmentHeaderTextView = textView5;
        this.pinInputInstructionsLayout = linearLayout;
        this.pinInputScreenLayout = relativeLayout2;
        this.pinInputText = editText;
        this.pinSubmitButton = button;
        this.retriggerOtpLink = textView6;
    }

    @NonNull
    public static FragmentOtpVerificationBinding bind(@NonNull View view) {
        int i2 = R.id.otp_prompt_text_view;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.otp_retrigger_timer;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView2 != null) {
                i2 = R.id.pin_failure_error_text_view;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView3 != null) {
                    i2 = R.id.pin_fragment_footer_text_view;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView4 != null) {
                        i2 = R.id.pin_fragment_header_text_view;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView5 != null) {
                            i2 = R.id.pin_input_instructions_layout;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                            if (linearLayout != null) {
                                RelativeLayout relativeLayout = (RelativeLayout) view;
                                i2 = R.id.pin_input_text;
                                EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
                                if (editText != null) {
                                    i2 = R.id.pin_submit_button;
                                    Button button = (Button) ViewBindings.findChildViewById(view, i2);
                                    if (button != null) {
                                        i2 = R.id.retrigger_otp_link;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i2);
                                        if (textView6 != null) {
                                            return new FragmentOtpVerificationBinding(relativeLayout, textView, textView2, textView3, textView4, textView5, linearLayout, relativeLayout, editText, button, textView6);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentOtpVerificationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentOtpVerificationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_otp_verification, viewGroup, false);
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
