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
import com.amazon.flex.scheduling.offers.cards.presentation.badges.CustomPillView;

/* JADX INFO: loaded from: classes23.dex */
public final class VegasLabelBadgeAndIconBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView badgeIcon;

    @NonNull
    public final CustomPillView badgePill;

    @NonNull
    private final LinearLayout rootView;

    private VegasLabelBadgeAndIconBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull CustomPillView customPillView) {
        this.rootView = linearLayout;
        this.badgeIcon = appCompatImageView;
        this.badgePill = customPillView;
    }

    @NonNull
    public static VegasLabelBadgeAndIconBinding bind(@NonNull View view) {
        int i2 = R.id.badge_icon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
        if (appCompatImageView != null) {
            i2 = R.id.badge_pill;
            CustomPillView customPillView = (CustomPillView) ViewBindings.findChildViewById(view, i2);
            if (customPillView != null) {
                return new VegasLabelBadgeAndIconBinding((LinearLayout) view, appCompatImageView, customPillView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static VegasLabelBadgeAndIconBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static VegasLabelBadgeAndIconBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.vegas_label_badge_and_icon, viewGroup, false);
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
