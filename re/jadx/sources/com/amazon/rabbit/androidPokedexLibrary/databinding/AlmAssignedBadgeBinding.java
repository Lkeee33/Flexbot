package com.amazon.rabbit.androidPokedexLibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.androidPokedexLibrary.R;
import com.amazon.rds.pillbadge.RDSPillBadge;

/* JADX INFO: loaded from: classes14.dex */
public final class AlmAssignedBadgeBinding implements ViewBinding {

    @NonNull
    private final RDSPillBadge rootView;

    private AlmAssignedBadgeBinding(@NonNull RDSPillBadge rDSPillBadge) {
        this.rootView = rDSPillBadge;
    }

    @NonNull
    public static AlmAssignedBadgeBinding bind(@NonNull View view) {
        if (view != null) {
            return new AlmAssignedBadgeBinding((RDSPillBadge) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static AlmAssignedBadgeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AlmAssignedBadgeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.alm_assigned_badge, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RDSPillBadge getRoot() {
        return this.rootView;
    }
}
