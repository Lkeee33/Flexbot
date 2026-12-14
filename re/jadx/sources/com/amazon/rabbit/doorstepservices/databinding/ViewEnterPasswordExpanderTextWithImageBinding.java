package com.amazon.rabbit.doorstepservices.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.doorstepservices.R;

/* JADX INFO: loaded from: classes15.dex */
public final class ViewEnterPasswordExpanderTextWithImageBinding implements ViewBinding {

    @NonNull
    public final ImageView enterPasswordExpanderImageView;

    @NonNull
    public final MeridianText enterPasswordExpanderTextView;

    @NonNull
    private final View rootView;

    private ViewEnterPasswordExpanderTextWithImageBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull MeridianText meridianText) {
        this.rootView = view;
        this.enterPasswordExpanderImageView = imageView;
        this.enterPasswordExpanderTextView = meridianText;
    }

    @NonNull
    public static ViewEnterPasswordExpanderTextWithImageBinding bind(@NonNull View view) {
        int i2 = R.id.enter_password_expander_image_view;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.enter_password_expander_text_view;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                return new ViewEnterPasswordExpanderTextWithImageBinding(view, imageView, meridianText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewEnterPasswordExpanderTextWithImageBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_enter_password_expander_text_with_image, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
