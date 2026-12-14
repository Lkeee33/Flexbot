package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.radiobutton.MeridianRadioButton;

/* JADX INFO: loaded from: classes23.dex */
public final class ServiceAreaListItemViewBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final LinearLayout serviceAreaContainer;

    @NonNull
    public final MeridianRadioButton serviceAreaRadioButton;

    private ServiceAreaListItemViewBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull MeridianRadioButton meridianRadioButton) {
        this.rootView = linearLayout;
        this.serviceAreaContainer = linearLayout2;
        this.serviceAreaRadioButton = meridianRadioButton;
    }

    @NonNull
    public static ServiceAreaListItemViewBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.service_area_radio_button;
        MeridianRadioButton meridianRadioButton = (MeridianRadioButton) ViewBindings.findChildViewById(view, i2);
        if (meridianRadioButton != null) {
            return new ServiceAreaListItemViewBinding(linearLayout, linearLayout, meridianRadioButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ServiceAreaListItemViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ServiceAreaListItemViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.service_area_list_item_view, viewGroup, false);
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
