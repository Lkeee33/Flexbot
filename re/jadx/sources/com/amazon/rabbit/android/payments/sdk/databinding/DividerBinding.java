package com.amazon.rabbit.android.payments.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.payments.sdk.R;

/* JADX INFO: loaded from: classes9.dex */
public final class DividerBinding implements ViewBinding {

    @NonNull
    public final View divider;

    @NonNull
    private final View rootView;

    private DividerBinding(@NonNull View view, @NonNull View view2) {
        this.rootView = view;
        this.divider = view2;
    }

    @NonNull
    public static DividerBinding bind(@NonNull View view) {
        if (view != null) {
            return new DividerBinding(view, view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static DividerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DividerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.divider, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
