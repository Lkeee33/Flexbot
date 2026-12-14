package com.amazon.rabbit.android.stopdetail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.stopdetail.R;

/* JADX INFO: loaded from: classes11.dex */
public final class RowStopDetailUndeliverableBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianButton stopDetailUndeliverableButton;

    private RowStopDetailUndeliverableBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianButton meridianButton) {
        this.rootView = linearLayout;
        this.stopDetailUndeliverableButton = meridianButton;
    }

    @NonNull
    public static RowStopDetailUndeliverableBinding bind(@NonNull View view) {
        int i2 = R.id.stop_detail_undeliverable_button;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            return new RowStopDetailUndeliverableBinding((LinearLayout) view, meridianButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowStopDetailUndeliverableBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowStopDetailUndeliverableBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_stop_detail_undeliverable, viewGroup, false);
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
