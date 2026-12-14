package com.amazon.rabbit.doorstepservices.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.doorstepservices.R;

/* JADX INFO: loaded from: classes15.dex */
public final class ViewNextDeliveryDistanceBinding implements ViewBinding {

    @NonNull
    public final MeridianText nextDeliveryDistanceText;

    @NonNull
    private final View rootView;

    private ViewNextDeliveryDistanceBinding(@NonNull View view, @NonNull MeridianText meridianText) {
        this.rootView = view;
        this.nextDeliveryDistanceText = meridianText;
    }

    @NonNull
    public static ViewNextDeliveryDistanceBinding bind(@NonNull View view) {
        int i2 = R.id.next_delivery_distance_text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new ViewNextDeliveryDistanceBinding(view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewNextDeliveryDistanceBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_next_delivery_distance, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
