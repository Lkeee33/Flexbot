package com.withpersona.sdk2.inquiry.internal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import com.withpersona.sdk2.inquiry.internal.R$layout;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2InquiryFragmentBinding implements ViewBinding {

    @NonNull
    public final CoordinatorLayout rootView;

    public Pi2InquiryFragmentBinding(@NonNull CoordinatorLayout coordinatorLayout) {
        this.rootView = coordinatorLayout;
    }

    @NonNull
    public static Pi2InquiryFragmentBinding bind(@NonNull View view) {
        if (view != null) {
            return new Pi2InquiryFragmentBinding((CoordinatorLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static Pi2InquiryFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2InquiryFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_inquiry_fragment, viewGroup, false);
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
