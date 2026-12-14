package com.amazon.rabbit.android.unifiedpickups.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.unifiedpickups.R;

/* JADX INFO: loaded from: classes12.dex */
public final class RowPickupPhotosBinding implements ViewBinding {

    @NonNull
    public final GridLayout photoGridContainer;

    @NonNull
    private final GridLayout rootView;

    private RowPickupPhotosBinding(@NonNull GridLayout gridLayout, @NonNull GridLayout gridLayout2) {
        this.rootView = gridLayout;
        this.photoGridContainer = gridLayout2;
    }

    @NonNull
    public static RowPickupPhotosBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        GridLayout gridLayout = (GridLayout) view;
        return new RowPickupPhotosBinding(gridLayout, gridLayout);
    }

    @NonNull
    public static RowPickupPhotosBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowPickupPhotosBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_pickup_photos, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public GridLayout getRoot() {
        return this.rootView;
    }
}
