package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ActivityNoAvailableRouteBinding implements ViewBinding {

    @NonNull
    public final MeridianButton noRouteConfirmationButton;

    @NonNull
    private final RelativeLayout rootView;

    private ActivityNoAvailableRouteBinding(@NonNull RelativeLayout relativeLayout, @NonNull MeridianButton meridianButton) {
        this.rootView = relativeLayout;
        this.noRouteConfirmationButton = meridianButton;
    }

    @NonNull
    public static ActivityNoAvailableRouteBinding bind(@NonNull View view) {
        int i2 = R.id.no_route_confirmation_button;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            return new ActivityNoAvailableRouteBinding((RelativeLayout) view, meridianButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ActivityNoAvailableRouteBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityNoAvailableRouteBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_no_available_route, viewGroup, false);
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
