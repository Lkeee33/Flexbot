package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ActivityItineraryBinding implements ViewBinding {

    @NonNull
    public final FrameLayout activityFrameLayout;

    @NonNull
    public final FrameLayout itineraryListFragmentContainer;

    @NonNull
    public final FrameLayout itineraryMapFragmentContainer;

    @NonNull
    public final FrameLayout itinerarySummaryFragmentContainer;

    @NonNull
    private final FrameLayout rootView;

    private ActivityItineraryBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull FrameLayout frameLayout4, @NonNull FrameLayout frameLayout5) {
        this.rootView = frameLayout;
        this.activityFrameLayout = frameLayout2;
        this.itineraryListFragmentContainer = frameLayout3;
        this.itineraryMapFragmentContainer = frameLayout4;
        this.itinerarySummaryFragmentContainer = frameLayout5;
    }

    @NonNull
    public static ActivityItineraryBinding bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i2 = R.id.itinerary_list_fragment_container;
        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout2 != null) {
            i2 = R.id.itinerary_map_fragment_container;
            FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
            if (frameLayout3 != null) {
                i2 = R.id.itinerary_summary_fragment_container;
                FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                if (frameLayout4 != null) {
                    return new ActivityItineraryBinding(frameLayout, frameLayout, frameLayout2, frameLayout3, frameLayout4);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ActivityItineraryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityItineraryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_itinerary, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
