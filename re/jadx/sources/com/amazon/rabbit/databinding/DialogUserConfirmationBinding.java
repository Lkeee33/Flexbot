package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class DialogUserConfirmationBinding implements ViewBinding {

    @NonNull
    public final Button buttonOkUserConfirmation;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText textUserConfirmation;

    private DialogUserConfirmationBinding(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.buttonOkUserConfirmation = button;
        this.textUserConfirmation = meridianText;
    }

    @NonNull
    public static DialogUserConfirmationBinding bind(@NonNull View view) {
        int i2 = R.id.button_ok_user_confirmation;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            i2 = R.id.text_user_confirmation;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                return new DialogUserConfirmationBinding((LinearLayout) view, button, meridianText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogUserConfirmationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogUserConfirmationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_user_confirmation, viewGroup, false);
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
