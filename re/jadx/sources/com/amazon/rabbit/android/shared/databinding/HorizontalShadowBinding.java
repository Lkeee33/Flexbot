package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class HorizontalShadowBinding implements ViewBinding {

    @NonNull
    private final ImageView rootView;

    private HorizontalShadowBinding(@NonNull ImageView imageView) {
        this.rootView = imageView;
    }

    @NonNull
    public static HorizontalShadowBinding bind(@NonNull View view) {
        if (view != null) {
            return new HorizontalShadowBinding((ImageView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static HorizontalShadowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HorizontalShadowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.horizontal_shadow, viewGroup, false);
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
