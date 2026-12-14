package com.amazon.rabbit.android.onroad.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.onroad.core.R;

/* JADX INFO: loaded from: classes8.dex */
public final class RowDisabledOverlayBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final View rowDisabledView;

    private RowDisabledOverlayBinding(@NonNull View view, @NonNull View view2) {
        this.rootView = view;
        this.rowDisabledView = view2;
    }

    @NonNull
    public static RowDisabledOverlayBinding bind(@NonNull View view) {
        if (view != null) {
            return new RowDisabledOverlayBinding(view, view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static RowDisabledOverlayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowDisabledOverlayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_disabled_overlay, viewGroup, false);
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
