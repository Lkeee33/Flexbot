package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.DividedEditText;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentPinInputBinding implements ViewBinding {

    @NonNull
    public final DividedEditText pinEntryMultiTextView;

    @NonNull
    public final TextView pinFailureErrorTextView;

    @NonNull
    public final TextView pinFragmentFooterTextView;

    @NonNull
    public final TextView pinFragmentHeaderTextView;

    @NonNull
    public final LinearLayout pinInputFieldLayout;

    @NonNull
    public final LinearLayout pinInputInstructionsLayout;

    @NonNull
    public final RelativeLayout pinInputScreenLayout;

    @NonNull
    public final TextView pinInputTextView;

    @NonNull
    public final Button pinSubmitButton;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentPinInputBinding(@NonNull RelativeLayout relativeLayout, @NonNull DividedEditText dividedEditText, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView4, @NonNull Button button) {
        this.rootView = relativeLayout;
        this.pinEntryMultiTextView = dividedEditText;
        this.pinFailureErrorTextView = textView;
        this.pinFragmentFooterTextView = textView2;
        this.pinFragmentHeaderTextView = textView3;
        this.pinInputFieldLayout = linearLayout;
        this.pinInputInstructionsLayout = linearLayout2;
        this.pinInputScreenLayout = relativeLayout2;
        this.pinInputTextView = textView4;
        this.pinSubmitButton = button;
    }

    @NonNull
    public static FragmentPinInputBinding bind(@NonNull View view) {
        int i2 = R.id.pin_entry_multi_text_view;
        DividedEditText dividedEditText = (DividedEditText) ViewBindings.findChildViewById(view, i2);
        if (dividedEditText != null) {
            i2 = R.id.pin_failure_error_text_view;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.pin_fragment_footer_text_view;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    i2 = R.id.pin_fragment_header_text_view;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView3 != null) {
                        i2 = R.id.pin_input_field_layout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                        if (linearLayout != null) {
                            i2 = R.id.pin_input_instructions_layout;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                            if (linearLayout2 != null) {
                                RelativeLayout relativeLayout = (RelativeLayout) view;
                                i2 = R.id.pin_input_text_view;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                                if (textView4 != null) {
                                    i2 = R.id.pin_submit_button;
                                    Button button = (Button) ViewBindings.findChildViewById(view, i2);
                                    if (button != null) {
                                        return new FragmentPinInputBinding(relativeLayout, dividedEditText, textView, textView2, textView3, linearLayout, linearLayout2, relativeLayout, textView4, button);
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
    public static FragmentPinInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentPinInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pin_input, viewGroup, false);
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
