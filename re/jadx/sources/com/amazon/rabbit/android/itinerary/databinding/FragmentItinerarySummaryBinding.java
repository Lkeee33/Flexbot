package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentItinerarySummaryBinding implements ViewBinding {

    @NonNull
    public final FrameLayout itinerarySummaryFragment;

    @NonNull
    private final FrameLayout rootView;

    private FragmentItinerarySummaryBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.itinerarySummaryFragment = frameLayout2;
    }

    @NonNull
    public static FragmentItinerarySummaryBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new FragmentItinerarySummaryBinding(frameLayout, frameLayout);
    }

    @NonNull
    public static FragmentItinerarySummaryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentItinerarySummaryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_itinerary_summary, viewGroup, false);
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
