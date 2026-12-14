package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.card.MeridianCard;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewRouteInjectionListCardBinding implements ViewBinding {

    @NonNull
    private final MeridianCard rootView;

    @NonNull
    public final MeridianText routeInjectionListBody;

    @NonNull
    public final MeridianText routeInjectionListTitle;

    private ViewRouteInjectionListCardBinding(@NonNull MeridianCard meridianCard, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = meridianCard;
        this.routeInjectionListBody = meridianText;
        this.routeInjectionListTitle = meridianText2;
    }

    @NonNull
    public static ViewRouteInjectionListCardBinding bind(@NonNull View view) {
        int i2 = R.id.route_injection_list_body;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.route_injection_list_title;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new ViewRouteInjectionListCardBinding((MeridianCard) view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewRouteInjectionListCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewRouteInjectionListCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_route_injection_list_card, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianCard getRoot() {
        return this.rootView;
    }
}
