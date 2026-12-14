package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.itinerary.R;
import com.google.android.flexbox.FlexboxLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class RowItineraryContainerHeaderBinding implements ViewBinding {

    @NonNull
    public final FlexboxLayout containerHeaderBadgeContainer;

    @NonNull
    private final FlexboxLayout rootView;

    private RowItineraryContainerHeaderBinding(@NonNull FlexboxLayout flexboxLayout, @NonNull FlexboxLayout flexboxLayout2) {
        this.rootView = flexboxLayout;
        this.containerHeaderBadgeContainer = flexboxLayout2;
    }

    @NonNull
    public static RowItineraryContainerHeaderBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FlexboxLayout flexboxLayout = (FlexboxLayout) view;
        return new RowItineraryContainerHeaderBinding(flexboxLayout, flexboxLayout);
    }

    @NonNull
    public static RowItineraryContainerHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowItineraryContainerHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_itinerary_container_header, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FlexboxLayout getRoot() {
        return this.rootView;
    }
}
