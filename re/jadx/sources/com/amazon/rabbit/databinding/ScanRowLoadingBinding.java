package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.NonScrollableGridView;
import com.amazon.rabbit.android.shared.databinding.DividerBinding;

/* JADX INFO: loaded from: classes26.dex */
public final class ScanRowLoadingBinding implements ViewBinding {

    @NonNull
    public final DividerBinding divider1;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final NonScrollableGridView scanLoadingRowGridView;

    @NonNull
    public final ProgressBar scanRowLoadingProgressBar;

    @NonNull
    public final TextView scanRowLoadingTitle;

    private ScanRowLoadingBinding(@NonNull RelativeLayout relativeLayout, @NonNull DividerBinding dividerBinding, @NonNull NonScrollableGridView nonScrollableGridView, @NonNull ProgressBar progressBar, @NonNull TextView textView) {
        this.rootView = relativeLayout;
        this.divider1 = dividerBinding;
        this.scanLoadingRowGridView = nonScrollableGridView;
        this.scanRowLoadingProgressBar = progressBar;
        this.scanRowLoadingTitle = textView;
    }

    @NonNull
    public static ScanRowLoadingBinding bind(@NonNull View view) {
        int i2 = R.id.divider1;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            DividerBinding dividerBindingBind = DividerBinding.bind(viewFindChildViewById);
            i2 = R.id.scan_loading_row_grid_view;
            NonScrollableGridView nonScrollableGridView = (NonScrollableGridView) ViewBindings.findChildViewById(view, i2);
            if (nonScrollableGridView != null) {
                i2 = R.id.scan_row_loading_progress_bar;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                if (progressBar != null) {
                    i2 = R.id.scan_row_loading_title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView != null) {
                        return new ScanRowLoadingBinding((RelativeLayout) view, dividerBindingBind, nonScrollableGridView, progressBar, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ScanRowLoadingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ScanRowLoadingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_row_loading, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
