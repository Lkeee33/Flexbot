package com.amazon.rabbit.android.securedelivery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.securedelivery.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewDisplayAccessPointDetailsBinding implements ViewBinding {

    @NonNull
    public final TextView accessPointDetailsAddressFirstLine;

    @NonNull
    public final TextView accessPointDetailsAddressName;

    @NonNull
    public final TextView accessPointDetailsDeliveryMethod;

    @NonNull
    public final ImageView accessPointDetailsImage;

    @NonNull
    public final TextView accessPointDetailsName;

    @NonNull
    private final View rootView;

    private ViewDisplayAccessPointDetailsBinding(@NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull TextView textView4) {
        this.rootView = view;
        this.accessPointDetailsAddressFirstLine = textView;
        this.accessPointDetailsAddressName = textView2;
        this.accessPointDetailsDeliveryMethod = textView3;
        this.accessPointDetailsImage = imageView;
        this.accessPointDetailsName = textView4;
    }

    @NonNull
    public static ViewDisplayAccessPointDetailsBinding bind(@NonNull View view) {
        int i2 = R.id.access_point_details_address_first_line;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.access_point_details_address_name;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView2 != null) {
                i2 = R.id.access_point_details_delivery_method;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView3 != null) {
                    i2 = R.id.access_point_details_image;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null) {
                        i2 = R.id.access_point_details_name;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView4 != null) {
                            return new ViewDisplayAccessPointDetailsBinding(view, textView, textView2, textView3, imageView, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewDisplayAccessPointDetailsBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_display_access_point_details, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
