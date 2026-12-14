package com.amazon.rabbit.android.lasthundredyards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.lasthundredyards.R;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentMapBinding implements ViewBinding {

    @NonNull
    public final FrameLayout mapFragmentHolder;

    @NonNull
    public final FrameLayout mapFragmentParent;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final FrameLayout routingFragmentHolder;

    private FragmentMapBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull FrameLayout frameLayout4) {
        this.rootView = frameLayout;
        this.mapFragmentHolder = frameLayout2;
        this.mapFragmentParent = frameLayout3;
        this.routingFragmentHolder = frameLayout4;
    }

    @NonNull
    public static FragmentMapBinding bind(@NonNull View view) {
        int i2 = R.id.map_fragment_holder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            FrameLayout frameLayout2 = (FrameLayout) view;
            int i3 = R.id.routing_fragment_holder;
            FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i3);
            if (frameLayout3 != null) {
                return new FragmentMapBinding(frameLayout2, frameLayout, frameLayout2, frameLayout3);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentMapBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentMapBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_map, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
