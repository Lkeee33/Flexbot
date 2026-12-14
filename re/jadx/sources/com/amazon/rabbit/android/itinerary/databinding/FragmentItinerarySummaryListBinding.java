package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentItinerarySummaryListBinding implements ViewBinding {

    @NonNull
    public final ListView itineraryListView;

    @NonNull
    private final ListView rootView;

    private FragmentItinerarySummaryListBinding(@NonNull ListView listView, @NonNull ListView listView2) {
        this.rootView = listView;
        this.itineraryListView = listView2;
    }

    @NonNull
    public static FragmentItinerarySummaryListBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ListView listView = (ListView) view;
        return new FragmentItinerarySummaryListBinding(listView, listView);
    }

    @NonNull
    public static FragmentItinerarySummaryListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentItinerarySummaryListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_itinerary_summary_list, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ListView getRoot() {
        return this.rootView;
    }
}
