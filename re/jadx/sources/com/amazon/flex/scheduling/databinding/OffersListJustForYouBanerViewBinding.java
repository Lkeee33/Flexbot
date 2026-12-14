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
public final class OffersListJustForYouBanerViewBinding implements ViewBinding {

    @NonNull
    private final MeridianText rootView;

    private OffersListJustForYouBanerViewBinding(@NonNull MeridianText meridianText) {
        this.rootView = meridianText;
    }

    @NonNull
    public static OffersListJustForYouBanerViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new OffersListJustForYouBanerViewBinding((MeridianText) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static OffersListJustForYouBanerViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OffersListJustForYouBanerViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.offers_list_just_for_you_baner_view, viewGroup, false);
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
