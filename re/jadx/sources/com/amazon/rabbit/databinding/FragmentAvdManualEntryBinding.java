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
public final class FragmentAvdManualEntryBinding implements ViewBinding {

    @NonNull
    public final Button avdContinueButton;

    @NonNull
    public final EditText avdDateOfBirthText;

    @NonNull
    public final EditText avdIdNumber;

    @NonNull
    public final TextView avdIdNumberFeedback;

    @NonNull
    public final LinearLayout avdIdNumberView;

    @NonNull
    public final TextView avdManualDobFeedback;

    @NonNull
    public final LinearLayout avdManualDobView;

    @NonNull
    public final EditText avdRecipientName;

    @NonNull
    public final TextView avdRecipientNameFeedback;

    @NonNull
    public final LinearLayout avdRecipientNameView;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentAvdManualEntryBinding(@NonNull RelativeLayout relativeLayout, @NonNull Button button, @NonNull EditText editText, @NonNull EditText editText2, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull TextView textView2, @NonNull LinearLayout linearLayout2, @NonNull EditText editText3, @NonNull TextView textView3, @NonNull LinearLayout linearLayout3) {
        this.rootView = relativeLayout;
        this.avdContinueButton = button;
        this.avdDateOfBirthText = editText;
        this.avdIdNumber = editText2;
        this.avdIdNumberFeedback = textView;
        this.avdIdNumberView = linearLayout;
        this.avdManualDobFeedback = textView2;
        this.avdManualDobView = linearLayout2;
        this.avdRecipientName = editText3;
        this.avdRecipientNameFeedback = textView3;
        this.avdRecipientNameView = linearLayout3;
    }

    @NonNull
    public static FragmentAvdManualEntryBinding bind(@NonNull View view) {
        int i2 = R.id.avd_continue_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            i2 = R.id.avd_date_of_birth_text;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
            if (editText != null) {
                i2 = R.id.avd_id_number;
                EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i2);
                if (editText2 != null) {
                    i2 = R.id.avd_id_number_feedback;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView != null) {
                        i2 = R.id.avd_id_number_view;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                        if (linearLayout != null) {
                            i2 = R.id.avd_manual_dob_feedback;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView2 != null) {
                                i2 = R.id.avd_manual_dob_view;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                if (linearLayout2 != null) {
                                    i2 = R.id.avd_recipient_name;
                                    EditText editText3 = (EditText) ViewBindings.findChildViewById(view, i2);
                                    if (editText3 != null) {
                                        i2 = R.id.avd_recipient_name_feedback;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                                        if (textView3 != null) {
                                            i2 = R.id.avd_recipient_name_view;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                            if (linearLayout3 != null) {
                                                return new FragmentAvdManualEntryBinding((RelativeLayout) view, button, editText, editText2, textView, linearLayout, textView2, linearLayout2, editText3, textView3, linearLayout3);
                                            }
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
    public static FragmentAvdManualEntryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentAvdManualEntryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_avd_manual_entry, viewGroup, false);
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
