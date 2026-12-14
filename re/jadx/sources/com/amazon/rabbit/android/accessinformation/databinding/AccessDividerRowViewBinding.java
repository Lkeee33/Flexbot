package com.amazon.rabbit.android.accessinformation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.rabbit.android.accessinformation.R;

/* JADX INFO: loaded from: classes27.dex */
public final class AccessDividerRowViewBinding implements ViewBinding {

    @NonNull
    public final MeridianDivider accessSingleDividerBottom;

    @NonNull
    private final LinearLayout rootView;

    private AccessDividerRowViewBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianDivider meridianDivider) {
        this.rootView = linearLayout;
        this.accessSingleDividerBottom = meridianDivider;
    }

    @NonNull
    public static AccessDividerRowViewBinding bind(@NonNull View view) {
        int i2 = R.id.access_single_divider_bottom;
        MeridianDivider meridianDivider = (MeridianDivider) ViewBindings.findChildViewById(view, i2);
        if (meridianDivider != null) {
            return new AccessDividerRowViewBinding((LinearLayout) view, meridianDivider);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static AccessDividerRowViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AccessDividerRowViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.access_divider_row_view, viewGroup, false);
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
