package com.amazon.rabbit.android.gallery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.gallery.R;
import com.amazon.rds.list.RDSList;

/* JADX INFO: loaded from: classes5.dex */
public final class GalleryTabViewBinding implements ViewBinding {

    @NonNull
    public final FrameLayout fragmentContainer;

    @NonNull
    public final RDSList images;

    @NonNull
    private final FrameLayout rootView;

    private GalleryTabViewBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull RDSList rDSList) {
        this.rootView = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.images = rDSList;
    }

    @NonNull
    public static GalleryTabViewBinding bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i2 = R.id.images;
        RDSList rDSList = (RDSList) ViewBindings.findChildViewById(view, i2);
        if (rDSList != null) {
            return new GalleryTabViewBinding(frameLayout, frameLayout, rDSList);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static GalleryTabViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GalleryTabViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.gallery_tab_view, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
