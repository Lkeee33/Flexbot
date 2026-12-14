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
public final class FragmentLegalBinding implements ViewBinding {

    @NonNull
    public final SettingNavigationRowView legalAdditionalTermsButton;

    @NonNull
    public final LinearLayout legalFragmentLayout;

    @NonNull
    public final SettingNavigationRowView legalTosButton;

    @NonNull
    private final LinearLayout rootView;

    private FragmentLegalBinding(@NonNull LinearLayout linearLayout, @NonNull SettingNavigationRowView settingNavigationRowView, @NonNull LinearLayout linearLayout2, @NonNull SettingNavigationRowView settingNavigationRowView2) {
        this.rootView = linearLayout;
        this.legalAdditionalTermsButton = settingNavigationRowView;
        this.legalFragmentLayout = linearLayout2;
        this.legalTosButton = settingNavigationRowView2;
    }

    @NonNull
    public static FragmentLegalBinding bind(@NonNull View view) {
        int i2 = R.id.legal_additional_terms_button;
        SettingNavigationRowView settingNavigationRowView = (SettingNavigationRowView) ViewBindings.findChildViewById(view, i2);
        if (settingNavigationRowView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i3 = R.id.legal_tos_button;
            SettingNavigationRowView settingNavigationRowView2 = (SettingNavigationRowView) ViewBindings.findChildViewById(view, i3);
            if (settingNavigationRowView2 != null) {
                return new FragmentLegalBinding(linearLayout, settingNavigationRowView, linearLayout, settingNavigationRowView2);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentLegalBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentLegalBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_legal, viewGroup, false);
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
