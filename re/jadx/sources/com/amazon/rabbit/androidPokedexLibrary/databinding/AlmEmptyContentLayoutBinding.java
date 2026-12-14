package com.amazon.rabbit.androidPokedexLibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.androidPokedexLibrary.R;

/* JADX INFO: loaded from: classes14.dex */
public final class AlmEmptyContentLayoutBinding implements ViewBinding {

    @NonNull
    public final MeridianText almMyLearningEmptyDescription;

    @NonNull
    public final ImageView almMyLearningEmptyImage;

    @NonNull
    public final MeridianText almMyLearningEmptyTitle;

    @NonNull
    private final LinearLayout rootView;

    private AlmEmptyContentLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull ImageView imageView, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.almMyLearningEmptyDescription = meridianText;
        this.almMyLearningEmptyImage = imageView;
        this.almMyLearningEmptyTitle = meridianText2;
    }

    @NonNull
    public static AlmEmptyContentLayoutBinding bind(@NonNull View view) {
        int i2 = R.id.almMyLearningEmptyDescription;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.almMyLearningEmptyImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.almMyLearningEmptyTitle;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    return new AlmEmptyContentLayoutBinding((LinearLayout) view, meridianText, imageView, meridianText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static AlmEmptyContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AlmEmptyContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.alm_empty_content_layout, viewGroup, false);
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
