package com.amazon.rabbit.platform.authentication.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.platform.authentication.ui.R;

/* JADX INFO: loaded from: classes16.dex */
public final class AuthenticationUiBaseFragmentBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout authenticationUiFragment;

    @NonNull
    private final RelativeLayout rootView;

    private AuthenticationUiBaseFragmentBinding(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.authenticationUiFragment = relativeLayout2;
    }

    @NonNull
    public static AuthenticationUiBaseFragmentBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new AuthenticationUiBaseFragmentBinding(relativeLayout, relativeLayout);
    }

    @NonNull
    public static AuthenticationUiBaseFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthenticationUiBaseFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.authentication_ui_base_fragment, viewGroup, false);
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
