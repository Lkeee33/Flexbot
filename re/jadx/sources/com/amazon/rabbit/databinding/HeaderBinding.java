package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.R;
import com.amazon.rds.instructionbanner.RDSInstructionBanner;

/* JADX INFO: loaded from: classes26.dex */
public final class HeaderBinding implements ViewBinding {

    @NonNull
    public final RDSInstructionBanner header;

    @NonNull
    private final RDSInstructionBanner rootView;

    private HeaderBinding(@NonNull RDSInstructionBanner rDSInstructionBanner, @NonNull RDSInstructionBanner rDSInstructionBanner2) {
        this.rootView = rDSInstructionBanner;
        this.header = rDSInstructionBanner2;
    }

    @NonNull
    public static HeaderBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RDSInstructionBanner rDSInstructionBanner = (RDSInstructionBanner) view;
        return new HeaderBinding(rDSInstructionBanner, rDSInstructionBanner);
    }

    @NonNull
    public static HeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.header, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RDSInstructionBanner getRoot() {
        return this.rootView;
    }
}
