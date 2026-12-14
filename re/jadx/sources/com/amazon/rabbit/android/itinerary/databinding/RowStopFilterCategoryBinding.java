package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class RowStopFilterCategoryBinding implements ViewBinding {

    @NonNull
    public final MeridianButton filterCategoryButton;

    @NonNull
    private final MeridianButton rootView;

    private RowStopFilterCategoryBinding(@NonNull MeridianButton meridianButton, @NonNull MeridianButton meridianButton2) {
        this.rootView = meridianButton;
        this.filterCategoryButton = meridianButton2;
    }

    @NonNull
    public static RowStopFilterCategoryBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianButton meridianButton = (MeridianButton) view;
        return new RowStopFilterCategoryBinding(meridianButton, meridianButton);
    }

    @NonNull
    public static RowStopFilterCategoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowStopFilterCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_stop_filter_category, viewGroup, false);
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
