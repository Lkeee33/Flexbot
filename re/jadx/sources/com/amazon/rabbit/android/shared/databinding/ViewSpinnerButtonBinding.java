package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewSpinnerButtonBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final Button spinnerButtonButton;

    @NonNull
    public final ProgressBar spinnerButtonSpinner;

    private ViewSpinnerButtonBinding(@NonNull View view, @NonNull Button button, @NonNull ProgressBar progressBar) {
        this.rootView = view;
        this.spinnerButtonButton = button;
        this.spinnerButtonSpinner = progressBar;
    }

    @NonNull
    public static ViewSpinnerButtonBinding bind(@NonNull View view) {
        int i2 = R.id.spinner_button_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            i2 = R.id.spinner_button_spinner;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
            if (progressBar != null) {
                return new ViewSpinnerButtonBinding(view, button, progressBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewSpinnerButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_spinner_button, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
