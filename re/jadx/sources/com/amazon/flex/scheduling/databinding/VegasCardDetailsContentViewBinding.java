package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;

/* JADX INFO: loaded from: classes23.dex */
public final class VegasCardDetailsContentViewBinding implements ViewBinding {

    @NonNull
    private final ScrollView rootView;

    @NonNull
    public final ConstraintLayout vegasCardDetailsContentLayout;

    private VegasCardDetailsContentViewBinding(@NonNull ScrollView scrollView, @NonNull ConstraintLayout constraintLayout) {
        this.rootView = scrollView;
        this.vegasCardDetailsContentLayout = constraintLayout;
    }

    @NonNull
    public static VegasCardDetailsContentViewBinding bind(@NonNull View view) {
        int i2 = R.id.vegas_card_details_content_layout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
        if (constraintLayout != null) {
            return new VegasCardDetailsContentViewBinding((ScrollView) view, constraintLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static VegasCardDetailsContentViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static VegasCardDetailsContentViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.vegas_card_details_content_view, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}
