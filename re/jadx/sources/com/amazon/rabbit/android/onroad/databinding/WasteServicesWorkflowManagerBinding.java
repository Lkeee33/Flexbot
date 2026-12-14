package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.onroad.R;

/* JADX INFO: loaded from: classes8.dex */
public final class WasteServicesWorkflowManagerBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final ProgressBar simpleLoadingProgressBar;

    private WasteServicesWorkflowManagerBinding(@NonNull View view, @NonNull ProgressBar progressBar) {
        this.rootView = view;
        this.simpleLoadingProgressBar = progressBar;
    }

    @NonNull
    public static WasteServicesWorkflowManagerBinding bind(@NonNull View view) {
        int i2 = R.id.simple_loading_progress_bar;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
        if (progressBar != null) {
            return new WasteServicesWorkflowManagerBinding(view, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static WasteServicesWorkflowManagerBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.waste_services_workflow_manager, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
