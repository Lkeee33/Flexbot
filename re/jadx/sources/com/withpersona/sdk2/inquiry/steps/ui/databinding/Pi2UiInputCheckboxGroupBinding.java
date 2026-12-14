package com.withpersona.sdk2.inquiry.steps.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.withpersona.sdk2.inquiry.steps.ui.R$id;
import com.withpersona.sdk2.inquiry.steps.ui.R$layout;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2UiInputCheckboxGroupBinding implements ViewBinding {

    @NonNull
    public final LinearLayout checkboxGroupContainer;

    @NonNull
    public final TextView checkboxGroupError;

    @NonNull
    public final TextView checkboxGroupLabel;

    @NonNull
    public final LinearLayout rootView;

    public Pi2UiInputCheckboxGroupBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.checkboxGroupContainer = linearLayout2;
        this.checkboxGroupError = textView;
        this.checkboxGroupLabel = textView2;
    }

    @NonNull
    public static Pi2UiInputCheckboxGroupBinding bind(@NonNull View view) {
        int i2 = R$id.checkbox_group_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null) {
            i2 = R$id.checkbox_group_error;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R$id.checkbox_group_label;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    return new Pi2UiInputCheckboxGroupBinding((LinearLayout) view, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static Pi2UiInputCheckboxGroupBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2UiInputCheckboxGroupBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_ui_input_checkbox_group, viewGroup, false);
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
