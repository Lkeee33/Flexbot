package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerLayout;
import com.amazon.rabbit.android.shared.databinding.MenuBinding;
import com.amazon.rabbit.android.shared.databinding.ToolbarViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class ActivityLockersCheckoutBinding implements ViewBinding {

    @NonNull
    public final RabbitDrawerLayout drawerLayout;

    @NonNull
    public final FrameLayout lockersCheckoutFragmentHolder;

    @NonNull
    public final MenuBinding menuLayout;

    @NonNull
    private final RabbitDrawerLayout rootView;

    @NonNull
    public final ToolbarViewBinding toolbar;

    private ActivityLockersCheckoutBinding(@NonNull RabbitDrawerLayout rabbitDrawerLayout, @NonNull RabbitDrawerLayout rabbitDrawerLayout2, @NonNull FrameLayout frameLayout, @NonNull MenuBinding menuBinding, @NonNull ToolbarViewBinding toolbarViewBinding) {
        this.rootView = rabbitDrawerLayout;
        this.drawerLayout = rabbitDrawerLayout2;
        this.lockersCheckoutFragmentHolder = frameLayout;
        this.menuLayout = menuBinding;
        this.toolbar = toolbarViewBinding;
    }

    @NonNull
    public static ActivityLockersCheckoutBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        RabbitDrawerLayout rabbitDrawerLayout = (RabbitDrawerLayout) view;
        int i2 = R.id.lockers_checkout_fragment_holder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.menu_layout))) != null) {
            MenuBinding menuBindingBind = MenuBinding.bind(viewFindChildViewById);
            i2 = R.id.toolbar;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById2 != null) {
                return new ActivityLockersCheckoutBinding(rabbitDrawerLayout, rabbitDrawerLayout, frameLayout, menuBindingBind, ToolbarViewBinding.bind(viewFindChildViewById2));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ActivityLockersCheckoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityLockersCheckoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_lockers_checkout, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RabbitDrawerLayout getRoot() {
        return this.rootView;
    }
}
