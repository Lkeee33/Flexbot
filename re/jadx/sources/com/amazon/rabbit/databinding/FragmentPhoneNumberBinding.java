package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentPhoneNumberBinding implements ViewBinding {

    @NonNull
    public final EditText countryCode;

    @NonNull
    public final TextView countryCodeDisplayText;

    @NonNull
    public final TextView countryCodePlusSign;

    @NonNull
    public final EditText phoneNumber;

    @NonNull
    public final Button phoneNumberContinueButton;

    @NonNull
    public final TextView phoneNumberDisplayText;

    @NonNull
    public final TextView phoneNumberErrorMessageTextView;

    @NonNull
    public final TextView phoneNumberTitle;

    @NonNull
    private final ScrollView rootView;

    private FragmentPhoneNumberBinding(@NonNull ScrollView scrollView, @NonNull EditText editText, @NonNull TextView textView, @NonNull TextView textView2, @NonNull EditText editText2, @NonNull Button button, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.rootView = scrollView;
        this.countryCode = editText;
        this.countryCodeDisplayText = textView;
        this.countryCodePlusSign = textView2;
        this.phoneNumber = editText2;
        this.phoneNumberContinueButton = button;
        this.phoneNumberDisplayText = textView3;
        this.phoneNumberErrorMessageTextView = textView4;
        this.phoneNumberTitle = textView5;
    }

    @NonNull
    public static FragmentPhoneNumberBinding bind(@NonNull View view) {
        int i2 = R.id.country_code;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
        if (editText != null) {
            i2 = R.id.country_code_display_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.country_code_plus_sign;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    i2 = R.id.phone_number;
                    EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i2);
                    if (editText2 != null) {
                        i2 = R.id.phone_number_continue_button;
                        Button button = (Button) ViewBindings.findChildViewById(view, i2);
                        if (button != null) {
                            i2 = R.id.phone_number_display_text;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView3 != null) {
                                i2 = R.id.phone_number_error_message_text_view;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                                if (textView4 != null) {
                                    i2 = R.id.phone_number_title;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i2);
                                    if (textView5 != null) {
                                        return new FragmentPhoneNumberBinding((ScrollView) view, editText, textView, textView2, editText2, button, textView3, textView4, textView5);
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
    public static FragmentPhoneNumberBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentPhoneNumberBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_phone_number, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}
