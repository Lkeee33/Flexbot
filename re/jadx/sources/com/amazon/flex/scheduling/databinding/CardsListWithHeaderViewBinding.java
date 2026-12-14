package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.ui.lists.StickyHeaderRecyclerView;

/* JADX INFO: loaded from: classes23.dex */
public final class CardsListWithHeaderViewBinding implements ViewBinding {

    @NonNull
    public final StickyHeaderRecyclerView listRecycler;

    @NonNull
    private final LinearLayout rootView;

    private CardsListWithHeaderViewBinding(@NonNull LinearLayout linearLayout, @NonNull StickyHeaderRecyclerView stickyHeaderRecyclerView) {
        this.rootView = linearLayout;
        this.listRecycler = stickyHeaderRecyclerView;
    }

    @NonNull
    public static CardsListWithHeaderViewBinding bind(@NonNull View view) {
        int i2 = R.id.list_recycler;
        StickyHeaderRecyclerView stickyHeaderRecyclerView = (StickyHeaderRecyclerView) ViewBindings.findChildViewById(view, i2);
        if (stickyHeaderRecyclerView != null) {
            return new CardsListWithHeaderViewBinding((LinearLayout) view, stickyHeaderRecyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static CardsListWithHeaderViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CardsListWithHeaderViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.cards_list_with_header_view, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
