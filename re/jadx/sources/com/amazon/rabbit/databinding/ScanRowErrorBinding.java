package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ScanRowErrorBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final PackageBubbleRemovedBinding scanRowErrorPackage;

    @NonNull
    public final TextView scanRowErrorTitle;

    private ScanRowErrorBinding(@NonNull RelativeLayout relativeLayout, @NonNull PackageBubbleRemovedBinding packageBubbleRemovedBinding, @NonNull TextView textView) {
        this.rootView = relativeLayout;
        this.scanRowErrorPackage = packageBubbleRemovedBinding;
        this.scanRowErrorTitle = textView;
    }

    @NonNull
    public static ScanRowErrorBinding bind(@NonNull View view) {
        int i2 = R.id.scan_row_error_package;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            PackageBubbleRemovedBinding packageBubbleRemovedBindingBind = PackageBubbleRemovedBinding.bind(viewFindChildViewById);
            int i3 = R.id.scan_row_error_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
            if (textView != null) {
                return new ScanRowErrorBinding((RelativeLayout) view, packageBubbleRemovedBindingBind, textView);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ScanRowErrorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ScanRowErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_row_error, viewGroup, false);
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
