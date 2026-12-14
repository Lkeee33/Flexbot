package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rabbit.android.shared.view.SpotlightWidget;

/* JADX INFO: loaded from: classes11.dex */
public final class DialogSpotlightBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final RelativeLayout spotlightBackground;

    @NonNull
    public final SpotlightWidget spotlightLayout;

    private DialogSpotlightBinding(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull SpotlightWidget spotlightWidget) {
        this.rootView = relativeLayout;
        this.spotlightBackground = relativeLayout2;
        this.spotlightLayout = spotlightWidget;
    }

    @NonNull
    public static DialogSpotlightBinding bind(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i2 = R.id.spotlight_layout;
        SpotlightWidget spotlightWidget = (SpotlightWidget) ViewBindings.findChildViewById(view, i2);
        if (spotlightWidget != null) {
            return new DialogSpotlightBinding(relativeLayout, relativeLayout, spotlightWidget);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogSpotlightBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSpotlightBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_spotlight, viewGroup, false);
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
