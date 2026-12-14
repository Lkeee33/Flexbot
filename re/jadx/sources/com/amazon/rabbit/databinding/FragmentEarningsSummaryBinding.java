package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.HeaderRecyclerView;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentEarningsSummaryBinding implements ViewBinding {

    @NonNull
    public final TextView earningsSummaryLoadFailure;

    @NonNull
    public final ProgressBar earningsSummaryLoadIndicator;

    @NonNull
    public final HeaderRecyclerView earningsSummaryRecycler;

    @NonNull
    public final SwipeRefreshLayout earningsSummarySwipeRefresh;

    @NonNull
    private final FrameLayout rootView;

    private FragmentEarningsSummaryBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull ProgressBar progressBar, @NonNull HeaderRecyclerView headerRecyclerView, @NonNull SwipeRefreshLayout swipeRefreshLayout) {
        this.rootView = frameLayout;
        this.earningsSummaryLoadFailure = textView;
        this.earningsSummaryLoadIndicator = progressBar;
        this.earningsSummaryRecycler = headerRecyclerView;
        this.earningsSummarySwipeRefresh = swipeRefreshLayout;
    }

    @NonNull
    public static FragmentEarningsSummaryBinding bind(@NonNull View view) {
        int i2 = R.id.earnings_summary_load_failure;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.earnings_summary_load_indicator;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
            if (progressBar != null) {
                i2 = R.id.earnings_summary_recycler;
                HeaderRecyclerView headerRecyclerView = (HeaderRecyclerView) ViewBindings.findChildViewById(view, i2);
                if (headerRecyclerView != null) {
                    i2 = R.id.earnings_summary_swipe_refresh;
                    SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(view, i2);
                    if (swipeRefreshLayout != null) {
                        return new FragmentEarningsSummaryBinding((FrameLayout) view, textView, progressBar, headerRecyclerView, swipeRefreshLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentEarningsSummaryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentEarningsSummaryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_earnings_summary, viewGroup, false);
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
