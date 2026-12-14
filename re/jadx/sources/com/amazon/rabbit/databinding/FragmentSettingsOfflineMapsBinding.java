package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.widget.SettingNavigationRowView;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentSettingsOfflineMapsBinding implements ViewBinding {

    @NonNull
    public final SettingNavigationRowView offlineMapsDownloadRowView;

    @NonNull
    public final LinearLayout offlineMapsFragmentLayout;

    @NonNull
    public final SettingNavigationRowView offlineMapsViewDownloadedRowView;

    @NonNull
    private final LinearLayout rootView;

    private FragmentSettingsOfflineMapsBinding(@NonNull LinearLayout linearLayout, @NonNull SettingNavigationRowView settingNavigationRowView, @NonNull LinearLayout linearLayout2, @NonNull SettingNavigationRowView settingNavigationRowView2) {
        this.rootView = linearLayout;
        this.offlineMapsDownloadRowView = settingNavigationRowView;
        this.offlineMapsFragmentLayout = linearLayout2;
        this.offlineMapsViewDownloadedRowView = settingNavigationRowView2;
    }

    @NonNull
    public static FragmentSettingsOfflineMapsBinding bind(@NonNull View view) {
        int i2 = R.id.offline_maps_download_row_view;
        SettingNavigationRowView settingNavigationRowView = (SettingNavigationRowView) ViewBindings.findChildViewById(view, i2);
        if (settingNavigationRowView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i3 = R.id.offline_maps_view_downloaded_row_view;
            SettingNavigationRowView settingNavigationRowView2 = (SettingNavigationRowView) ViewBindings.findChildViewById(view, i3);
            if (settingNavigationRowView2 != null) {
                return new FragmentSettingsOfflineMapsBinding(linearLayout, settingNavigationRowView, linearLayout, settingNavigationRowView2);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentSettingsOfflineMapsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentSettingsOfflineMapsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_settings_offline_maps, viewGroup, false);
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
