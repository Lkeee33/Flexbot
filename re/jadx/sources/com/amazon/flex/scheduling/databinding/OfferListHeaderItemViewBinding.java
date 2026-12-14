package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;

/* JADX INFO: loaded from: classes23.dex */
public final class OfferListHeaderItemViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText offerListDayHeaderItem;

    @NonNull
    private final MeridianText rootView;

    private OfferListHeaderItemViewBinding(@NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = meridianText;
        this.offerListDayHeaderItem = meridianText2;
    }

    @NonNull
    public static OfferListHeaderItemViewBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MeridianText meridianText = (MeridianText) view;
        return new OfferListHeaderItemViewBinding(meridianText, meridianText);
    }

    @NonNull
    public static OfferListHeaderItemViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OfferListHeaderItemViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.offer_list_header_item_view, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianText getRoot() {
        return this.rootView;
    }
}
