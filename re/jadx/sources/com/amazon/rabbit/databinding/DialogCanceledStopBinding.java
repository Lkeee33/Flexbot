package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.HeaderRecyclerView;

/* JADX INFO: loaded from: classes26.dex */
public final class DialogCanceledStopBinding implements ViewBinding {

    @NonNull
    public final HeaderRecyclerView canceledStopRecyclerView;

    @NonNull
    public final MeridianButton primaryButton;

    @NonNull
    private final LinearLayout rootView;

    private DialogCanceledStopBinding(@NonNull LinearLayout linearLayout, @NonNull HeaderRecyclerView headerRecyclerView, @NonNull MeridianButton meridianButton) {
        this.rootView = linearLayout;
        this.canceledStopRecyclerView = headerRecyclerView;
        this.primaryButton = meridianButton;
    }

    @NonNull
    public static DialogCanceledStopBinding bind(@NonNull View view) {
        int i2 = R.id.canceled_stop_recycler_view;
        HeaderRecyclerView headerRecyclerView = (HeaderRecyclerView) ViewBindings.findChildViewById(view, i2);
        if (headerRecyclerView != null) {
            i2 = R.id.primary_button;
            MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
            if (meridianButton != null) {
                return new DialogCanceledStopBinding((LinearLayout) view, headerRecyclerView, meridianButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogCanceledStopBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogCanceledStopBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_canceled_stop, viewGroup, false);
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
