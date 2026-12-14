package com.amazon.rabbit.android.unifiedpickups.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.unifiedpickups.R;

/* JADX INFO: loaded from: classes12.dex */
public final class RowStopDetailProductDetailsPackageHeaderBinding implements ViewBinding {

    @NonNull
    public final MeridianText productDetailsPackageHeaderPill;

    @NonNull
    private final MeridianText rootView;

    private RowStopDetailProductDetailsPackageHeaderBinding(@NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = meridianText;
        this.productDetailsPackageHeaderPill = meridianText2;
    }

    @NonNull
    public static RowStopDetailProductDetailsPackageHeaderBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianText meridianText = (MeridianText) view;
        return new RowStopDetailProductDetailsPackageHeaderBinding(meridianText, meridianText);
    }

    @NonNull
    public static RowStopDetailProductDetailsPackageHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowStopDetailProductDetailsPackageHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_stop_detail_product_details_package_header, viewGroup, false);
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
