package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.rabbit.android.shared.databinding.ToolbarViewBinding;

/* JADX INFO: loaded from: classes23.dex */
public final class ActivityTransferReservationBinding implements ViewBinding {

    @NonNull
    public final FrameLayout fragmentContainer;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ToolbarViewBinding toolbar;

    @NonNull
    public final LinearLayout transferReservationMain;

    private ActivityTransferReservationBinding(@NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull ToolbarViewBinding toolbarViewBinding, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.fragmentContainer = frameLayout;
        this.toolbar = toolbarViewBinding;
        this.transferReservationMain = linearLayout2;
    }

    @NonNull
    public static ActivityTransferReservationBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.toolbar))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new ActivityTransferReservationBinding(linearLayout, frameLayout, ToolbarViewBinding.bind(viewFindChildViewById), linearLayout);
    }

    @NonNull
    public static ActivityTransferReservationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityTransferReservationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_transfer_reservation, viewGroup, false);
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
