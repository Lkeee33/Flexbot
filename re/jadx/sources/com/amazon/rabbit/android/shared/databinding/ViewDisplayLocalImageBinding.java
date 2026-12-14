package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewDisplayLocalImageBinding implements ViewBinding {

    @NonNull
    public final ImageView displayLocalImageImageView;

    @NonNull
    private final View rootView;

    private ViewDisplayLocalImageBinding(@NonNull View view, @NonNull ImageView imageView) {
        this.rootView = view;
        this.displayLocalImageImageView = imageView;
    }

    @NonNull
    public static ViewDisplayLocalImageBinding bind(@NonNull View view) {
        int i2 = R.id.display_local_image_image_view;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            return new ViewDisplayLocalImageBinding(view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewDisplayLocalImageBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_display_local_image, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
