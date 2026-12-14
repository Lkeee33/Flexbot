package com.amazon.rabbit.android.breaks.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.breaks.R;

/* JADX INFO: loaded from: classes28.dex */
public final class ViewButtonPoiBinding implements ViewBinding {

    @NonNull
    public final ImageView poiIcon;

    @NonNull
    public final MeridianText poiText;

    @NonNull
    private final View rootView;

    private ViewButtonPoiBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull MeridianText meridianText) {
        this.rootView = view;
        this.poiIcon = imageView;
        this.poiText = meridianText;
    }

    @NonNull
    public static ViewButtonPoiBinding bind(@NonNull View view) {
        int i2 = R.id.poi_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.poi_text;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                return new ViewButtonPoiBinding(view, imageView, meridianText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewButtonPoiBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_button_poi, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
