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
public final class ViewRouteAssignmentWofklowManagerViewBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final ProgressBar simpleLoadingProgressBar;

    private ViewRouteAssignmentWofklowManagerViewBinding(@NonNull View view, @NonNull ProgressBar progressBar) {
        this.rootView = view;
        this.simpleLoadingProgressBar = progressBar;
    }

    @NonNull
    public static ViewRouteAssignmentWofklowManagerViewBinding bind(@NonNull View view) {
        int i2 = R.id.simple_loading_progress_bar;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
        if (progressBar != null) {
            return new ViewRouteAssignmentWofklowManagerViewBinding(view, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewRouteAssignmentWofklowManagerViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_route_assignment_wofklow_manager_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
