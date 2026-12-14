package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ItineraryToggleButtonBinding implements ViewBinding {

    @NonNull
    public final MeridianButton itineraryToggle;

    @NonNull
    private final MeridianButton rootView;

    private ItineraryToggleButtonBinding(@NonNull MeridianButton meridianButton, @NonNull MeridianButton meridianButton2) {
        this.rootView = meridianButton;
        this.itineraryToggle = meridianButton2;
    }

    @NonNull
    public static ItineraryToggleButtonBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianButton meridianButton = (MeridianButton) view;
        return new ItineraryToggleButtonBinding(meridianButton, meridianButton);
    }

    @NonNull
    public static ItineraryToggleButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItineraryToggleButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_toggle_button, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianButton getRoot() {
        return this.rootView;
    }
}
