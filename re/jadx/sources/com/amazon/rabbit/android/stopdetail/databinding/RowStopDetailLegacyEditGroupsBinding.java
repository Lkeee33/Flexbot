package com.amazon.rabbit.android.stopdetail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.stopdetail.R;

/* JADX INFO: loaded from: classes11.dex */
public final class RowStopDetailLegacyEditGroupsBinding implements ViewBinding {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final MeridianText stopDetailLegacyManageLocationsButton;

    private RowStopDetailLegacyEditGroupsBinding(@NonNull FrameLayout frameLayout, @NonNull MeridianText meridianText) {
        this.rootView = frameLayout;
        this.stopDetailLegacyManageLocationsButton = meridianText;
    }

    @NonNull
    public static RowStopDetailLegacyEditGroupsBinding bind(@NonNull View view) {
        int i2 = R.id.stop_detail_legacy_manage_locations_button;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new RowStopDetailLegacyEditGroupsBinding((FrameLayout) view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowStopDetailLegacyEditGroupsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowStopDetailLegacyEditGroupsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_stop_detail_legacy_edit_groups, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
