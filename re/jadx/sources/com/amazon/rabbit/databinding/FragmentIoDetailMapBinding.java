package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentIoDetailMapBinding implements ViewBinding {

    @NonNull
    public final FrameLayout fragmentIoDetailMap;

    @NonNull
    private final FrameLayout rootView;

    private FragmentIoDetailMapBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.fragmentIoDetailMap = frameLayout2;
    }

    @NonNull
    public static FragmentIoDetailMapBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new FragmentIoDetailMapBinding(frameLayout, frameLayout);
    }

    @NonNull
    public static FragmentIoDetailMapBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentIoDetailMapBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_io_detail_map, viewGroup, false);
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
