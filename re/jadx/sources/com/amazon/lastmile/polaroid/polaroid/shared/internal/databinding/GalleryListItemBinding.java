package com.amazon.lastmile.polaroid.polaroid.shared.internal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.lastmile.polaroid.polaroid.shared.internal.R;

/* JADX INFO: loaded from: classes25.dex */
public final class GalleryListItemBinding implements ViewBinding {

    @NonNull
    private final ImageView rootView;

    private GalleryListItemBinding(@NonNull ImageView imageView) {
        this.rootView = imageView;
    }

    @NonNull
    public static GalleryListItemBinding bind(@NonNull View view) {
        if (view != null) {
            return new GalleryListItemBinding((ImageView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static GalleryListItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GalleryListItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.gallery_list_item, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ImageView getRoot() {
        return this.rootView;
    }
}
