package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class VerticalDividerLightBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    private VerticalDividerLightBinding(@NonNull View view) {
        this.rootView = view;
    }

    @NonNull
    public static VerticalDividerLightBinding bind(@NonNull View view) {
        if (view != null) {
            return new VerticalDividerLightBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static VerticalDividerLightBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static VerticalDividerLightBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.vertical_divider_light, viewGroup, false);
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
