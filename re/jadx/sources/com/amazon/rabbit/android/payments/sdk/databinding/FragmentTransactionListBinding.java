package com.amazon.rabbit.android.payments.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.payments.sdk.R;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentTransactionListBinding implements ViewBinding {

    @NonNull
    public final ListView itinerarySummaryCodTransactionList;

    @NonNull
    private final ListView rootView;

    private FragmentTransactionListBinding(@NonNull ListView listView, @NonNull ListView listView2) {
        this.rootView = listView;
        this.itinerarySummaryCodTransactionList = listView2;
    }

    @NonNull
    public static FragmentTransactionListBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ListView listView = (ListView) view;
        return new FragmentTransactionListBinding(listView, listView);
    }

    @NonNull
    public static FragmentTransactionListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentTransactionListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_transaction_list, viewGroup, false);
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
