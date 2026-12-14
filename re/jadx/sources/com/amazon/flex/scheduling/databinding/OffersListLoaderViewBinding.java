package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.loader.MeridianLoader;

/* JADX INFO: loaded from: classes23.dex */
public final class OffersListLoaderViewBinding implements ViewBinding {

    @NonNull
    private final MeridianLoader rootView;

    private OffersListLoaderViewBinding(@NonNull MeridianLoader meridianLoader) {
        this.rootView = meridianLoader;
    }

    @NonNull
    public static OffersListLoaderViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new OffersListLoaderViewBinding((MeridianLoader) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static OffersListLoaderViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OffersListLoaderViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.offers_list_loader_view, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianLoader getRoot() {
        return this.rootView;
    }
}
