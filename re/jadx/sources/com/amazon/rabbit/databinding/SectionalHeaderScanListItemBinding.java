package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class SectionalHeaderScanListItemBinding implements ViewBinding {

    @NonNull
    private final MeridianText rootView;

    @NonNull
    public final MeridianText sectionalHeaderItemText;

    private SectionalHeaderScanListItemBinding(@NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = meridianText;
        this.sectionalHeaderItemText = meridianText2;
    }

    @NonNull
    public static SectionalHeaderScanListItemBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianText meridianText = (MeridianText) view;
        return new SectionalHeaderScanListItemBinding(meridianText, meridianText);
    }

    @NonNull
    public static SectionalHeaderScanListItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SectionalHeaderScanListItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.sectional_header_scan_list_item, viewGroup, false);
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
