package com.amazon.rabbit.android.map.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.map.R;

/* JADX INFO: loaded from: classes28.dex */
public final class ViewRoutingBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final FrameLayout routingFragmentHolder;

    private ViewRoutingBinding(@NonNull View view, @NonNull FrameLayout frameLayout) {
        this.rootView = view;
        this.routingFragmentHolder = frameLayout;
    }

    @NonNull
    public static ViewRoutingBinding bind(@NonNull View view) {
        int i2 = R.id.routing_fragment_holder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            return new ViewRoutingBinding(view, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewRoutingBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_routing, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
