package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rabbit.android.presentation.view.HeaderFooterRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentCompletedStopBinding implements ViewBinding {

    @NonNull
    private final HeaderFooterRecyclerView rootView;

    @NonNull
    public final HeaderFooterRecyclerView stopPackageGrid;

    private FragmentCompletedStopBinding(@NonNull HeaderFooterRecyclerView headerFooterRecyclerView, @NonNull HeaderFooterRecyclerView headerFooterRecyclerView2) {
        this.rootView = headerFooterRecyclerView;
        this.stopPackageGrid = headerFooterRecyclerView2;
    }

    @NonNull
    public static FragmentCompletedStopBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HeaderFooterRecyclerView headerFooterRecyclerView = (HeaderFooterRecyclerView) view;
        return new FragmentCompletedStopBinding(headerFooterRecyclerView, headerFooterRecyclerView);
    }

    @NonNull
    public static FragmentCompletedStopBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentCompletedStopBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_completed_stop, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public HeaderFooterRecyclerView getRoot() {
        return this.rootView;
    }
}
