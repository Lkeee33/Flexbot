package com.amazon.rabbit.platform.authentication.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.platform.authentication.ui.R;
import com.amazon.rds.toolbar.RDSToolbar;

/* JADX INFO: loaded from: classes16.dex */
public final class AuthenticationUiToolbarViewBinding implements ViewBinding {

    @NonNull
    public final RDSToolbar authenticationUiToolbar;

    @NonNull
    private final RDSToolbar rootView;

    private AuthenticationUiToolbarViewBinding(@NonNull RDSToolbar rDSToolbar, @NonNull RDSToolbar rDSToolbar2) {
        this.rootView = rDSToolbar;
        this.authenticationUiToolbar = rDSToolbar2;
    }

    @NonNull
    public static AuthenticationUiToolbarViewBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RDSToolbar rDSToolbar = (RDSToolbar) view;
        return new AuthenticationUiToolbarViewBinding(rDSToolbar, rDSToolbar);
    }

    @NonNull
    public static AuthenticationUiToolbarViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthenticationUiToolbarViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.authentication_ui_toolbar_view, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RDSToolbar getRoot() {
        return this.rootView;
    }
}
