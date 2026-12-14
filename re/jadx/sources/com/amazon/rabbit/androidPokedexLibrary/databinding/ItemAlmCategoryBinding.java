package com.amazon.rabbit.androidPokedexLibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.card.MeridianCard;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.androidPokedexLibrary.R;

/* JADX INFO: loaded from: classes14.dex */
public final class ItemAlmCategoryBinding implements ViewBinding {

    @NonNull
    public final ImageView groupImage;

    @NonNull
    public final MeridianText groupTitle;

    @NonNull
    private final MeridianCard rootView;

    private ItemAlmCategoryBinding(@NonNull MeridianCard meridianCard, @NonNull ImageView imageView, @NonNull MeridianText meridianText) {
        this.rootView = meridianCard;
        this.groupImage = imageView;
        this.groupTitle = meridianText;
    }

    @NonNull
    public static ItemAlmCategoryBinding bind(@NonNull View view) {
        int i2 = R.id.group_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.group_title;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                return new ItemAlmCategoryBinding((MeridianCard) view, imageView, meridianText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemAlmCategoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemAlmCategoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_alm_category, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianCard getRoot() {
        return this.rootView;
    }
}
