package com.amazon.rabbit.platform.authentication.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.platform.authentication.ui.R;

/* JADX INFO: loaded from: classes16.dex */
public final class AuthenticationUiLoaderLayoutBinding implements ViewBinding {

    @NonNull
    public final LinearLayout authenticationLoaderContainer;

    @NonNull
    private final LinearLayout rootView;

    private AuthenticationUiLoaderLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.authenticationLoaderContainer = linearLayout2;
    }

    @NonNull
    public static AuthenticationUiLoaderLayoutBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new AuthenticationUiLoaderLayoutBinding(linearLayout, linearLayout);
    }

    @NonNull
    public static AuthenticationUiLoaderLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthenticationUiLoaderLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.authentication_ui_loader_layout, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
