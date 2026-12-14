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
public final class PvdItemBinding implements ViewBinding {

    @NonNull
    public final TextView pvdPackageScannableId;

    @NonNull
    public final RelativeLayout pvdPartialDeliveryItemView;

    @NonNull
    private final RelativeLayout rootView;

    private PvdItemBinding(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.pvdPackageScannableId = textView;
        this.pvdPartialDeliveryItemView = relativeLayout2;
    }

    @NonNull
    public static PvdItemBinding bind(@NonNull View view) {
        int i2 = R.id.pvd_package_scannable_id;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new PvdItemBinding(relativeLayout, textView, relativeLayout);
    }

    @NonNull
    public static PvdItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PvdItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.pvd_item, viewGroup, false);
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
