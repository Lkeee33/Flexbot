package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;

/* JADX INFO: loaded from: classes23.dex */
public final class LocationHealthChipBinding implements ViewBinding {

    @NonNull
    public final ImageView locationHealthChipIcon;

    @NonNull
    public final MeridianText locationHealthChipText;

    @NonNull
    private final View rootView;

    private LocationHealthChipBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull MeridianText meridianText) {
        this.rootView = view;
        this.locationHealthChipIcon = imageView;
        this.locationHealthChipText = meridianText;
    }

    @NonNull
    public static LocationHealthChipBinding bind(@NonNull View view) {
        int i2 = R.id.location_health_chip_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.location_health_chip_text;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                return new LocationHealthChipBinding(view, imageView, meridianText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static LocationHealthChipBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.location_health_chip, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
