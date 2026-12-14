package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.databinding.ToolbarViewBinding;

/* JADX INFO: loaded from: classes23.dex */
public final class ActivityTransferOfferBinding implements ViewBinding {

    @NonNull
    public final LinearLayout checkInOutLayout;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ToolbarViewBinding toolbar;

    @NonNull
    public final MeridianText transferTextview;

    private ActivityTransferOfferBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ToolbarViewBinding toolbarViewBinding, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.checkInOutLayout = linearLayout2;
        this.toolbar = toolbarViewBinding;
        this.transferTextview = meridianText;
    }

    @NonNull
    public static ActivityTransferOfferBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.toolbar;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            ToolbarViewBinding toolbarViewBindingBind = ToolbarViewBinding.bind(viewFindChildViewById);
            int i3 = R.id.transfer_textview;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i3);
            if (meridianText != null) {
                return new ActivityTransferOfferBinding(linearLayout, linearLayout, toolbarViewBindingBind, meridianText);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ActivityTransferOfferBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityTransferOfferBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_transfer_offer, viewGroup, false);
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
