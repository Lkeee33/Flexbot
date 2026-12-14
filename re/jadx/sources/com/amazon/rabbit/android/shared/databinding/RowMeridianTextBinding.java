package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class RowMeridianTextBinding implements ViewBinding {

    @NonNull
    public final MeridianText meridianTextView;

    @NonNull
    private final MeridianText rootView;

    private RowMeridianTextBinding(@NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = meridianText;
        this.meridianTextView = meridianText2;
    }

    @NonNull
    public static RowMeridianTextBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianText meridianText = (MeridianText) view;
        return new RowMeridianTextBinding(meridianText, meridianText);
    }

    @NonNull
    public static RowMeridianTextBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowMeridianTextBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_meridian_text, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianText getRoot() {
        return this.rootView;
    }
}
