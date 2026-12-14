package com.amazon.flex.rabbit.sentinel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.rabbit.sentinel.R;

/* JADX INFO: loaded from: classes23.dex */
public final class BackendCommunicationWaitingScreenBinding implements ViewBinding {

    @NonNull
    public final ProgressBar demoProgressBar;

    @NonNull
    private final ConstraintLayout rootView;

    private BackendCommunicationWaitingScreenBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ProgressBar progressBar) {
        this.rootView = constraintLayout;
        this.demoProgressBar = progressBar;
    }

    @NonNull
    public static BackendCommunicationWaitingScreenBinding bind(@NonNull View view) {
        int i2 = R.id.demo_progress_bar;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
        if (progressBar != null) {
            return new BackendCommunicationWaitingScreenBinding((ConstraintLayout) view, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static BackendCommunicationWaitingScreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static BackendCommunicationWaitingScreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.backend_communication_waiting_screen, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
