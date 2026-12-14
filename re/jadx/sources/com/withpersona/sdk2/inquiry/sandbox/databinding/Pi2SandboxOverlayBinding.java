package com.withpersona.sdk2.inquiry.sandbox.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.squareup.workflow1.ui.WorkflowViewStub;
import com.withpersona.sdk2.inquiry.sandbox.R$id;
import com.withpersona.sdk2.inquiry.sandbox.R$layout;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2SandboxOverlayBinding implements ViewBinding {

    @NonNull
    public final WorkflowViewStub childStub;

    @NonNull
    public final FloatingActionButton floatingActionButton;

    @NonNull
    public final CoordinatorLayout rootView;

    public Pi2SandboxOverlayBinding(@NonNull CoordinatorLayout coordinatorLayout, @NonNull WorkflowViewStub workflowViewStub, @NonNull FloatingActionButton floatingActionButton) {
        this.rootView = coordinatorLayout;
        this.childStub = workflowViewStub;
        this.floatingActionButton = floatingActionButton;
    }

    @NonNull
    public static Pi2SandboxOverlayBinding bind(@NonNull View view) {
        int i2 = R$id.child_stub;
        WorkflowViewStub workflowViewStub = (WorkflowViewStub) ViewBindings.findChildViewById(view, i2);
        if (workflowViewStub != null) {
            i2 = R$id.floating_action_button;
            FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(view, i2);
            if (floatingActionButton != null) {
                return new Pi2SandboxOverlayBinding((CoordinatorLayout) view, workflowViewStub, floatingActionButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static Pi2SandboxOverlayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2SandboxOverlayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_sandbox_overlay, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.rootView;
    }
}
