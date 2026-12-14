package com.amazon.rabbit.android.onroad.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.core.R;

/* JADX INFO: loaded from: classes8.dex */
public final class RowPackageHeadingBinding implements ViewBinding {

    @NonNull
    public final MeridianDivider packageHeadingDivider;

    @NonNull
    public final MeridianText packageHeadingText;

    @NonNull
    private final LinearLayout rootView;

    private RowPackageHeadingBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianDivider meridianDivider, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.packageHeadingDivider = meridianDivider;
        this.packageHeadingText = meridianText;
    }

    @NonNull
    public static RowPackageHeadingBinding bind(@NonNull View view) {
        int i2 = R.id.package_heading_divider;
        MeridianDivider meridianDivider = (MeridianDivider) ViewBindings.findChildViewById(view, i2);
        if (meridianDivider != null) {
            i2 = R.id.package_heading_text;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                return new RowPackageHeadingBinding((LinearLayout) view, meridianDivider, meridianText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowPackageHeadingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowPackageHeadingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_package_heading, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
