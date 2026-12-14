package com.amazon.rabbit.android.gallery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.gallery.R;
import com.amazon.rds.toolbar.RDSToolbar;

/* JADX INFO: loaded from: classes5.dex */
public final class GallerySingleViewV2Binding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageView singleImage;

    @NonNull
    public final RDSToolbar titleToolbar;

    private GallerySingleViewV2Binding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull RDSToolbar rDSToolbar) {
        this.rootView = linearLayout;
        this.singleImage = imageView;
        this.titleToolbar = rDSToolbar;
    }

    @NonNull
    public static GallerySingleViewV2Binding bind(@NonNull View view) {
        int i2 = R.id.singleImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.title_toolbar;
            RDSToolbar rDSToolbar = (RDSToolbar) ViewBindings.findChildViewById(view, i2);
            if (rDSToolbar != null) {
                return new GallerySingleViewV2Binding((LinearLayout) view, imageView, rDSToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static GallerySingleViewV2Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GallerySingleViewV2Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.gallery_single_view_v2, viewGroup, false);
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
