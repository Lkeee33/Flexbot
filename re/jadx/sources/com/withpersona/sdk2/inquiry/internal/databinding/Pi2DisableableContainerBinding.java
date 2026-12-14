package com.withpersona.sdk2.inquiry.internal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.withpersona.sdk2.inquiry.internal.R$id;
import com.withpersona.sdk2.inquiry.internal.R$layout;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2DisableableContainerBinding implements ViewBinding {

    @NonNull
    public final View overlay;

    @NonNull
    public final View rootView;

    @NonNull
    public final FrameLayout viewContainer;

    public Pi2DisableableContainerBinding(@NonNull View view, @NonNull View view2, @NonNull FrameLayout frameLayout) {
        this.rootView = view;
        this.overlay = view2;
        this.viewContainer = frameLayout;
    }

    @NonNull
    public static Pi2DisableableContainerBinding bind(@NonNull View view) {
        int i2 = R$id.overlay;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            i2 = R$id.view_container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
            if (frameLayout != null) {
                return new Pi2DisableableContainerBinding(view, viewFindChildViewById, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static Pi2DisableableContainerBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.pi2_disableable_container, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.rootView;
    }
}
