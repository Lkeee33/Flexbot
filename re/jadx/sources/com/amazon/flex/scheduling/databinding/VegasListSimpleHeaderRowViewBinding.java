package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;

/* JADX INFO: loaded from: classes23.dex */
public final class VegasListSimpleHeaderRowViewBinding implements ViewBinding {

    @NonNull
    private final MeridianText rootView;

    @NonNull
    public final MeridianText vegasSimpleHeaderRowText;

    private VegasListSimpleHeaderRowViewBinding(@NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = meridianText;
        this.vegasSimpleHeaderRowText = meridianText2;
    }

    @NonNull
    public static VegasListSimpleHeaderRowViewBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianText meridianText = (MeridianText) view;
        return new VegasListSimpleHeaderRowViewBinding(meridianText, meridianText);
    }

    @NonNull
    public static VegasListSimpleHeaderRowViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static VegasListSimpleHeaderRowViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.vegas_list_simple_header_row_view, viewGroup, false);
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
