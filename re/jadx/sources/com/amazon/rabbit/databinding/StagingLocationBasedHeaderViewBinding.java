package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class StagingLocationBasedHeaderViewBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText stagingHeaderNumberText;

    @NonNull
    public final MeridianText stagingHeaderTitleText;

    private StagingLocationBasedHeaderViewBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.stagingHeaderNumberText = meridianText;
        this.stagingHeaderTitleText = meridianText2;
    }

    @NonNull
    public static StagingLocationBasedHeaderViewBinding bind(@NonNull View view) {
        int i2 = R.id.staging_header_number_text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.staging_header_title_text;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new StagingLocationBasedHeaderViewBinding((LinearLayout) view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static StagingLocationBasedHeaderViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static StagingLocationBasedHeaderViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.staging_location_based_header_view, viewGroup, false);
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
