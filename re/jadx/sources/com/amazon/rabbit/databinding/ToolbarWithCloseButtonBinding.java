package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.R;
import com.amazon.rds.toolbar.RDSToolbar;

/* JADX INFO: loaded from: classes26.dex */
public final class ToolbarWithCloseButtonBinding implements ViewBinding {

    @NonNull
    private final RDSToolbar rootView;

    @NonNull
    public final RDSToolbar toolbar;

    private ToolbarWithCloseButtonBinding(@NonNull RDSToolbar rDSToolbar, @NonNull RDSToolbar rDSToolbar2) {
        this.rootView = rDSToolbar;
        this.toolbar = rDSToolbar2;
    }

    @NonNull
    public static ToolbarWithCloseButtonBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RDSToolbar rDSToolbar = (RDSToolbar) view;
        return new ToolbarWithCloseButtonBinding(rDSToolbar, rDSToolbar);
    }

    @NonNull
    public static ToolbarWithCloseButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ToolbarWithCloseButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.toolbar_with_close_button, viewGroup, false);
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
