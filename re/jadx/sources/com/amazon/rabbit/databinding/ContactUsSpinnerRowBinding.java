package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ContactUsSpinnerRowBinding implements ViewBinding {

    @NonNull
    private final TextView rootView;

    @NonNull
    public final TextView spinnerText;

    private ContactUsSpinnerRowBinding(@NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = textView;
        this.spinnerText = textView2;
    }

    @NonNull
    public static ContactUsSpinnerRowBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new ContactUsSpinnerRowBinding(textView, textView);
    }

    @NonNull
    public static ContactUsSpinnerRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ContactUsSpinnerRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.contact_us_spinner_row, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public TextView getRoot() {
        return this.rootView;
    }
}
