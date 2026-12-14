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
public final class OfferBadgeStatusViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText offerBadgeMessage;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final AppCompatImageView statusBadgeIcon;

    private OfferBadgeStatusViewBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull AppCompatImageView appCompatImageView) {
        this.rootView = linearLayout;
        this.offerBadgeMessage = meridianText;
        this.statusBadgeIcon = appCompatImageView;
    }

    @NonNull
    public static OfferBadgeStatusViewBinding bind(@NonNull View view) {
        int i2 = R.id.offer_badge_message;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.status_badge_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
            if (appCompatImageView != null) {
                return new OfferBadgeStatusViewBinding((LinearLayout) view, meridianText, appCompatImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static OfferBadgeStatusViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OfferBadgeStatusViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.offer_badge_status_view, viewGroup, false);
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
