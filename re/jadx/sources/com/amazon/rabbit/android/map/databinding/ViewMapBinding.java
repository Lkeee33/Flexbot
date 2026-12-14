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
public final class ViewMapBinding implements ViewBinding {

    @NonNull
    public final FrameLayout mapFragmentContainer;

    @NonNull
    private final View rootView;

    private ViewMapBinding(@NonNull View view, @NonNull FrameLayout frameLayout) {
        this.rootView = view;
        this.mapFragmentContainer = frameLayout;
    }

    @NonNull
    public static ViewMapBinding bind(@NonNull View view) {
        int i2 = R.id.map_fragment_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            return new ViewMapBinding(view, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewMapBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_map, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
