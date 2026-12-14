package com.amazon.rabbit.androidPokedexLibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.rabbit.androidPokedexLibrary.R;

/* JADX INFO: loaded from: classes14.dex */
public final class AlmCompletedIconBinding implements ViewBinding {

    @NonNull
    private final MeridianIcon rootView;

    private AlmCompletedIconBinding(@NonNull MeridianIcon meridianIcon) {
        this.rootView = meridianIcon;
    }

    @NonNull
    public static AlmCompletedIconBinding bind(@NonNull View view) {
        if (view != null) {
            return new AlmCompletedIconBinding((MeridianIcon) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static AlmCompletedIconBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AlmCompletedIconBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.alm_completed_icon, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianIcon getRoot() {
        return this.rootView;
    }
}
