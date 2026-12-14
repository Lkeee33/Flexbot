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
public final class PackageCountItemBinding implements ViewBinding {

    @NonNull
    public final MeridianText packageCountItemText;

    @NonNull
    private final MeridianText rootView;

    private PackageCountItemBinding(@NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = meridianText;
        this.packageCountItemText = meridianText2;
    }

    @NonNull
    public static PackageCountItemBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianText meridianText = (MeridianText) view;
        return new PackageCountItemBinding(meridianText, meridianText);
    }

    @NonNull
    public static PackageCountItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackageCountItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.package_count_item, viewGroup, false);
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
