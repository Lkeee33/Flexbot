package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class DividedEdittextViewBinding implements ViewBinding {

    @NonNull
    private final EditText rootView;

    private DividedEdittextViewBinding(@NonNull EditText editText) {
        this.rootView = editText;
    }

    @NonNull
    public static DividedEdittextViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new DividedEdittextViewBinding((EditText) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static DividedEdittextViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DividedEdittextViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.divided_edittext_view, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public EditText getRoot() {
        return this.rootView;
    }
}
