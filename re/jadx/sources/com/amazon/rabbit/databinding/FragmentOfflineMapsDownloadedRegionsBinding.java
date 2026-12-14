package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.shared.databinding.SubheaderBinding;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentOfflineMapsDownloadedRegionsBinding implements ViewBinding {

    @NonNull
    public final ListView downloadedRegionsList;

    @NonNull
    public final ProgressBar offlineMapsDownloadedRegionListProgress;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final SubheaderBinding subheaderview;

    @NonNull
    public final Button submitDeleteButton;

    private FragmentOfflineMapsDownloadedRegionsBinding(@NonNull RelativeLayout relativeLayout, @NonNull ListView listView, @NonNull ProgressBar progressBar, @NonNull SubheaderBinding subheaderBinding, @NonNull Button button) {
        this.rootView = relativeLayout;
        this.downloadedRegionsList = listView;
        this.offlineMapsDownloadedRegionListProgress = progressBar;
        this.subheaderview = subheaderBinding;
        this.submitDeleteButton = button;
    }

    @NonNull
    public static FragmentOfflineMapsDownloadedRegionsBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.downloaded_regions_list;
        ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
        if (listView != null) {
            i2 = R.id.offline_maps_downloaded_region_list_progress;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
            if (progressBar != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.subheaderview))) != null) {
                SubheaderBinding subheaderBindingBind = SubheaderBinding.bind(viewFindChildViewById);
                i2 = R.id.submit_delete_button;
                Button button = (Button) ViewBindings.findChildViewById(view, i2);
                if (button != null) {
                    return new FragmentOfflineMapsDownloadedRegionsBinding((RelativeLayout) view, listView, progressBar, subheaderBindingBind, button);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentOfflineMapsDownloadedRegionsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentOfflineMapsDownloadedRegionsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_offline_maps_downloaded_regions, viewGroup, false);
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
