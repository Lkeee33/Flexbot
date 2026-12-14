package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentFeedbackAccessCodeBinding implements ViewBinding {

    @NonNull
    public final Button accessCodeButton;

    @NonNull
    public final EditText accessCodeEditText;

    @NonNull
    public final LinearLayout accessCodeLayout;

    @NonNull
    private final LinearLayout rootView;

    private FragmentFeedbackAccessCodeBinding(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull EditText editText, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.accessCodeButton = button;
        this.accessCodeEditText = editText;
        this.accessCodeLayout = linearLayout2;
    }

    @NonNull
    public static FragmentFeedbackAccessCodeBinding bind(@NonNull View view) {
        int i2 = R.id.access_code_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            i2 = R.id.access_code_edit_text;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
            if (editText != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new FragmentFeedbackAccessCodeBinding(linearLayout, button, editText, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentFeedbackAccessCodeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentFeedbackAccessCodeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_feedback_access_code, viewGroup, false);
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
