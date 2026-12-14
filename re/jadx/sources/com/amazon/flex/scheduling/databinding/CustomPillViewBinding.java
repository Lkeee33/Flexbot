package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;

/* JADX INFO: loaded from: classes23.dex */
public final class CustomPillViewBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView offerPillIcon;

    @NonNull
    public final LinearLayout offerPillLayout;

    @NonNull
    public final MeridianText offerPillText;

    @NonNull
    private final LinearLayout rootView;

    private CustomPillViewBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.offerPillIcon = appCompatImageView;
        this.offerPillLayout = linearLayout2;
        this.offerPillText = meridianText;
    }

    @NonNull
    public static CustomPillViewBinding bind(@NonNull View view) {
        int i2 = R.id.offer_pill_icon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
        if (appCompatImageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i3 = R.id.offer_pill_text;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i3);
            if (meridianText != null) {
                return new CustomPillViewBinding(linearLayout, appCompatImageView, linearLayout, meridianText);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static CustomPillViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CustomPillViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_pill_view, viewGroup, false);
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
