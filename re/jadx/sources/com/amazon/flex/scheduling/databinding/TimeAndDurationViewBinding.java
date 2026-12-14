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
public final class TimeAndDurationViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText checkInTimeView;

    @NonNull
    public final MeridianText offerTimeWindow;

    @NonNull
    public final MeridianText previousOfferTimeWindow;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText stemInTimeView;

    private TimeAndDurationViewBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4) {
        this.rootView = linearLayout;
        this.checkInTimeView = meridianText;
        this.offerTimeWindow = meridianText2;
        this.previousOfferTimeWindow = meridianText3;
        this.stemInTimeView = meridianText4;
    }

    @NonNull
    public static TimeAndDurationViewBinding bind(@NonNull View view) {
        int i2 = R.id.check_in_time_view;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.offer_time_window;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.previous_offer_time_window;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    i2 = R.id.stem_in_time_view;
                    MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText4 != null) {
                        return new TimeAndDurationViewBinding((LinearLayout) view, meridianText, meridianText2, meridianText3, meridianText4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static TimeAndDurationViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TimeAndDurationViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.time_and_duration_view, viewGroup, false);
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
