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
import com.amazon.meridian.text.MeridianText;

/* JADX INFO: loaded from: classes23.dex */
public final class InstantOffersAccessPointInfoStationInfoViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText offerAvailability;

    @NonNull
    private final LinearLayout rootView;

    private InstantOffersAccessPointInfoStationInfoViewBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.offerAvailability = meridianText;
    }

    @NonNull
    public static InstantOffersAccessPointInfoStationInfoViewBinding bind(@NonNull View view) {
        int i2 = R.id.offer_availability;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new InstantOffersAccessPointInfoStationInfoViewBinding((LinearLayout) view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static InstantOffersAccessPointInfoStationInfoViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static InstantOffersAccessPointInfoStationInfoViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.instant_offers_access_point_info_station_info_view, viewGroup, false);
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
