package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class InstantOffersItineraryStopInfoBinding implements ViewBinding {

    @NonNull
    public final MeridianText ioItineraryStopAddress;

    @NonNull
    public final MeridianText ioItineraryStopDetailsAvailableLater;

    @NonNull
    public final MeridianText ioItineraryStopEstimatedTimeDistance;

    @NonNull
    public final MeridianText ioItineraryStopName;

    @NonNull
    public final MeridianText ioItineraryStopNumber;

    @NonNull
    public final MeridianText ioItineraryStopType;

    @NonNull
    private final LinearLayout rootView;

    private InstantOffersItineraryStopInfoBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4, @NonNull MeridianText meridianText5, @NonNull MeridianText meridianText6) {
        this.rootView = linearLayout;
        this.ioItineraryStopAddress = meridianText;
        this.ioItineraryStopDetailsAvailableLater = meridianText2;
        this.ioItineraryStopEstimatedTimeDistance = meridianText3;
        this.ioItineraryStopName = meridianText4;
        this.ioItineraryStopNumber = meridianText5;
        this.ioItineraryStopType = meridianText6;
    }

    @NonNull
    public static InstantOffersItineraryStopInfoBinding bind(@NonNull View view) {
        int i2 = R.id.io_itinerary_stop_address;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.io_itinerary_stop_details_available_later;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.io_itinerary_stop_estimated_time_distance;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    i2 = R.id.io_itinerary_stop_name;
                    MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText4 != null) {
                        i2 = R.id.io_itinerary_stop_number;
                        MeridianText meridianText5 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText5 != null) {
                            i2 = R.id.io_itinerary_stop_type;
                            MeridianText meridianText6 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText6 != null) {
                                return new InstantOffersItineraryStopInfoBinding((LinearLayout) view, meridianText, meridianText2, meridianText3, meridianText4, meridianText5, meridianText6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static InstantOffersItineraryStopInfoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static InstantOffersItineraryStopInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.instant_offers_itinerary_stop_info, viewGroup, false);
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
