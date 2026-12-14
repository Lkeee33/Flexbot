package com.amazon.rabbit.android.forwardnode.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.forwardnode.R;

/* JADX INFO: loaded from: classes5.dex */
public final class ViewFetchWalkerRouteBinding implements ViewBinding {

    @NonNull
    public final MeridianText fetchingRouteMessage;

    @NonNull
    private final View rootView;

    private ViewFetchWalkerRouteBinding(@NonNull View view, @NonNull MeridianText meridianText) {
        this.rootView = view;
        this.fetchingRouteMessage = meridianText;
    }

    @NonNull
    public static ViewFetchWalkerRouteBinding bind(@NonNull View view) {
        int i2 = R.id.fetching_route_message;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new ViewFetchWalkerRouteBinding(view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewFetchWalkerRouteBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_fetch_walker_route, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
