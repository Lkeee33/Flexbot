package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.rds.buttonlayout.RDSButtonLayout;
import com.amazon.rds.footer.RDSFooter;

/* JADX INFO: loaded from: classes23.dex */
public final class RefreshFooterLayoutBinding implements ViewBinding {

    @NonNull
    public final RDSButtonLayout refreshButton;

    @NonNull
    private final RDSFooter rootView;

    private RefreshFooterLayoutBinding(@NonNull RDSFooter rDSFooter, @NonNull RDSButtonLayout rDSButtonLayout) {
        this.rootView = rDSFooter;
        this.refreshButton = rDSButtonLayout;
    }

    @NonNull
    public static RefreshFooterLayoutBinding bind(@NonNull View view) {
        int i2 = R.id.refresh_button;
        RDSButtonLayout rDSButtonLayout = (RDSButtonLayout) ViewBindings.findChildViewById(view, i2);
        if (rDSButtonLayout != null) {
            return new RefreshFooterLayoutBinding((RDSFooter) view, rDSButtonLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RefreshFooterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RefreshFooterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.refresh_footer_layout, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RDSFooter getRoot() {
        return this.rootView;
    }
}
