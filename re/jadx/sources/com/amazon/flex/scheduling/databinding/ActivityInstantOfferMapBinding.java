package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.rabbit.android.shared.databinding.ToolbarViewBinding;

/* JADX INFO: loaded from: classes23.dex */
public final class ActivityInstantOfferMapBinding implements ViewBinding {

    @NonNull
    public final FragmentContainerView instantOfferContentContainer;

    @NonNull
    public final LinearLayout ioActivityMain;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ToolbarViewBinding toolbar;

    private ActivityInstantOfferMapBinding(@NonNull LinearLayout linearLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull LinearLayout linearLayout2, @NonNull ToolbarViewBinding toolbarViewBinding) {
        this.rootView = linearLayout;
        this.instantOfferContentContainer = fragmentContainerView;
        this.ioActivityMain = linearLayout2;
        this.toolbar = toolbarViewBinding;
    }

    @NonNull
    public static ActivityInstantOfferMapBinding bind(@NonNull View view) {
        int i2 = R.id.instant_offer_content_container;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(view, i2);
        if (fragmentContainerView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i3 = R.id.toolbar;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById != null) {
                return new ActivityInstantOfferMapBinding(linearLayout, fragmentContainerView, linearLayout, ToolbarViewBinding.bind(viewFindChildViewById));
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ActivityInstantOfferMapBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityInstantOfferMapBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_instant_offer_map, viewGroup, false);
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
