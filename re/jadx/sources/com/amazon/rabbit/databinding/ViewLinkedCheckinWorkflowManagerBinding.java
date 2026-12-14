package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewLinkedCheckinWorkflowManagerBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final ProgressBar simpleLoadingProgressBar;

    private ViewLinkedCheckinWorkflowManagerBinding(@NonNull View view, @NonNull ProgressBar progressBar) {
        this.rootView = view;
        this.simpleLoadingProgressBar = progressBar;
    }

    @NonNull
    public static ViewLinkedCheckinWorkflowManagerBinding bind(@NonNull View view) {
        int i2 = R.id.simple_loading_progress_bar;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
        if (progressBar != null) {
            return new ViewLinkedCheckinWorkflowManagerBinding(view, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewLinkedCheckinWorkflowManagerBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_linked_checkin_workflow_manager, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
