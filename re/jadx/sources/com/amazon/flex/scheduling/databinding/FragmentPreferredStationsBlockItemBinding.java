package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.checkbox.MeridianCheckbox;

/* JADX INFO: loaded from: classes23.dex */
public final class FragmentPreferredStationsBlockItemBinding implements ViewBinding {

    @NonNull
    private final MeridianCheckbox rootView;

    @NonNull
    public final MeridianCheckbox stationAreaCheckboxButton;

    private FragmentPreferredStationsBlockItemBinding(@NonNull MeridianCheckbox meridianCheckbox, @NonNull MeridianCheckbox meridianCheckbox2) {
        this.rootView = meridianCheckbox;
        this.stationAreaCheckboxButton = meridianCheckbox2;
    }

    @NonNull
    public static FragmentPreferredStationsBlockItemBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianCheckbox meridianCheckbox = (MeridianCheckbox) view;
        return new FragmentPreferredStationsBlockItemBinding(meridianCheckbox, meridianCheckbox);
    }

    @NonNull
    public static FragmentPreferredStationsBlockItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentPreferredStationsBlockItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_preferred_stations_block_item, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianCheckbox getRoot() {
        return this.rootView;
    }
}
