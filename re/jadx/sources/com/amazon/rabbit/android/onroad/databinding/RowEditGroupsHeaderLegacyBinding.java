package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.R;

/* JADX INFO: loaded from: classes8.dex */
public final class RowEditGroupsHeaderLegacyBinding implements ViewBinding {

    @NonNull
    public final MeridianText editGroupsHeaderText;

    @NonNull
    private final MeridianText rootView;

    private RowEditGroupsHeaderLegacyBinding(@NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = meridianText;
        this.editGroupsHeaderText = meridianText2;
    }

    @NonNull
    public static RowEditGroupsHeaderLegacyBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianText meridianText = (MeridianText) view;
        return new RowEditGroupsHeaderLegacyBinding(meridianText, meridianText);
    }

    @NonNull
    public static RowEditGroupsHeaderLegacyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowEditGroupsHeaderLegacyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_edit_groups_header_legacy, viewGroup, false);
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
