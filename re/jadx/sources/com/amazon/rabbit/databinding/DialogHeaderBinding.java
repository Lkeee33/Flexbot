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
public final class DialogHeaderBinding implements ViewBinding {

    @NonNull
    public final RDSToolbar dialogHeader;

    @NonNull
    private final RDSToolbar rootView;

    private DialogHeaderBinding(@NonNull RDSToolbar rDSToolbar, @NonNull RDSToolbar rDSToolbar2) {
        this.rootView = rDSToolbar;
        this.dialogHeader = rDSToolbar2;
    }

    @NonNull
    public static DialogHeaderBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RDSToolbar rDSToolbar = (RDSToolbar) view;
        return new DialogHeaderBinding(rDSToolbar, rDSToolbar);
    }

    @NonNull
    public static DialogHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_header, viewGroup, false);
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
