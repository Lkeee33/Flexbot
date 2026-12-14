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

/* JADX INFO: loaded from: classes23.dex */
public final class OfferGroupsEmptyViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText offerGroupEmptyDesc;

    @NonNull
    private final LinearLayout rootView;

    private OfferGroupsEmptyViewBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.offerGroupEmptyDesc = meridianText;
    }

    @NonNull
    public static OfferGroupsEmptyViewBinding bind(@NonNull View view) {
        int i2 = R.id.offer_group_empty_desc;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new OfferGroupsEmptyViewBinding((LinearLayout) view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static OfferGroupsEmptyViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OfferGroupsEmptyViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.offer_groups_empty_view, viewGroup, false);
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
