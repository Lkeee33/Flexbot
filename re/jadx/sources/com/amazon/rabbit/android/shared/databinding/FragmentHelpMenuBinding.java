package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rabbit.android.shared.view.DialogToolbar;

/* JADX INFO: loaded from: classes11.dex */
public final class FragmentHelpMenuBinding implements ViewBinding {

    @NonNull
    public final DialogToolbar dialogToolbar;

    @NonNull
    public final LinearLayout helpOptionsContainer;

    @NonNull
    private final LinearLayout rootView;

    private FragmentHelpMenuBinding(@NonNull LinearLayout linearLayout, @NonNull DialogToolbar dialogToolbar, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.dialogToolbar = dialogToolbar;
        this.helpOptionsContainer = linearLayout2;
    }

    @NonNull
    public static FragmentHelpMenuBinding bind(@NonNull View view) {
        int i2 = R.id.dialog_toolbar;
        DialogToolbar dialogToolbar = (DialogToolbar) ViewBindings.findChildViewById(view, i2);
        if (dialogToolbar != null) {
            i2 = R.id.help_options_container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                return new FragmentHelpMenuBinding((LinearLayout) view, dialogToolbar, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentHelpMenuBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentHelpMenuBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_help_menu, viewGroup, false);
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
