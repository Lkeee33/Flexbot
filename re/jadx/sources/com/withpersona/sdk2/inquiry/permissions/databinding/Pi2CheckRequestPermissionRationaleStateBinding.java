package com.withpersona.sdk2.inquiry.permissions.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.withpersona.sdk2.inquiry.permissions.R$layout;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2CheckRequestPermissionRationaleStateBinding implements ViewBinding {

    @NonNull
    public final View rootView;

    public Pi2CheckRequestPermissionRationaleStateBinding(@NonNull View view) {
        this.rootView = view;
    }

    @NonNull
    public static Pi2CheckRequestPermissionRationaleStateBinding bind(@NonNull View view) {
        if (view != null) {
            return new Pi2CheckRequestPermissionRationaleStateBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static Pi2CheckRequestPermissionRationaleStateBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2CheckRequestPermissionRationaleStateBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_check_request_permission_rationale_state, viewGroup, false);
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
