package com.amazon.rabbit.returns.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.returns.R;

/* JADX INFO: loaded from: classes17.dex */
public final class LayoutInStationScanSectionHeaderBinding implements ViewBinding {

    @NonNull
    public final MeridianText itemType;

    @NonNull
    private final RelativeLayout rootView;

    private LayoutInStationScanSectionHeaderBinding(@NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText) {
        this.rootView = relativeLayout;
        this.itemType = meridianText;
    }

    @NonNull
    public static LayoutInStationScanSectionHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.item_type;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new LayoutInStationScanSectionHeaderBinding((RelativeLayout) view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static LayoutInStationScanSectionHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutInStationScanSectionHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_in_station_scan_section_header, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
