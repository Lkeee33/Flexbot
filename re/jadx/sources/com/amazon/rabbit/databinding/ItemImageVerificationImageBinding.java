package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ItemImageVerificationImageBinding implements ViewBinding {

    @NonNull
    private final ImageView rootView;

    private ItemImageVerificationImageBinding(@NonNull ImageView imageView) {
        this.rootView = imageView;
    }

    @NonNull
    public static ItemImageVerificationImageBinding bind(@NonNull View view) {
        if (view != null) {
            return new ItemImageVerificationImageBinding((ImageView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ItemImageVerificationImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemImageVerificationImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_image_verification_image, viewGroup, false);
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
