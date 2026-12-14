package com.amazon.rabbit.android.payments.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.payments.sdk.R;

/* JADX INFO: loaded from: classes9.dex */
public final class ViewStopProgressBinding implements ViewBinding {

    @NonNull
    public final ImageView itineraryBottomLine;

    @NonNull
    public final ImageView itinerarySmallCircle;

    @NonNull
    public final View itineraryStopGeoPinIndex;

    @NonNull
    public final ImageView itineraryTopLine;

    @NonNull
    private final View rootView;

    private ViewStopProgressBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull View view2, @NonNull ImageView imageView3) {
        this.rootView = view;
        this.itineraryBottomLine = imageView;
        this.itinerarySmallCircle = imageView2;
        this.itineraryStopGeoPinIndex = view2;
        this.itineraryTopLine = imageView3;
    }

    @NonNull
    public static ViewStopProgressBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.itinerary_bottom_line;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.itinerary_small_circle;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.itinerary_stop_geo_pin_index))) != null) {
                i2 = R.id.itinerary_top_line;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView3 != null) {
                    return new ViewStopProgressBinding(view, imageView, imageView2, viewFindChildViewById, imageView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewStopProgressBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_stop_progress, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
