package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.widget.RabbitRadioList;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentOfflineMapsRegionSelectionBinding implements ViewBinding {

    @NonNull
    public final ProgressBar offlineMapsRegionListProgress;

    @NonNull
    public final RabbitRadioList offlineMapsRegionsRadioGroup;

    @NonNull
    private final LinearLayout rootView;

    private FragmentOfflineMapsRegionSelectionBinding(@NonNull LinearLayout linearLayout, @NonNull ProgressBar progressBar, @NonNull RabbitRadioList rabbitRadioList) {
        this.rootView = linearLayout;
        this.offlineMapsRegionListProgress = progressBar;
        this.offlineMapsRegionsRadioGroup = rabbitRadioList;
    }

    @NonNull
    public static FragmentOfflineMapsRegionSelectionBinding bind(@NonNull View view) {
        int i2 = R.id.offline_maps_region_list_progress;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
        if (progressBar != null) {
            i2 = R.id.offline_maps_regions_radio_group;
            RabbitRadioList rabbitRadioList = (RabbitRadioList) ViewBindings.findChildViewById(view, i2);
            if (rabbitRadioList != null) {
                return new FragmentOfflineMapsRegionSelectionBinding((LinearLayout) view, progressBar, rabbitRadioList);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentOfflineMapsRegionSelectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentOfflineMapsRegionSelectionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_offline_maps_region_selection, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
