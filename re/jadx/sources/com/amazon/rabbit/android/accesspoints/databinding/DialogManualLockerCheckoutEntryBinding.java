package com.amazon.rabbit.android.accesspoints.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.accesspoints.R;

/* JADX INFO: loaded from: classes27.dex */
public final class DialogManualLockerCheckoutEntryBinding implements ViewBinding {

    @NonNull
    public final EditText manualLockerCheckoutEdit;

    @NonNull
    public final Button manualLockerCheckoutSubmit;

    @NonNull
    private final RelativeLayout rootView;

    private DialogManualLockerCheckoutEntryBinding(@NonNull RelativeLayout relativeLayout, @NonNull EditText editText, @NonNull Button button) {
        this.rootView = relativeLayout;
        this.manualLockerCheckoutEdit = editText;
        this.manualLockerCheckoutSubmit = button;
    }

    @NonNull
    public static DialogManualLockerCheckoutEntryBinding bind(@NonNull View view) {
        int i2 = R.id.manual_locker_checkout_edit;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
        if (editText != null) {
            i2 = R.id.manual_locker_checkout_submit;
            Button button = (Button) ViewBindings.findChildViewById(view, i2);
            if (button != null) {
                return new DialogManualLockerCheckoutEntryBinding((RelativeLayout) view, editText, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogManualLockerCheckoutEntryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogManualLockerCheckoutEntryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_manual_locker_checkout_entry, viewGroup, false);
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
