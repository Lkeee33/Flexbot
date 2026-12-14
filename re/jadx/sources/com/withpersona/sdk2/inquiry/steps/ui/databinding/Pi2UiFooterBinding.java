package com.withpersona.sdk2.inquiry.steps.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.withpersona.sdk2.inquiry.steps.ui.R$id;
import com.withpersona.sdk2.inquiry.steps.ui.R$layout;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2UiFooterBinding implements ViewBinding {

    @NonNull
    public final LinearLayout footerContainer;

    @NonNull
    public final ConstraintLayout footerContainerInner;

    @NonNull
    public final View hairline;

    @NonNull
    public final LinearLayout rootView;

    public Pi2UiFooterBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ConstraintLayout constraintLayout, @NonNull View view) {
        this.rootView = linearLayout;
        this.footerContainer = linearLayout2;
        this.footerContainerInner = constraintLayout;
        this.hairline = view;
    }

    @NonNull
    public static Pi2UiFooterBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R$id.footer_container_inner;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
        if (constraintLayout == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R$id.hairline))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        }
        return new Pi2UiFooterBinding(linearLayout, linearLayout, constraintLayout, viewFindChildViewById);
    }

    @NonNull
    public static Pi2UiFooterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2UiFooterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_ui_footer, viewGroup, false);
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
