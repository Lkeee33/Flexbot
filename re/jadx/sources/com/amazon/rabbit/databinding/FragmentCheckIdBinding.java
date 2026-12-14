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
public final class FragmentCheckIdBinding implements ViewBinding {

    @NonNull
    public final TextView checkIdDisplayEnterDate;

    @NonNull
    public final TextView checkIdDisplayText;

    @NonNull
    public final TextView checkIdTitle;

    @NonNull
    public final EditText dobDay;

    @NonNull
    public final EditText dobMonth;

    @NonNull
    public final EditText dobYear;

    @NonNull
    public final TextView errorMessageTextView;

    @NonNull
    public final Button noValidIdButton;

    @NonNull
    public final Button okButton;

    @NonNull
    private final ScrollView rootView;

    private FragmentCheckIdBinding(@NonNull ScrollView scrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull EditText editText, @NonNull EditText editText2, @NonNull EditText editText3, @NonNull TextView textView4, @NonNull Button button, @NonNull Button button2) {
        this.rootView = scrollView;
        this.checkIdDisplayEnterDate = textView;
        this.checkIdDisplayText = textView2;
        this.checkIdTitle = textView3;
        this.dobDay = editText;
        this.dobMonth = editText2;
        this.dobYear = editText3;
        this.errorMessageTextView = textView4;
        this.noValidIdButton = button;
        this.okButton = button2;
    }

    @NonNull
    public static FragmentCheckIdBinding bind(@NonNull View view) {
        int i2 = R.id.check_id_display_enter_date;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.check_id_display_text;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView2 != null) {
                i2 = R.id.check_id_title;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView3 != null) {
                    i2 = R.id.dobDay;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
                    if (editText != null) {
                        i2 = R.id.dobMonth;
                        EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i2);
                        if (editText2 != null) {
                            i2 = R.id.dobYear;
                            EditText editText3 = (EditText) ViewBindings.findChildViewById(view, i2);
                            if (editText3 != null) {
                                i2 = R.id.error_message_text_view;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                                if (textView4 != null) {
                                    i2 = R.id.no_valid_id_button;
                                    Button button = (Button) ViewBindings.findChildViewById(view, i2);
                                    if (button != null) {
                                        i2 = R.id.ok_button;
                                        Button button2 = (Button) ViewBindings.findChildViewById(view, i2);
                                        if (button2 != null) {
                                            return new FragmentCheckIdBinding((ScrollView) view, textView, textView2, textView3, editText, editText2, editText3, textView4, button, button2);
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
    public static FragmentCheckIdBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentCheckIdBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_check_id, viewGroup, false);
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
