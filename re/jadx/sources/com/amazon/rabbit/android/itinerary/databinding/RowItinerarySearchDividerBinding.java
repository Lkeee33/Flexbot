package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class RowItinerarySearchDividerBinding implements ViewBinding {

    @NonNull
    private final MeridianDivider rootView;

    private RowItinerarySearchDividerBinding(@NonNull MeridianDivider meridianDivider) {
        this.rootView = meridianDivider;
    }

    @NonNull
    public static RowItinerarySearchDividerBinding bind(@NonNull View view) {
        if (view != null) {
            return new RowItinerarySearchDividerBinding((MeridianDivider) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static RowItinerarySearchDividerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowItinerarySearchDividerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_itinerary_search_divider, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianDivider getRoot() {
        return this.rootView;
    }
}
