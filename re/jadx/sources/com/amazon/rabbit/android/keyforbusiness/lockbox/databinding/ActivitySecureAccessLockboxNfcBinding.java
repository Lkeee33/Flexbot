package com.amazon.rabbit.android.keyforbusiness.lockbox.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.keyforbusiness.lockbox.R;

/* JADX INFO: loaded from: classes7.dex */
public final class ActivitySecureAccessLockboxNfcBinding implements ViewBinding {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final FrameLayout secureAccessLockboxNfcFragmentContainer;

    private ActivitySecureAccessLockboxNfcBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.secureAccessLockboxNfcFragmentContainer = frameLayout2;
    }

    @NonNull
    public static ActivitySecureAccessLockboxNfcBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new ActivitySecureAccessLockboxNfcBinding(frameLayout, frameLayout);
    }

    @NonNull
    public static ActivitySecureAccessLockboxNfcBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivitySecureAccessLockboxNfcBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_secure_access_lockbox_nfc, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
